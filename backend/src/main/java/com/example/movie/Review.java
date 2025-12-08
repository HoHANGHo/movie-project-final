package com.example.movie;

public class Review {
    // 리액트에서 보내는 변수명과 토시 하나 안 틀리고 똑같아야 함!
    private Long id;
    private String movieTitle;
    private double rating;
    private String review;
    private String imageName;
    private String genre;
    private String watchStatus;
    private boolean isSpoiler;
    private boolean isFavorite;

    // 기본 생성자
    public Review() {}

    // Getter & Setter (자바 필수)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getMovieTitle() { return movieTitle; }
    public void setMovieTitle(String movieTitle) { this.movieTitle = movieTitle; }

    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = rating; }

    public String getReview() { return review; }
    public void setReview(String review) { this.review = review; }

    public String getImageName() { return imageName; }
    public void setImageName(String imageName) { this.imageName = imageName; }

    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }

    public String getWatchStatus() { return watchStatus; }
    public void setWatchStatus(String watchStatus) { this.watchStatus = watchStatus; }

    public boolean getIsSpoiler() { return isSpoiler; }
    public void setIsSpoiler(boolean isSpoiler) { this.isSpoiler = isSpoiler; }

    public boolean getIsFavorite() { return isFavorite; }
    public void setIsFavorite(boolean isFavorite) { this.isFavorite = isFavorite; }
}