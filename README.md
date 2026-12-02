# 🍽️ MenuPick

**사용자 조건에 맞는 메뉴를 추천하는 웹 애플리케이션**

MenuPick은 사용자의 식사 조건과 취향을 바탕으로 메뉴를 추천하고, 메뉴 데이터를 조회 및 관리할 수 있는 웹 프로젝트입니다.

Spring Boot와 MySQL을 기반으로 구현했으며, MyBatis를 활용하여 SQL 쿼리와 데이터베이스 연동을 처리했습니다.

## 1. 프로젝트 소개

- **프로젝트명:** MenuPick
- **개발 목적:** 사용자 조건에 맞는 음식 메뉴 추천 및 메뉴 데이터 관리
- **개발 형태:** 웹 애플리케이션
- **데이터베이스:** MySQL

## 2. 주요 기능

### 2.1 사용자 맞춤형 메뉴 추천
- 요일별 설문을 통한 메뉴 추천
- 사용자의 선택 조건을 기반으로 메뉴 추천
- 음식 종류, 칼로리, 조리 속도, 가격 수준에 따른 메뉴 조회
- 매운맛, 식사 형태, 식사 목적에 따른 메뉴 조회

### 2.2 랜덤 메뉴 추천
- 랜덤 추천 버튼을 통한 메뉴 선택
- 카드 뽑기 방식의 메뉴 추천

### 2.3 메뉴 관리
- 메뉴 전체 조회
- 메뉴 상세 조회
- 메뉴 등록
- 메뉴 수정
- 메뉴 삭제

### 2.4 카테고리별 메뉴 조회
- 음식 카테고리별 메뉴 분류
- 카테고리에 따른 메뉴 목록 조회
- DISTINCT를 활용한 중복 없는 카테고리 목록 조회
- ORDER BY를 활용한 카테고리 정렬

## 3. 기술 스택

| 구분 | 기술 |
|---|---|
| Language | Java 17 |
| Framework | Spring Boot 3.5.7 |
| Database | MySQL |
| SQL Mapper | MyBatis 3.0.3 |
| Template Engine | Thymeleaf |
| Frontend | HTML, CSS |
| Build Tool | Gradle |

## 4. 데이터베이스 구성

### Database
- Database Name: `kongju`
- Character Set: `utf8mb4`
- Storage Engine: InnoDB

### Table: menu

메뉴 정보를 저장하는 테이블입니다.

| 컬럼명 | 설명 |
|---|---|
| id | 메뉴 고유 번호 (PK) |
| name | 메뉴명 |
| category | 음식 카테고리 |
| description | 메뉴 설명 |
| allergens | 알레르기 정보 |
| type | 음식 종류 |
| calorie_level | 칼로리 수준 |
| speed | 조리 속도 |
| price_level | 가격 수준 |
| spiciness | 매운맛 정도 |
| dining_style | 식사 형태 |
| emotional_intent | 식사 목적 |

### SQL 관리
- `menu.sql`을 통한 데이터베이스 및 테이블 생성
- 초기 메뉴 데이터 입력
- MyBatis Mapper XML을 통한 SQL 쿼리 관리

## 5. 프로젝트 구조

```text
MenuPick/
├── gradle/
│   └── wrapper/
├── src/
│   ├── main/
│   │   ├── java/com/example/demo/
│   │   │   ├── controller/
│   │   │   ├── dto/
│   │   │   ├── repository/
│   │   │   ├── service/
│   │   │   └── FoodPickApplication.java
│   │   └── resources/
│   │       ├── mapper/
│   │       ├── static/css/
│   │       ├── templates/
│   │       ├── application.yml
│   │       └── mybatis-config.xml
│   └── test/
├── menu.sql
├── build.gradle
├── settings.gradle
├── gradlew
└── gradlew.bat
```

## 6. 데이터베이스 설정 및 실행 방법

### 6.1 데이터베이스 생성

MySQL 8.0 환경에서 `menu.sql` 파일을 실행합니다.

```sql
source menu.sql;
```

### 6.2 환경변수 설정

데이터베이스 접속 정보는 환경변수로 관리합니다.

| 환경변수 | 설명 |
|---|---|
| DB_USERNAME | MySQL 계정 |
| DB_PASSWORD | MySQL 비밀번호 |

`application.yml` 설정 예시:

```yaml
spring:
  datasource:
    driver-class-name: com.mysql.cj.jdbc.Driver
    url: jdbc:mysql://localhost:3306/kongju?serverTimezone=Asia/Seoul&characterEncoding=UTF-8
    username: ${DB_USERNAME}
    password: ${DB_PASSWORD}
```

### 6.3 프로젝트 실행

Windows 환경에서 프로젝트 루트 디렉터리에서 실행합니다.

```bash
gradlew.bat bootRun
```

애플리케이션 기본 포트는 `8080`입니다.

브라우저에서 다음 주소로 접속합니다.

```text
http://localhost:8080
```

## 7. 프로젝트를 통해 학습한 내용

- Spring Boot와 MySQL 데이터베이스 연동
- MyBatis Mapper XML을 활용한 SQL 관리
- 데이터베이스 CRUD 구현
- 데이터베이스 테이블 및 컬럼 구성
- SQL을 통한 초기 데이터 생성 및 관리

## 8. 향후 개선 및 학습 계획

DB 엔지니어 직무 역량 강화를 위해 다음 내용을 추가로 학습하고 실습할 계획입니다.

- 인덱스 생성 및 조회 성능 비교
- EXPLAIN을 활용한 SQL 실행 계획 분석
- 데이터베이스 백업 및 복구 실습
- 사용자 계정 및 권한 관리
- SQL 성능 개선 과정 및 결과 문서화

## 9. GitHub

[MenuPick Repository](https://github.com/younghyepark/MenuPick)
