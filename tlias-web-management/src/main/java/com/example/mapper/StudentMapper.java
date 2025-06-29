package com.example.mapper;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import com.example.pojo.Student;
import com.example.pojo.StudentQueryParam;

import java.util.List;
import java.util.Map;

@Mapper
public interface StudentMapper {
    /**
     * 分页查询所有学员信息
     */
    List<Student> list(StudentQueryParam studentQueryParam);

    /**
     * 新增学员
     */
    @Insert("insert into student(name, no, gender, phone,id_card, is_college, address, degree, graduation_date,clazz_id, create_time, update_time) VALUES " +
            "(#{name},#{no},#{gender},#{phone},#{idCard},#{isCollege},#{address},#{degree},#{graduationDate},#{clazzId},#{createTime},#{updateTime})")
    void insert(Student student);

    /**
     * 根据ID查询学生信息
     */
    @Select("select * from student where id = #{id}")
    Student getById(Integer id);

    /**
     * 更新学员信息
     */
    void update(Student student);

    /**
     * 批量删除学员信息
     */
    void delete(List<Integer> ids);

    /**
     * 根据ID更新学员的违规次数和违规分数
     */
    @Update("update student set violation_count = violation_count + 1, violation_score = violation_score + #{score} where id = #{id}")
    void updateViolation(Integer id, Integer score);

    /**
     * 统计学员学历人数
     */
    List<Map<String, Object>> countStudentDegreeData();

    /**
     * 统计班级学员人数
     */
    @Select("select c.name clazz_name , count(s.id) student_total from clazz c  left join student s on s.clazz_id = c.id group by c.name order by student_total")
    List<Map<String, Object>> countStudentCountData();
}
