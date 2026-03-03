CREATE SCHEMA `cucumber_tutorial` DEFAULT CHARACTER SET utf8 ;

CREATE TABLE `cucumber_tutorial`.`person` (
          `id` INT NOT NULL AUTO_INCREMENT,
          `name` VARCHAR(100) NULL,
          `address` VARCHAR(100) NULL,
          PRIMARY KEY (`id`));


