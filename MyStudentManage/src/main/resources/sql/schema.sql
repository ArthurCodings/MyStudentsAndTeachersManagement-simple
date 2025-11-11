-- MySQL dump 10.13  Distrib 8.0.41, for Win64 (x86_64)
--
-- Host: localhost    Database: my_student_manage
-- ------------------------------------------------------
-- Server version	8.0.41

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `class`
--

DROP TABLE IF EXISTS `class`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `class` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `name` varchar(50) NOT NULL COMMENT '班级名称（唯一）',
  `classroom` varchar(20) DEFAULT NULL COMMENT '班级教室',
  `head_teacher` varchar(20) DEFAULT NULL COMMENT '班主任',
  `start_date` date DEFAULT NULL COMMENT '开课时间',
  `end_date` date DEFAULT NULL COMMENT '结课时间',
  `statu` varchar(10) DEFAULT '未开始' COMMENT '开班状态',
  `subjects` varchar(30) DEFAULT NULL COMMENT '授课科目',
  `created_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `name` (`name`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='班级信息表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `class`
--

LOCK TABLES `class` WRITE;
/*!40000 ALTER TABLE `class` DISABLE KEYS */;
INSERT INTO `class` VALUES (1,'2023级软件工程一班','A301','李思思','2023-09-01','2024-06-30','进行中','Java,数据库,数据结构','2025-04-25 22:29:36','2025-04-29 20:29:24'),(2,'2023级计算机科学二班','B205','陈帆凡','2023-09-05','2024-07-10','进行中','Python,算法,操作系统','2025-04-25 22:29:36','2025-04-25 22:29:36'),(3,'2024级人工智能实验班','C101','刘谦','2024-03-01',NULL,'未开始','机器学习,深度学习','2025-04-25 22:29:36','2025-04-25 22:29:36'),(4,'2023级网络技术一班','B301','张老师','2024-09-01','2025-06-30','进行中','语文,数学,英语,物理','2024-08-25 15:30:00','2025-04-26 16:12:52'),(5,'2024级大数据分析班','E307','张学友','2024-02-15',NULL,'未开始','Hadoop,Spark','2025-04-25 22:29:36','2025-04-25 22:29:36'),(8,'2025级软件工程','D302','吴建新','2024-07-06',NULL,'','','2025-04-29 20:37:30','2025-04-29 21:01:14'),(9,'2025级黄小鸭嘎嘎班','C204','Arthur',NULL,NULL,'','','2025-07-27 13:39:31','2025-07-27 13:39:31');
/*!40000 ALTER TABLE `class` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `college`
--

DROP TABLE IF EXISTS `college`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `college` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '唯一主键',
  `name` varchar(50) NOT NULL COMMENT '学院名称',
  `created_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `name` (`name`)
) ENGINE=InnoDB AUTO_INCREMENT=25 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='学院表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `college`
--

LOCK TABLES `college` WRITE;
/*!40000 ALTER TABLE `college` DISABLE KEYS */;
INSERT INTO `college` VALUES (2,'经商管理学院','2025-04-23 22:59:45','2025-04-25 15:25:21'),(3,'电气自动化学院','2025-04-23 22:59:45','2025-04-26 00:53:05'),(6,'植物培育学院','2025-04-25 15:28:34','2025-04-25 15:28:34'),(7,'软件与大数据学院','2025-04-24 01:36:07','2025-04-24 01:36:07'),(8,'音乐艺术学院','2025-04-25 15:25:21','2025-04-25 16:45:30'),(9,'体育功夫学院','2025-04-25 15:25:21','2025-04-25 16:33:01'),(10,'电影学院','2025-04-25 15:25:21','2025-04-25 15:25:21'),(12,'新媒体学院','2025-04-25 15:25:21','2025-04-25 15:25:21'),(13,'戏剧学院','2025-04-25 15:25:21','2025-04-25 15:25:21'),(14,'计算机科研学院','2025-04-25 15:25:21','2025-04-25 15:25:21'),(15,'嵌入式开发学院','2025-04-26 00:48:00','2025-04-26 00:48:13'),(16,'汽车维修学院','2025-04-26 00:49:14','2025-04-26 00:50:47'),(20,'今晚打老虎','2025-04-28 00:42:38','2025-04-28 00:42:38'),(22,'伯虎点秋香','2025-04-28 01:09:30','2025-04-28 01:09:30'),(23,'九品芝麻官','2025-04-28 01:10:42','2025-04-28 01:10:42'),(24,'垃圾管理学院','2025-07-27 13:45:12','2025-07-27 13:45:12');
/*!40000 ALTER TABLE `college` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `score`
--

DROP TABLE IF EXISTS `score`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `score` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `student_id` varchar(12) NOT NULL COMMENT '学号',
  `student_name` varchar(20) NOT NULL COMMENT '学生姓名',
  `class_name` varchar(20) DEFAULT NULL COMMENT '所在班级',
  `chinese` decimal(5,2) DEFAULT NULL COMMENT '语文成绩',
  `math` decimal(5,2) DEFAULT NULL COMMENT '数学成绩',
  `english` decimal(5,2) DEFAULT NULL COMMENT '英语成绩',
  `physics` decimal(5,2) DEFAULT NULL COMMENT '物理成绩',
  `chemistry` decimal(5,2) DEFAULT NULL COMMENT '化学成绩',
  `biology` decimal(5,2) DEFAULT NULL COMMENT '生物成绩',
  `total_score` decimal(6,2) DEFAULT NULL COMMENT '总分',
  `average_score` decimal(5,2) DEFAULT NULL COMMENT '平均分',
  `exam_date` date DEFAULT NULL COMMENT '考试日期',
  `remark` varchar(200) DEFAULT NULL COMMENT '备注',
  `created_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_student_id` (`student_id`) COMMENT '学号索引',
  KEY `idx_class_name` (`class_name`) COMMENT '班级名称索引'
) ENGINE=InnoDB AUTO_INCREMENT=17 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='学生成绩表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `score`
--

LOCK TABLES `score` WRITE;
/*!40000 ALTER TABLE `score` DISABLE KEYS */;
INSERT INTO `score` VALUES (1,'S2023002','王浩宇','2023级软件工程一班',85.50,92.00,88.50,90.00,87.50,89.00,532.50,88.75,'2025-01-15','期末考试成绩优秀-测试','2025-04-25 22:29:36','2025-10-23 15:48:41'),(2,'S2023003','林晓萱','2023级计算机科学二班',92.00,95.50,90.00,88.50,91.00,93.50,550.50,91.75,'2025-01-15','成绩优异','2025-04-25 22:29:36','2025-04-25 22:29:36'),(3,'S2023004','张伟杰','2023级计算机科学二班',78.50,82.00,75.50,80.00,79.00,81.50,476.50,79.42,'2025-01-15','需要加强学习','2025-04-25 22:29:36','2025-04-25 22:29:36'),(4,'S2023005','黄思颖','2024级人工智能实验班',88.00,90.50,87.00,92.00,89.50,91.00,538.00,89.67,'2025-01-15','表现良好','2025-04-25 22:29:36','2025-04-25 22:29:36'),(5,'S2023006','吴俊辉','2023级网络技术一班',82.50,85.00,80.50,84.00,83.50,86.00,501.50,83.58,'2025-01-15','成绩稳定','2025-04-25 22:29:36','2025-04-25 22:29:36'),(6,'S2023007','周雅婷','2023级计算机科学二班',90.00,93.50,89.00,91.50,92.00,90.50,546.50,91.08,'2025-01-15','优秀学生','2025-04-25 22:29:36','2025-04-25 22:29:36'),(7,'S2023008','徐志强','2024级大数据分析班',76.50,79.00,74.50,78.00,77.50,80.00,465.50,77.58,'2025-01-15','有进步空间','2025-04-25 22:29:36','2025-04-25 22:29:36'),(8,'S2023009','郑欣怡','2023级软件工程一班',86.00,88.50,85.50,87.00,86.50,89.00,522.50,87.08,'2025-01-15','表现优秀','2025-04-25 22:29:36','2025-04-25 22:29:36'),(9,'S2023010','高天宇','2024级人工智能实验班',91.50,94.00,90.50,93.00,92.50,91.00,552.50,92.08,'2025-01-15','成绩突出','2025-04-25 22:29:36','2025-04-25 22:29:36'),(10,'S2023011','赵婉清','2023级网络技术一班',84.00,87.50,83.00,86.00,85.50,88.00,514.00,85.67,'2025-01-15','稳步提升','2025-04-25 22:29:36','2025-04-25 22:29:36'),(11,'S2023012','孙明哲','2024级大数据分析班',80.50,83.00,79.50,82.00,81.50,84.00,490.50,81.75,'2025-01-15','中等水平','2025-04-25 22:29:36','2025-04-25 22:29:36'),(12,'S2023013','唐雨欣','2023级计算机科学二班',87.50,90.00,86.50,89.00,88.50,90.50,532.00,88.67,'2025-01-15','成绩良好','2025-04-25 22:29:36','2025-04-25 22:29:36'),(13,'S2023014','卢浩然','2023级软件工程一班',83.00,86.50,82.00,85.00,84.50,87.00,508.00,84.67,'2025-01-15','表现稳定','2025-04-25 22:29:36','2025-04-25 22:29:36'),(14,'S2023015','方若曦','2024级人工智能实验班',89.00,92.50,88.50,91.00,90.50,92.00,543.50,90.58,'2025-01-15','优秀表现','2025-04-25 22:29:36','2025-04-25 22:29:36'),(15,'123546','孙翊宸','2024级人工智能实验班',85.00,88.00,84.50,87.50,86.00,89.50,520.50,86.75,'2025-01-15','良好','2025-04-25 22:29:36','2025-04-25 22:29:36'),(16,'S2023002','王浩宇','2023级软件工程一班',1.00,1.00,1.00,1.00,1.00,1.00,6.00,1.00,'2025-10-01','测试','2025-10-23 15:49:07','2025-10-23 15:49:07');
/*!40000 ALTER TABLE `score` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `student`
--

DROP TABLE IF EXISTS `student`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `student` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `name` varchar(20) NOT NULL COMMENT '学生姓名',
  `student_id` varchar(12) NOT NULL COMMENT '学号（唯一）',
  `gender` tinyint DEFAULT NULL COMMENT '性别（0-女 1-男 ）',
  `phone` varchar(11) DEFAULT NULL COMMENT '手机号（唯一）',
  `address` varchar(100) DEFAULT NULL COMMENT '联系地址',
  `class_name` varchar(20) DEFAULT NULL COMMENT '所在班级',
  `absence_count` int DEFAULT '0' COMMENT '旷课次数',
  `demerit_score` int DEFAULT '0' COMMENT '违纪扣分',
  `created_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `student_id` (`student_id`),
  UNIQUE KEY `phone` (`phone`)
) ENGINE=InnoDB AUTO_INCREMENT=23 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='学生信息表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `student`
--

LOCK TABLES `student` WRITE;
/*!40000 ALTER TABLE `student` DISABLE KEYS */;
INSERT INTO `student` VALUES (2,'王浩宇','S2023002',1,'13800020002','上海市徐汇区','2023级软件工程一班',0,0,'2025-04-25 22:29:36','2025-04-25 22:29:36'),(3,'林晓萱','S2023003',0,'13800030003','广州市天河区','2023级计算机科学二班',1,2,'2025-04-25 22:29:36','2025-04-25 22:29:36'),(4,'张伟杰','S2023004',1,'13800040004','深圳市南山区','2023级计算机科学二班',3,1,'2025-04-25 22:29:36','2025-04-25 22:29:36'),(5,'黄思颖','S2023005',0,'13800050005','成都市武侯区','2024级人工智能实验班',0,0,'2025-04-25 22:29:36','2025-04-25 22:29:36'),(6,'吴俊辉','S2023006',1,'13800060006','杭州市余杭区','2023级网络技术一班',1,4,'2025-04-25 22:29:36','2025-05-01 21:07:08'),(7,'周雅婷','S2023007',0,'13800070007','南京市鼓楼区','2023级计算机科学二班',0,0,'2025-04-25 22:29:36','2025-04-25 22:29:36'),(8,'徐志强','S2023008',1,'13800080008','武汉市洪山区','2024级大数据分析班',2,3,'2025-04-25 22:29:36','2025-04-25 22:29:36'),(9,'郑欣怡','S2023009',0,'13800090009','西安市雁塔区','2023级软件工程一班',0,0,'2025-04-25 22:29:36','2025-04-25 22:29:36'),(10,'高天宇','S2023010',1,'13800100010','重庆市渝中区','2024级人工智能实验班',1,1,'2025-04-25 22:29:36','2025-04-25 22:29:36'),(11,'赵婉清','S2023011',0,'13800110011','苏州市工业园区','2023级网络技术一班',0,0,'2025-04-25 22:29:36','2025-04-26 16:12:52'),(12,'孙明哲','S2023012',1,'13800120012','天津市河西区','2024级大数据分析班',2,2,'2025-04-25 22:29:36','2025-04-25 22:29:36'),(13,'唐雨欣','S2023013',0,'13800130013','长沙市岳麓区','2023级计算机科学二班',0,0,'2025-04-25 22:29:36','2025-04-25 22:29:36'),(14,'卢浩然','S2023014',1,'13800140014','青岛市市南区','2023级软件工程一班',1,1,'2025-04-25 22:29:36','2025-04-25 22:29:36'),(15,'方若曦','S2023015',0,'13800150015','厦门市思明区','2024级人工智能实验班',0,0,'2025-04-25 22:29:36','2025-04-25 22:29:36'),(16,'孙翊宸','123546',1,'13800150017','青岛市市南区','2024级人工智能实验班',0,0,'2025-09-25 17:10:00','2025-10-16 16:46:03'),(21,'刘亦菲王','1234574',0,'13817912345','青岛市市南区','2023级网络技术一班',0,0,'2025-09-25 17:14:05','2025-10-16 16:46:03'),(22,'成亚东','SC202503',1,'13817964125','青岛市市南区','2025级黄小鸭嘎嘎班',0,0,'2025-10-15 20:27:46','2025-10-16 16:46:03');
/*!40000 ALTER TABLE `student` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `teacher`
--

DROP TABLE IF EXISTS `teacher`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `teacher` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name` varchar(10) DEFAULT '小白' COMMENT '昵称',
  `username` varchar(20) NOT NULL COMMENT '用户名',
  `password` varchar(20) DEFAULT '123456' COMMENT '密码',
  `image` varchar(300) DEFAULT NULL COMMENT '照片',
  `gender` int DEFAULT NULL COMMENT '性别：0-女，1-男',
  `age` int DEFAULT NULL COMMENT '年龄',
  `college` varchar(100) DEFAULT NULL,
  `phone` varchar(11) DEFAULT NULL COMMENT '电话',
  `position` varchar(10) DEFAULT NULL,
  `salary` int DEFAULT NULL COMMENT '薪资',
  `created_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `Username` (`username`) COMMENT '用户名唯一约束',
  UNIQUE KEY `Phone` (`phone`) COMMENT '电话唯一约束'
) ENGINE=InnoDB AUTO_INCREMENT=25 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='教师表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `teacher`
--

LOCK TABLES `teacher` WRITE;
/*!40000 ALTER TABLE `teacher` DISABLE KEYS */;
INSERT INTO `teacher` VALUES (4,'陈帆凡','chenfangfang','123456','51194715-d206-44f8-9d89-d7b3c9c57ddb.jpg',0,44,'经商管理学院','15632874152','教授',8000,'2019-11-05 10:15:00','2025-04-29 14:52:39'),(6,'王菲','wangfei','123456','51194715-d206-44f8-9d89-d7b3c9c57ddb.jpg',0,38,'软件与大数据学院','18912345678','教授',25000,'2020-05-10 09:00:00','2025-04-29 14:52:39'),(7,'成龙','chenglong','clong@2024','51194715-d206-44f8-9d89-d7b3c9c57ddb.jpg',1,45,'电气自动化学院','15900001111','院长',35000,'2018-08-15 14:30:00','2025-04-29 14:52:39'),(8,'刘亦菲','liuyifei','123456','51194715-d206-44f8-9d89-d7b3c9c57ddb.jpg',0,32,'戏剧学院','13876543210','副教授',18000,'2021-09-01 08:45:00','2025-04-29 16:54:17'),(9,'张艺兴','zhangyixing','zyx#5678','51194715-d206-44f8-9d89-d7b3c9c57ddb.jpg',1,29,'经济管理学院','17612349876','讲师',12000,'2022-07-20 10:30:00','2025-04-29 14:52:39'),(10,'周杰伦','zhoujielun','123456','51194715-d206-44f8-9d89-d7b3c9c57ddb.jpg',1,43,'音乐艺术学院','13344556677','教授',28000,'2019-03-15 13:15:00','2025-04-29 14:52:39'),(11,'李小龙','lixiaolong','lxl@2023','51194715-d206-44f8-9d89-d7b3c9c57ddb.jpg',1,50,'体育功夫学院','18811223344','特聘教授',40000,'2025-04-24 15:57:05','2025-04-29 14:52:39'),(13,'刘谦','liuqian','magic2024','51194715-d206-44f8-9d89-d7b3c9c57ddb.jpg',1,35,'电气自动化学院','18600998877','副教授',20000,'2025-04-24 15:57:05','2025-05-01 20:52:27'),(14,'杨幂','yangmi','123456','51194715-d206-44f8-9d89-d7b3c9c57ddb.jpg',0,36,'新媒体学院','13112345678','讲师',15000,'2025-04-24 15:57:05','2025-04-29 14:52:39'),(15,'黄渤','huangbo','hb_actor','51194715-d206-44f8-9d89-d7b3c9c57ddb.jpg',1,48,'戏剧学院','13788990011','教授',30000,'2025-04-24 15:57:05','2025-04-29 14:52:39'),(16,'李峋','lixun','123456','51194715-d206-44f8-9d89-d7b3c9c57ddb.jpg',1,21,'计算机科研学院','11111111111','天才',50000,'2025-04-24 22:02:31','2025-04-29 14:52:39'),(18,'唐伯虎','tangbohu','123456','51194715-d206-44f8-9d89-d7b3c9c57ddb.jpg',1,21,'今晚打老虎','13800138111','心理辅导员',90000,'2025-04-28 20:27:13','2025-04-29 14:52:39'),(19,'尼克','nike','123456','51194715-d206-44f8-9d89-d7b3c9c57ddb.jpg',1,NULL,'今晚打老虎','13011011011','校长',NULL,'2025-04-28 22:00:00','2025-04-29 14:52:39'),(20,'朱迪','zhudi','123456','51194715-d206-44f8-9d89-d7b3c9c57ddb.jpg',0,NULL,'今晚打老虎','13800123456','校长',NULL,'2025-04-28 22:16:50','2025-04-29 14:52:39'),(22,'超级管理员','9527','','cde8b063-6237-49be-b0b0-9eef2a650237.jpg',1,NULL,'九品芝麻官','18874151574','超级管理员',NULL,'2025-04-29 14:07:31','2025-04-29 22:25:24'),(23,'丫头','yatou','123456','51194715-d206-44f8-9d89-d7b3c9c57ddb.jpg',1,19,'音乐艺术学院','18874151573','心理辅导员',NULL,'2025-04-29 14:49:16','2025-05-01 20:52:32'),(24,'王灵云','王灵云','123456','d0b12b5a-2516-4a88-96ba-a4ac3aa6febd.jpg',0,1000,'垃圾管理学院','18874151571','讲师',-9999,'2025-07-27 13:44:53','2025-07-27 13:45:22');
/*!40000 ALTER TABLE `teacher` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-10-23 19:26:02
