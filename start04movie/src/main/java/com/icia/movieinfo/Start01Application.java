package com.icia.movieinfo;

import com.icia.movieinfo.util.FileUploadUtil;
import org.apache.ibatis.session.SqlSessionFactory;
import org.mybatis.spring.annotation.MapperScan;
import org.mybatis.spring.SqlSessionFactoryBean;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.system.ApplicationHome;
import org.springframework.context.annotation.Bean;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import javax.sql.DataSource;

@SpringBootApplication
@MapperScan("com.icia.movieinfo.dao")
public class Start01Application {

	public static void main(String[] args) {
		configureDatabaseLocation();
		SpringApplication.run(Start01Application.class, args);
	}

	private static void configureDatabaseLocation() {
		if (System.getProperty("movie.database.path") != null) {
			return;
		}

		try {
			Path databaseDirectory = new ApplicationHome(Start01Application.class)
					.getDir()
					.toPath()
					.resolve("db");
			Files.createDirectories(databaseDirectory);
			String databasePath = databaseDirectory.resolve("moveDB")
					.toAbsolutePath()
					.normalize()
					.toString()
					.replace('\\', '/');
			System.setProperty("movie.database.path", databasePath);
		} catch (IOException e) {
			throw new IllegalStateException("H2 데이터베이스 디렉터리를 만들 수 없습니다.", e);
		}
	}

	@Bean
	public WebMvcConfigurer uploadResourceConfigurer() throws IOException {
		String uploadLocation = FileUploadUtil.getUploadDirectory()
				.toUri()
				.toString();
		return new WebMvcConfigurer() {
			@Override
			public void addResourceHandlers(ResourceHandlerRegistry registry) {
				registry.addResourceHandler("/upload/**")
						.addResourceLocations(uploadLocation);
			}
		};
	}

	@Bean
	public SqlSessionFactory sqlSessionFactory(DataSource dataSource) throws Exception {
		SqlSessionFactoryBean factoryBean = new SqlSessionFactoryBean();
		factoryBean.setDataSource(dataSource);
		factoryBean.setTypeAliasesPackage("com.icia.movieinfo.dto");
		factoryBean.setMapperLocations(
				new PathMatchingResourcePatternResolver()
						.getResources("classpath:mappers/*.xml"));
		return factoryBean.getObject();
	}

	@Bean
	public SqlSessionTemplate sqlSessionTemplate(SqlSessionFactory sqlSessionFactory) {
		return new SqlSessionTemplate(sqlSessionFactory);
	}

}
