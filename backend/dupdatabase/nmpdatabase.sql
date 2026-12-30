/*
SQLyog Community v13.3.0 (64 bit)
MySQL - 8.4.3 : Database - nmp_db
*********************************************************************
*/

/*!40101 SET NAMES utf8 */;

/*!40101 SET SQL_MODE=''*/;

/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;
CREATE DATABASE /*!32312 IF NOT EXISTS*/`nmp_db` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;

USE `nmp_db`;

/*Table structure for table `app_users` */

DROP TABLE IF EXISTS `app_users`;

CREATE TABLE `app_users` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `firebase_uid` varchar(128) NOT NULL,
  `email` varchar(255) DEFAULT NULL,
  `display_name` varchar(100) DEFAULT NULL,
  `created_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uq_app_users_firebase_uid` (`firebase_uid`),
  UNIQUE KEY `uq_app_users_email` (`email`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/*Data for the table `app_users` */

insert  into `app_users`(`id`,`firebase_uid`,`email`,`display_name`,`created_at`,`updated_at`) values 
(1,'demo_firebase_uid_001','user1@example.com','User One','2026-12-23 16:57:10','2026-12-23 16:57:10'),
(2,'demo_firebase_uid_002','user2@example.com','User Two','2026-12-23 16:57:10','2026-12-23 16:57:10'),
(3,'demo_firebase_uid_003','user3@example.com','User Three','2026-12-23 16:57:10','2026-12-23 16:57:10');

/*Table structure for table `appliances` */

DROP TABLE IF EXISTS `appliances`;

CREATE TABLE `appliances` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `user_id` bigint unsigned NOT NULL,
  `name` varchar(100) NOT NULL,
  `power_watt` decimal(10,2) NOT NULL,
  `unit_quantity` int unsigned NOT NULL DEFAULT '1',
  `usage_per_hour` decimal(2,0) NOT NULL,
  `category` varchar(100) NOT NULL,
  `is_active` tinyint(1) NOT NULL DEFAULT '1',
  `created_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_appliances_user_id` (`user_id`),
  CONSTRAINT `fk_appliances_user` FOREIGN KEY (`user_id`) REFERENCES `app_users` (`id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/*Data for the table `appliances` */

insert  into `appliances`(`id`,`user_id`,`name`,`power_watt`,`unit_quantity`,`usage_per_hour`,`category`,`is_active`,`created_at`,`updated_at`) values 
(1,1,'Kipas Angin',45.00,1,8,'Ruang',1,'2026-12-23 16:57:10','2026-12-23 16:57:10'),
(2,1,'Lampu LED',10.00,4,6,'Ruang',1,'2026-12-23 16:57:10','2026-12-23 16:57:10'),
(3,1,'Televisi',100.00,1,5,'Ruang',1,'2026-12-23 16:57:10','2026-12-23 16:57:10'),
(4,2,'Kulkas',150.00,1,24,'Dapur',1,'2026-12-23 16:57:10','2026-12-23 16:57:10'),
(5,2,'Rice Cooker',300.00,1,2,'Dapur',1,'2026-12-23 16:57:10','2026-12-23 16:57:10'),
(6,2,'Laptop',65.00,1,7,'Lainnya',1,'2026-12-23 16:57:10','2026-12-23 16:57:10'),
(7,3,'AC',800.00,1,8,'Ruang',1,'2026-12-23 16:57:10','2026-12-23 16:57:10'),
(8,3,'Mesin Cuci',400.00,1,1,'Lainnya',1,'2026-12-23 16:57:10','2026-12-23 16:57:10'),
(9,3,'Lampu LED',12.00,5,6,'Ruang',1,'2026-12-23 16:57:10','2026-12-23 16:57:10');

/*Table structure for table `saving_simulations` */

DROP TABLE IF EXISTS `saving_simulations`;

CREATE TABLE `saving_simulations` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `user_id` bigint unsigned NOT NULL,
  `simulation_name` varchar(100) DEFAULT NULL,
  `created_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_simulations_user_id` (`user_id`),
  CONSTRAINT `fk_simulations_user` FOREIGN KEY (`user_id`) REFERENCES `app_users` (`id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/*Data for the table `saving_simulations` */

/*Table structure for table `simulation_items` */

DROP TABLE IF EXISTS `simulation_items`;

CREATE TABLE `simulation_items` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `simulation_id` bigint unsigned NOT NULL,
  `appliance_id` bigint unsigned DEFAULT NULL,
  `appliance_name` varchar(100) NOT NULL,
  `power_watt` decimal(10,2) NOT NULL,
  `quantity` int unsigned NOT NULL,
  `original_hours_per_day` decimal(4,2) NOT NULL,
  `reduced_hours_per_day` decimal(4,2) NOT NULL,
  `days_per_month` tinyint unsigned NOT NULL DEFAULT '30',
  PRIMARY KEY (`id`),
  KEY `idx_simulation_items_simulation_id` (`simulation_id`),
  KEY `idx_simulation_items_appliance_id` (`appliance_id`),
  CONSTRAINT `fk_simulation_items_appliance` FOREIGN KEY (`appliance_id`) REFERENCES `appliances` (`id`) ON DELETE SET NULL ON UPDATE CASCADE,
  CONSTRAINT `fk_simulation_items_simulation` FOREIGN KEY (`simulation_id`) REFERENCES `saving_simulations` (`id`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `chk_simulation_items_days` CHECK (((`days_per_month` >= 1) and (`days_per_month` <= 31))),
  CONSTRAINT `chk_simulation_items_hours` CHECK (((`original_hours_per_day` >= 0) and (`original_hours_per_day` <= 24) and (`reduced_hours_per_day` >= 0) and (`reduced_hours_per_day` <= `original_hours_per_day`))),
  CONSTRAINT `chk_simulation_items_power` CHECK ((`power_watt` > 0)),
  CONSTRAINT `chk_simulation_items_quantity` CHECK ((`quantity` > 0))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/*Data for the table `simulation_items` */

/*Table structure for table `user_settings` */

DROP TABLE IF EXISTS `user_settings`;

CREATE TABLE `user_settings` (
  `user_id` bigint unsigned NOT NULL,
  `power_group_va` int unsigned DEFAULT NULL,
  `tariff_per_kwh` decimal(12,2) NOT NULL DEFAULT '0.00',
  `monthly_budget` decimal(12,2) DEFAULT NULL,
  `notification_enabled` tinyint(1) NOT NULL DEFAULT '1',
  `created_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`user_id`),
  CONSTRAINT `fk_user_settings_user` FOREIGN KEY (`user_id`) REFERENCES `app_users` (`id`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `chk_user_settings_budget` CHECK (((`monthly_budget` is null) or (`monthly_budget` >= 0))),
  CONSTRAINT `chk_user_settings_tariff` CHECK ((`tariff_per_kwh` >= 0))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/*Data for the table `user_settings` */

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;
