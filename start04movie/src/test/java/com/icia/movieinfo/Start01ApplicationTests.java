package com.icia.movieinfo;

import com.icia.movieinfo.dao.MovieDao;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class Start01ApplicationTests {

	@Autowired
	private MovieDao movieDao;

	@Test
	void contextLoads() {
	}

	@Test
	void h2SchemaAndMovieListQueryAreAvailable() {
		assertNotNull(movieDao.getMovieList(Map.of("pageNum", 0, "listCnt", 5)));
	}

}
