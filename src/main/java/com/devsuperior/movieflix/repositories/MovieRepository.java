package com.devsuperior.movieflix.repositories;

import com.devsuperior.movieflix.entities.Movie;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;


public interface MovieRepository extends JpaRepository<Movie, Long> {

    @Query("""
            SELECT m FROM Movie m
            JOIN FETCH m.genre
            WHERE m.id = :id
            """)
    Optional<Movie> findByIdWithGenre(Long id);

    @Query("""
            SELECT m FROM Movie m
            JOIN FETCH m.genre g
            WHERE (:genreId = 0 or g.id = :genreId)
            """
    )
    Page<Movie> findByGenreOptional(Long genreId, Pageable pageable);

    @Query("""
            SELECT m FROM Movie m
            JOIN FETCH m.reviews r
            WHERE m.id = :movieId
            """
    )
    List<Movie> findReviewsByMovie(Long movieId);
}
