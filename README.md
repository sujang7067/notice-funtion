# Notice Management API

공지사항 관리 시스템입니다. 회사 내부 공지사항을 등록하고 관리할 수 있는 REST API 서버입니다.

> 개발하면서 Spring Boot 3 버전의 변화된 부분들을 익히고자 만든 토이 프로젝트입니다.

## 기능들
- ✅ 공지사항 CRUD (등록/수정/삭제/조회)  
- ✅ 파일 첨부 기능 (여러개 파일 업로드 가능)
- ✅ 검색 기능 (제목/내용/작성자로 검색)
- ✅ 조회수 카운팅
- ✅ 페이징 처리
- ✅ 캐싱 적용 (Redis)

## 사용 기술
**Backend**
- Java 17
- Spring Boot 3.2.5
- Spring Data JPA
- H2 Database (개발용)
- Redis (캐싱)

**Testing**  
- Spock Framework
- Groovy

**문서화**
- Swagger UI

## 실행 방법

```bash
# 프로젝트 클론
git clone [repository-url]
cd notice-funtion

# 빌드 & 실행
mvn spring-boot:run
```

서버 실행 후 브라우저에서 확인:
- API 문서: http://localhost:8080/swagger-ui/index.html  
- H2 DB 콘솔: http://localhost:8080/h2-console

## API 엔드포인트

### 공지사항 관리
```
POST   /api/notices           # 공지사항 등록
GET    /api/notices           # 공지사항 목록 (검색/페이징)
GET    /api/notices/{id}      # 공지사항 상세 조회
PUT    /api/notices/{id}      # 공지사항 수정  
DELETE /api/notices/{id}      # 공지사항 삭제
```

### 검색 파라미터
- `keyword`: 검색어
- `titleOnly`: 제목만 검색 (true/false)  
- `startDate`: 검색 시작일
- `endDate`: 검색 종료일
- `offset`: 페이지 오프셋
- `limit`: 페이지 크기

## 테스트 실행

```bash
mvn test
```

## 아키텍처 구조

Clean Architecture 패턴을 적용했습니다.

```
├── controller/     # REST API 엔드포인트
├── service/       # 비즈니스 로직
├── domain/        # 도메인 엔티티 (순수 Java)
├── store/         # 데이터 저장소 (JPA)
├── sdo/          # 데이터 전송 객체
└── config/       # 설정 클래스들
```

### 주요 특징
- **SDO 패턴**: Qdo(Query), Cdo(Command), Udo(Update), Rdo(Response) 분리
- **캐싱**: Redis 기반 다층 캐싱 전략
- **N+1 문제 해결**: Fetch Join 및 Batch Size 적용
- **인덱스 최적화**: 검색 성능 향상

## 성능 최적화

### 캐싱 전략
- **목록 조회**: 5분 캐싱
- **상세 조회**: 30분 캐싱  
- **검색 결과**: 10분 캐싱

### DB 최적화
- 조회수 증가 시에만 업데이트
- 페이징으로 메모리 절약
- Lazy Loading으로 불필요한 조인 방지

## 개발하면서 배운 점

- Spring Boot 3에서 달라진 부분들 (특히 security 설정)
- Redis 캐싱 적용할 때 직렬화 문제 해결
- N+1 문제를 실제로 겪어보고 해결해봄
- Clean Architecture가 실제로 테스트하기 좋다는걸 체감

## TODO
- [ ] 실제 파일 스토리지 연동 (현재는 DB에 바이너리 저장)
- [ ] 공지사항 공개/비공개 설정
- [ ] 사용자 권한 관리
- [ ] 이메일 알림 기능