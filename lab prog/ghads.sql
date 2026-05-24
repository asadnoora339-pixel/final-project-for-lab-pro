-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: May 24, 2026 at 05:32 AM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.0.30

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `ghads`
--

-- --------------------------------------------------------

--
-- Table structure for table `aid_distribution`
--

CREATE TABLE `aid_distribution` (
  `distribution_id` int(11) NOT NULL,
  `family_id` int(11) NOT NULL,
  `user_id` int(11) NOT NULL,
  `org_id` int(11) NOT NULL,
  `aid_type` varchar(100) NOT NULL,
  `distribution_date` date NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `aid_distribution`
--

INSERT INTO `aid_distribution` (`distribution_id`, `family_id`, `user_id`, `org_id`, `aid_type`, `distribution_date`) VALUES
(2, 1, 3, 3, 'Food Basket', '2026-05-21'),
(3, 2, 2, 1, 'Water', '2026-05-21'),
(13, 1, 2, 1, 'Medicine', '2026-05-23'),
(14, 3, 2, 1, 'Clothes', '2026-05-23'),
(15, 1, 1, 1, 'Water', '2026-05-24'),
(16, 5, 3, 3, 'Clothes', '2026-05-24'),
(17, 1, 2, 1, 'Clothes', '2026-05-24');

-- --------------------------------------------------------

--
-- Table structure for table `family`
--

CREATE TABLE `family` (
  `family_id` int(11) NOT NULL,
  `head_full_name` varchar(100) NOT NULL,
  `national_id` varchar(30) NOT NULL,
  `phone` varchar(20) NOT NULL,
  `location` varchar(100) NOT NULL,
  `family_size` int(11) NOT NULL,
  `vulnerability_level` varchar(20) NOT NULL,
  `registration_date` date NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `family`
--

INSERT INTO `family` (`family_id`, `head_full_name`, `national_id`, `phone`, `location`, `family_size`, `vulnerability_level`, `registration_date`) VALUES
(1, 'Ahmed Ali', '12345', '056234888', 'Gaza', 6, 'HIGH', '2026-05-14'),
(2, 'Mohammed Salem', '987654321', '', 'Rafah', 4, 'MEDIUM', '2026-05-14'),
(3, 'Sara Khaled', '456789123', '056890', 'Khan Younis', 7, 'LOW', '2026-05-14'),
(4, 'omar al ahmed', '56839', '059879', 'rafah', 8, 'HIGH', '2026-05-24'),
(5, 'khaled ali', '778', '08934', 'gaza', 4, 'HIGH', '2026-05-24'),
(6, 'reem ayman', '9897', '07898', 'gaza', 2, 'MEDIUM', '2026-05-24');

-- --------------------------------------------------------

--
-- Table structure for table `organization`
--

CREATE TABLE `organization` (
  `org_id` int(11) NOT NULL,
  `name` varchar(100) NOT NULL,
  `type` varchar(100) NOT NULL,
  `contact_info` varchar(150) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `organization`
--

INSERT INTO `organization` (`org_id`, `name`, `type`, `contact_info`) VALUES
(1, 'UNRWA', 'Humanitarian', '0599999999'),
(3, 'Red Cross', 'International NGO', '0588888888');

-- --------------------------------------------------------

--
-- Table structure for table `users`
--

CREATE TABLE `users` (
  `user_id` int(11) NOT NULL,
  `full_name` varchar(100) NOT NULL,
  `username` varchar(50) NOT NULL,
  `password` varchar(100) NOT NULL,
  `email` varchar(100) NOT NULL,
  `role` varchar(20) NOT NULL,
  `photo` varchar(255) DEFAULT NULL,
  `org_id` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `users`
--

INSERT INTO `users` (`user_id`, `full_name`, `username`, `password`, `email`, `role`, `photo`, `org_id`) VALUES
(1, 'Syste mAdmin', 'admin', 'admin12345', 'admin@ghads.com', 'ADMIN', '', 1),
(2, 'Coordinator One', 'coord1', 'coord1234', 'coord1@gmail.com', 'COORDINATOR', 'C:\\Users\\asm\\Pictures\\images (2).png', 1),
(3, 'coord2', 'coord2', 'coord12345', 'coord2@gmail.com', 'COORDINATOR', '', 3);

--
-- Indexes for dumped tables
--

--
-- Indexes for table `aid_distribution`
--
ALTER TABLE `aid_distribution`
  ADD PRIMARY KEY (`distribution_id`),
  ADD KEY `family_id` (`family_id`),
  ADD KEY `user_id` (`user_id`),
  ADD KEY `org_id` (`org_id`);

--
-- Indexes for table `family`
--
ALTER TABLE `family`
  ADD PRIMARY KEY (`family_id`),
  ADD UNIQUE KEY `national_id` (`national_id`);

--
-- Indexes for table `organization`
--
ALTER TABLE `organization`
  ADD PRIMARY KEY (`org_id`);

--
-- Indexes for table `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`user_id`),
  ADD UNIQUE KEY `username` (`username`),
  ADD UNIQUE KEY `email` (`email`),
  ADD KEY `org_id` (`org_id`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `aid_distribution`
--
ALTER TABLE `aid_distribution`
  MODIFY `distribution_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=18;

--
-- AUTO_INCREMENT for table `family`
--
ALTER TABLE `family`
  MODIFY `family_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;

--
-- AUTO_INCREMENT for table `organization`
--
ALTER TABLE `organization`
  MODIFY `org_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT for table `users`
--
ALTER TABLE `users`
  MODIFY `user_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `aid_distribution`
--
ALTER TABLE `aid_distribution`
  ADD CONSTRAINT `aid_distribution_ibfk_1` FOREIGN KEY (`family_id`) REFERENCES `family` (`family_id`) ON DELETE CASCADE,
  ADD CONSTRAINT `aid_distribution_ibfk_2` FOREIGN KEY (`user_id`) REFERENCES `users` (`user_id`) ON DELETE CASCADE,
  ADD CONSTRAINT `aid_distribution_ibfk_3` FOREIGN KEY (`org_id`) REFERENCES `organization` (`org_id`) ON DELETE CASCADE;

--
-- Constraints for table `users`
--
ALTER TABLE `users`
  ADD CONSTRAINT `users_ibfk_1` FOREIGN KEY (`org_id`) REFERENCES `organization` (`org_id`) ON DELETE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
