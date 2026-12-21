package com.icia.movieinfo;

import com.icia.movieinfo.dao.MovieDao;
import com.icia.movieinfo.dto.MovieDto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(properties = "spring.datasource.url=jdbc:h2:mem:movietest;MODE=MySQL;DATABASE_TO_LOWER=TRUE;DB_CLOSE_DELAY=-1")
class Start01ApplicationTests {

	@Autowired
	private MovieDao movieDao;

	@Test
	void contextLoads() {
	}

	@Test
	void movieMapperSupportsMySqlModeCrudAndPaging() {
		MovieDto olderMovie = new MovieDto();
		olderMovie.setM_name("Older movie");
		movieDao.movieInsert(olderMovie);

		MovieDto newerMovie = new MovieDto();
		newerMovie.setM_name("Newer movie");
		movieDao.movieInsert(newerMovie);

		Map<String, Integer> page = new HashMap<>();
		page.put("pageNum", 0);
		page.put("listCnt", 1);
		List<MovieDto> movies = movieDao.getMovieList(page);

		assertEquals(2, movieDao.cntMovie());
		assertEquals(1, movies.size());
		assertEquals("Newer movie", movies.get(0).getM_name());

		MovieDto selectedMovie = movieDao.movieSelect(movies.get(0).getM_code());
		selectedMovie.setM_name("Updated movie");
		movieDao.movieUpdate(selectedMovie);
		assertEquals("Updated movie",
				movieDao.movieSelect(selectedMovie.getM_code()).getM_name());

		page.put("listCnt", 2);
		List<MovieDto> allMovies = movieDao.getMovieList(page);
		movieDao.movieDelete(allMovies.get(1).getM_code());
		assertEquals(1, movieDao.cntMovie());
	}
}
