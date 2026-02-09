package sschoi.demo.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface UserMapper {
	
    int countByEmail(@Param("name") String name,
                   @Param("email") String email);
    
    int insertUser(@Param("name") String name,
            @Param("email") String email);
}