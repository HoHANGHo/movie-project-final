// server/server.js
const express = require('express');
const cors = require('cors');
const path = require('path');
const fs = require('fs'); // 파일 저장용

const app = express();
const PORT = process.env.PORT || 4000;

app.use(cors());
app.use(express.json());

// ✅ 데이터 영구 저장을 위한 파일 설정
const DATA_FILE = path.join(__dirname, 'database.json');

// 서버 켤 때 파일에서 데이터 로딩
let movieReviews = [];
try {
  if (fs.existsSync(DATA_FILE)) {
    const fileData = fs.readFileSync(DATA_FILE, 'utf8');
    movieReviews = JSON.parse(fileData);
    console.log(`📂 데이터 로드 완료: ${movieReviews.length}개`);
  } else {
    fs.writeFileSync(DATA_FILE, JSON.stringify([]));
  }
} catch (e) {
  console.error('데이터 로드 실패', e);
  movieReviews = [];
}

// 데이터 저장 함수
const saveToFile = () => {
  try {
    fs.writeFileSync(DATA_FILE, JSON.stringify(movieReviews, null, 2));
  } catch (e) {
    console.error('파일 저장 실패', e);
  }
};

// --- API ---

app.get('/api/reviews', (req, res) => {
  res.json(movieReviews);
});

app.post('/api/reviews', (req, res) => {
  // ✅ 새로 추가된 필드들 (genre, watchStatus 등)을 모두 받습니다.
  const { movieTitle, rating, review, imageName, genre, watchStatus, isSpoiler, isFavorite } = req.body;
  
  const newReview = {
    id: Date.now(),
    movieTitle,
    rating: Number(rating),
    review,
    imageName: imageName || 'default.jpg',
    genre: genre || '기타',            // 기본값
    watchStatus: watchStatus || 'watched',
    isSpoiler: isSpoiler || false,
    isFavorite: isFavorite || false
  };

  movieReviews.push(newReview);
  saveToFile(); // 파일에 저장
  res.status(201).json(newReview);
});

app.put('/api/reviews/:id', (req, res) => {
  const id = Number(req.params.id);
  const { movieTitle, rating, review, imageName, genre, watchStatus, isSpoiler, isFavorite } = req.body;
  const index = movieReviews.findIndex(item => item.id === id);

  if (index !== -1) {
    movieReviews[index] = {
      ...movieReviews[index],
      movieTitle,
      rating: Number(rating),
      review,
      imageName,
      genre,          // ✅ 업데이트
      watchStatus,    // ✅ 업데이트
      isSpoiler,      // ✅ 업데이트
      isFavorite      // ✅ 업데이트
    };
    saveToFile(); // 파일에 저장
    res.json(movieReviews[index]);
  } else {
    res.status(404).send('Not Found');
  }
});

app.delete('/api/reviews/:id', (req, res) => {
  const id = Number(req.params.id);
  movieReviews = movieReviews.filter(item => item.id !== id);
  saveToFile();
  res.send('Deleted');
});

// 리액트 빌드 파일 제공 (배포용 설정)
app.use(express.static(path.join(__dirname, 'build')));
app.get(/(.*)/, (req, res) => {
  res.sendFile(path.join(__dirname, 'build', 'index.html'));
});

app.listen(PORT, () => {
  console.log(`✅ 서버 실행 중: http://localhost:${PORT}`);
});