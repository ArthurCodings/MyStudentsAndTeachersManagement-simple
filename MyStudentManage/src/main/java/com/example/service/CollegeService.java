package com.example.service;

import com.example.pojo.College;

import java.util.List;

public interface CollegeService {
    /**
     * 查询所有学院
     * @return
     */
    List<College> listCollege();
    
    /**
     * 根据id删除学院
     * @param id
     */
    Integer deleteCollege(Integer id);
    
    /**
     * 添加学院
     * @param college
     */
    boolean addCollege(College college);
    
    /**
     * 根据id查询学院
     * @param id
     * @return
     */
    College getCollegeById(Integer id);
    
    /**
     * 更新学院
     * @param college
     * @return
     */
    boolean updateCollege(College college);
}
