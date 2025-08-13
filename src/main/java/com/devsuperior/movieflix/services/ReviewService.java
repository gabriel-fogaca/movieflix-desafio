package com.devsuperior.movieflix.services;

import com.devsuperior.movieflix.dto.ReviewDTO;
import com.devsuperior.movieflix.dto.UserDTO;
import com.devsuperior.movieflix.entities.Movie;
import com.devsuperior.movieflix.entities.Review;
import com.devsuperior.movieflix.entities.User;
import com.devsuperior.movieflix.repositories.MovieRepository;
import com.devsuperior.movieflix.repositories.ReviewRepository;
import com.devsuperior.movieflix.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Service
public class ReviewService {

    @Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    private MovieRepository movieRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserService userService;

    @Transactional(readOnly = true)
    public List<ReviewDTO> findReviewsByMovie(Long id) {
        return reviewRepository.findReviewsByMovie(id).stream().map(ReviewDTO::new).toList();
    }

    @Transactional
    public ReviewDTO save(ReviewDTO reviewDTO) {
        Movie movieId  = movieRepository.getReferenceById(reviewDTO.getMovieId());

        UserDTO me = userService.getProfile();
        User user = userRepository.getReferenceById(me.getId());

        Review reviewEntity = new Review();
        reviewEntity.setText(reviewDTO.getText());
        reviewEntity.setMovie(movieId);
        reviewEntity.setUser(user);

        reviewEntity = reviewRepository.save(reviewEntity);
        return new ReviewDTO(
                reviewEntity.getId(),
                reviewEntity.getText(),
                reviewDTO.getMovieId(),
                me.getId(),
                me.getName(),
                me.getEmail()
        );
    }
}
