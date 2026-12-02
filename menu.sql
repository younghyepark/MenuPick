CREATE DATABASE IF NOT EXISTS kongju
DEFAULT CHARACTER SET utf8mb4
COLLATE utf8mb4_0900_ai_ci;

USE kongju;

-- MySQL dump 10.13  Distrib 8.0.43, for Win64 (x86_64)
--
-- Host: 127.0.0.1    Database: kongju
-- ------------------------------------------------------
-- Server version 8.0.43

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@character_set_results */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `menu`
--

DROP TABLE IF EXISTS `menu`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `menu` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `name` varchar(100) NOT NULL,
  `category` varchar(50) NOT NULL,
  `description` text NOT NULL,
  `allergens` varchar(255) DEFAULT NULL,
  `type` varchar(20) NOT NULL,
  `calorie_level` varchar(20) NOT NULL,
  `speed` varchar(20) NOT NULL,
  `price_level` varchar(20) NOT NULL,
  `spiciness` varchar(20) NOT NULL,
  `dining_style` varchar(20) NOT NULL,
  `emotional_intent` varchar(20) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=42 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `menu`
--

LOCK TABLES `menu` WRITE;
/*!40000 ALTER TABLE `menu` DISABLE KEYS */;
INSERT INTO `menu` VALUES (1,'김치찌개','한식','칼칼하고 따뜻한 국물 요리','대두','soup','medium','fast','cheap','spicy','group','refresh'),(2,'비빔밥','한식','다양한 나물과 고추장을 비벼 먹는 대표 한식','대두,밀','rice','medium','slow','cheap','spicy','solo','recovery'),(3,'불고기','한식','달콤한 양념에 구운 소고기 요리',NULL,'rice','high','slow','premium','sweet','group','refresh'),(4,'된장찌개','한식','구수한 된장 국물 요리','대두','soup','low','fast','cheap','clean','solo','recovery'),(5,'삼계탕','한식','닭과 인삼을 넣어 끓인 보양식',NULL,'soup','high','slow','premium','clean','group','recovery'),(6,'갈비탕','한식','소갈비를 푹 고아낸 맑고 진한 국물 요리',NULL,'soup','high','slow','premium','clean','group','recovery'),(7,'잡채','한식','당면과 채소, 고기를 볶아낸 대표 잔치 음식','대두,밀','rice','medium','slow','cheap','clean','group','refresh'),(8,'제육볶음','한식','매콤한 양념에 볶은 돼지고기 요리',NULL,'rice','high','fast','cheap','spicy','group','refresh'),(9,'크림 파스타','양식','부드러운 크림 소스의 파스타','우유,밀','rice','high','slow','premium','clean','solo','recovery'),(10,'스테이크','양식','육즙 가득한 프리미엄 스테이크',NULL,'rice','high','slow','premium','clean','group','refresh'),(11,'양송이 스프','양식','부드럽고 따뜻한 크림 스프','우유','soup','low','fast','cheap','clean','solo','recovery'),(12,'오리지날 피자','양식','치즈와 토핑이 기본으로 들어간 오리지날 피자','우유,밀','rice','high','slow','cheap','sweet','group','refresh'),(13,'리조또','양식','크리미한 식감의 이탈리아식 밥 요리','우유','rice','medium','slow','premium','clean','solo','recovery'),(14,'까르보나라 파스타','양식','계란과 치즈로 만든 크리미한 파스타','우유,밀','rice','high','slow','premium','clean','solo','refresh'),(15,'치킨 샐러드','양식','닭고기와 신선한 채소를 곁들인 샐러드',NULL,'rice','low','fast','cheap','clean','solo','refresh'),(16,'토마토 스프','양식','상큼한 토마토로 만든 따뜻한 스프',NULL,'soup','low','fast','cheap','clean','solo','refresh'),(17,'초밥 세트','일식','다양한 생선으로 만든 신선한 초밥','생선','rice','low','fast','premium','clean','group','refresh'),(18,'우동','일식','쫄깃한 면발과 시원한 국물의 우동','대두,밀','soup','medium','slow','cheap','clean','group','refresh'),(19,'라멘','일식','진한 육수와 면발이 어우러진 라멘','밀,계란','soup','high','fast','cheap','spicy','solo','refresh'),(20,'가츠동','일식','돈가스를 올린 덮밥 요리','밀,계란','rice','high','fast','cheap','clean','solo','recovery'),(21,'오므라이스','일식','계란으로 감싼 밥과 케첩 소스','계란,밀','rice','medium','fast','cheap','sweet','solo','refresh'),(22,'돈카츠','일식','바삭하게 튀긴 일본식 돈가스','밀,계란','rice','high','fast','cheap','clean','solo','refresh'),(23,'미소시루','일식','일본식 된장국','대두','soup','low','fast','cheap','clean','solo','recovery'),(24,'사시미 세트','일식','신선한 생선회 모듬','생선','rice','low','fast','premium','clean','group','refresh'),(25,'매운 라면','분식','얼큰하고 매운맛이 특징인 라면','밀,계란','soup','high','fast','cheap','spicy','solo','refresh'),(26,'야채김밥','분식','신선한 채소를 넣은 기본 김밥','계란','rice','low','fast','cheap','clean','solo','refresh'),(27,'참치김밥','분식','참치와 마요네즈를 넣은 김밥','대두,계란','rice','medium','fast','cheap','clean','solo','refresh'),(28,'치즈김밥','분식','치즈를 넣어 고소한 맛을 더한 김밥','밀,계란','rice','medium','fast','cheap','clean','solo','refresh'),(29,'떡볶이','분식','매콤달콤한 소스의 떡볶이','밀','soup','high','fast','cheap','spicy','group','refresh'),(30,'튀김 세트','분식','다양한 튀김을 즐길 수 있는 메뉴','밀,계란','rice','high','fast','cheap','clean','group','refresh'),(31,'쫄면','분식','매콤한 양념에 쫄깃한 면발을 비벼 먹는 요리','밀','rice','medium','fast','cheap','spicy','solo','refresh'),(32,'떡꼬치','분식','떡을 꼬치에 꽂아 매콤달콤한 소스를 바른 간식','밀','rice','medium','fast','cheap','spicy','solo','refresh'),(33,'불고기 타코','퓨전','한국식 불고기를 활용한 멕시칸 타코',NULL,'rice','medium','fast','premium','sweet','group','refresh'),(34,'치즈 떡볶이','퓨전','매콤한 떡볶이에 치즈를 더한 퓨전 요리',NULL,'soup','high','fast','cheap','spicy','group','refresh'),(35,'김치 피자','퓨전','김치를 활용한 독특한 피자','밀','rice','high','slow','cheap','spicy','group','refresh'),(36,'스시 버거','퓨전','밥과 생선을 활용한 독특한 버거','생선,밀','rice','medium','fast','premium','clean','solo','refresh'),(37,'라면 샐러드','퓨전','라면 면발을 활용한 독특한 샐러드','밀','rice','low','fast','cheap','clean','solo','refresh'),(38,'불닭 파스타','퓨전','매운 불닭 소스를 활용한 파스타','밀','rice','high','slow','premium','spicy','solo','refresh'),(39,'타코 샐러드','퓨전','타코 재료를 활용한 샐러드',NULL,'rice','low','fast','cheap','clean','group','refresh'),(40,'치즈 라멘','퓨전','라멘에 치즈를 더한 퓨전 국물 요리','밀','soup','high','fast','cheap','spicy','solo','refresh');
/*!40000 ALTER TABLE `menu` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-12-13 16:15:08
