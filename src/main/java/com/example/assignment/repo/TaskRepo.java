package com.example.assignment.repo;


import com.example.assignment.model.stats;
import com.example.assignment.model.task;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class TaskRepo {

    private final JdbcTemplate jdbcTemplate;

    public TaskRepo(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    /*
    Database by default saves completed as False
     */
    public int Create(task task){
        String sql = "insert into tasks (title, description, priority) values (?, ?, ?)";
        return jdbcTemplate.update(sql,task.getTitle(),task.getDescription(),task.getPriority());
    }

   /*
        Responses to @GetMapping
   */

    public List<task> getAllTasks(){
        String sql = "select * from tasks";
        return jdbcTemplate.query(sql,(rs,rowNum)->{
            task task = new task();
            task.setTitle(rs.getString("title"));
            task.setDescription(rs.getString("description"));
            task.setPriority(rs.getInt("priority"));
            task.setCompleted(rs.getBoolean("completed"));
            return task;
        });
    }

     /*
        Responses to @GetMapping("/{id}")
   */

    public List<task> getTaskByid(Integer id){
        String sql = "select * from tasks where id = ?";
        return jdbcTemplate.query(sql, (rs, rowNum) ->  {
            task task = new task();
            task.setId(rs.getInt("id"));
            task.setTitle(rs.getString("title"));
            task.setDescription(rs.getString("description"));
            task.setPriority(rs.getInt("priority"));
            task.setCompleted(rs.getBoolean("completed"));
            return task;
        },id);
    }


    /*
        Responses to  @PutMapping("/{id}/complete")
   */
    public int taskCompleteByid(Integer id){
        String sql = "Update tasks set completed = true where id = ?";
        return jdbcTemplate.update(sql,id);
    }

    /*
        Responses to   @DeleteMapping("/{id}/Delete")
   */
    public int deletetask(Integer id){
        String sql = "delete from tasks where id = ?";
        return jdbcTemplate.update(sql,id);
    }

      /*
        Responses to   @GetMapping("/highest_priority")
   */
    public List<task>highest_prior(){
        String sql = "select * from tasks order by priority desc";
        return jdbcTemplate.query(sql,(rs, rowNum) -> {
            task task = new task();
            task.setId(rs.getInt("id"));
            task.setTitle(rs.getString("title"));
            task.setDescription(rs.getString("description"));
            task.setPriority(rs.getInt("priority"));
            task.setCompleted(rs.getBoolean("completed"));
            return task;
        });

    }

     /*
        Responses to   @GetMapping("/stats")
   */

    public stats getStats(){
        String sql_1 = "select count(*) from tasks where completed = false";
        String sql_2 = "select count(*) from tasks where completed = true";
        String sql_3 = "select count(*) from tasks";

        Integer pending = jdbcTemplate.queryForObject(sql_1,Integer.class);
        Integer completed = jdbcTemplate.queryForObject(sql_2,Integer.class);
        Integer total = jdbcTemplate.queryForObject(sql_3,Integer.class);

        stats response_stats = new stats();

        response_stats.setPending(pending);
        response_stats.setCompleted(completed);
        response_stats.setTotal(total);

        return response_stats;
    }
}
