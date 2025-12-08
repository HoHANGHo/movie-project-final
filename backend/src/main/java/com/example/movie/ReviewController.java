package com.example.movie;

import org.springframework.web.bind.annotation.*;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;
import java.util.*;

@RestController
@RequestMapping("/api/reviews")
@CrossOrigin(origins = "*") // 리액트(3000번)에서 오는 요청 허용
public class ReviewController {

    private final String DATA_FILE = "database.json"; // 데이터 저장 파일명
    private List<Review> movieReviews = new ArrayList<>();
    private final ObjectMapper mapper = new ObjectMapper(); // JSON 변환기

    // 1. 서버 켜질 때 파일 로딩 (Node.js의 fs.existsSync 로직 구현)
    public ReviewController() {
        try {
            File file = new File(DATA_FILE);
            if (file.exists()) {
                Review[] loaded = mapper.readValue(file, Review[].class);
                movieReviews = new ArrayList<>(Arrays.asList(loaded));
                System.out.println("📂 데이터 로드 완료: " + movieReviews.size() + "개");
            } else {
                System.out.println("📂 데이터 파일이 없어 새로 시작합니다.");
                saveToFile();
            }
        } catch (IOException e) {
            System.out.println("❌ 데이터 로드 실패: " + e.getMessage());
        }
    }

    // [함수] 파일 저장 (Node.js의 saveToFile 함수 구현)
    private void saveToFile() {
        try {
            mapper.writerWithDefaultPrettyPrinter().writeValue(new File(DATA_FILE), movieReviews);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // 2. 조회 (GET)
    @GetMapping
    public List<Review> getReviews() {
        return movieReviews;
    }

    // 3. 추가 (POST) - Node.js의 기본값 처리 로직 포함
    @PostMapping
    public Review addReview(@RequestBody Review newReview) {
        // ID 생성 (Date.now()와 동일)
        newReview.setId(System.currentTimeMillis());

        // Node.js 코드의 "|| 'default.jpg'" 같은 기본값 처리
        if (newReview.getImageName() == null || newReview.getImageName().isEmpty()) {
            newReview.setImageName("default.jpg");
        }
        if (newReview.getGenre() == null || newReview.getGenre().isEmpty()) {
            newReview.setGenre("기타");
        }
        if (newReview.getWatchStatus() == null || newReview.getWatchStatus().isEmpty()) {
            newReview.setWatchStatus("watched");
        }

        movieReviews.add(newReview);
        saveToFile(); // 저장
        return newReview;
    }

    // 4. 수정 (PUT)
    @PutMapping("/{id}")
    public Review updateReview(@PathVariable Long id, @RequestBody Review updates) {
        for (int i = 0; i < movieReviews.size(); i++) {
            Review review = movieReviews.get(i);
            if (review.getId().equals(id)) {
                // 기존 ID 유지하면서 내용 덮어쓰기
                updates.setId(id);
                
                // 기존 값 업데이트
                review.setMovieTitle(updates.getMovieTitle());
                review.setRating(updates.getRating());
                review.setReview(updates.getReview());
                review.setImageName(updates.getImageName());
                review.setGenre(updates.getGenre());
                review.setWatchStatus(updates.getWatchStatus());
                review.setIsSpoiler(updates.getIsSpoiler());
                review.setIsFavorite(updates.getIsFavorite());
                
                movieReviews.set(i, review);
                saveToFile(); // 저장
                return review;
            }
        }
        return null; // 못 찾음
    }

    // 5. 삭제 (DELETE)
    @DeleteMapping("/{id}")
    public String deleteReview(@PathVariable Long id) {
        boolean removed = movieReviews.removeIf(r -> r.getId().equals(id));
        if (removed) {
            saveToFile();
            return "Deleted";
        }
        return "Not Found";
    }
}