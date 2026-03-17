package com.lzq.tilaswebbackend.mapper;

import com.lzq.tilaswebbackend.domain.Student;
import com.lzq.tilaswebbackend.dto.StudentQuery;
import com.lzq.tilaswebbackend.vo.StudentRowVo;
import lombok.Setter;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface StudentMapper {
    Long count(StudentQuery q);

    List<StudentRowVo> page(@Param("q") StudentQuery q, @Param("offset") int offset, @Param("limit") int limit);

    int deleteByIds(@Param("ids") List<Integer> ids);

    int insert(Student s);

    Student getById(Integer id);

    int update(Student s);

    int addViolation(@Param("id") Integer id, @Param("score") Integer score);

    List<StudentRowVo> degreeStat();

    List<StudentRowVo> countByClazz();

    @Select("select s.* from student s where s.id = #{id}")
    Student getById2(Integer id);
}

