package sschoi.demo;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("sschoi.demo.mapper")
public class ExcelApplication {

    public static void main(String[] args) throws Exception {
    	SpringApplication.run(ExcelApplication.class, args);
      
    }
}
