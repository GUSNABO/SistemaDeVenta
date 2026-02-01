-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1
-- Tiempo de generación: 28-05-2025 a las 19:22:51
-- Versión del servidor: 10.4.32-MariaDB
-- Versión de PHP: 8.0.30

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `sistemaventa`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `boleta`
--

CREATE TABLE `boleta` (
  `ID_Boleta` int(11) NOT NULL,
  `RUC` int(11) NOT NULL,
  `RepresentanteLegal` varchar(100) NOT NULL,
  `ID_Cliente` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `boleta`
--

INSERT INTO `boleta` (`ID_Boleta`, `RUC`, `RepresentanteLegal`, `ID_Cliente`) VALUES
(1, 2147483647, 'Representante 1', 3);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `cliente`
--

CREATE TABLE `cliente` (
  `idCliente` int(11) NOT NULL,
  `dni` varchar(15) NOT NULL,
  `nombre` varchar(150) NOT NULL,
  `telefono` int(15) NOT NULL,
  `direccion` varchar(200) NOT NULL,
  `razon` varchar(200) NOT NULL,
  `fecha` datetime NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `cliente`
--

INSERT INTO `cliente` (`idCliente`, `dni`, `nombre`, `telefono`, `direccion`, `razon`, `fecha`) VALUES
(1, '73939178', 'Juan', 952073647, 'Chiclayo', '', '2023-10-05 14:22:32'),
(2, '452123502', 'Ana ', 904354567, 'Lima', '', '2023-12-06 18:01:49'),
(3, '452123158', 'Pedro', 965462454, 'Chiclayo', '', '2023-10-05 14:26:19'),
(5, '75066767', 'Jorge', 940900905, 'Chiclayo', '', '2023-10-20 16:44:27'),
(6, '452158001', 'Flores', 943894679, 'Trujillo', '', '2023-12-06 18:01:49'),
(7, '75235745', 'Rosa Margarita', 985123456, 'Trujillo', '', '2025-04-30 12:24:39'),
(9, '75066878', 'Gustavos', 987789965, 'Chiclayo', '', '2025-05-28 02:17:53');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `config`
--

CREATE TABLE `config` (
  `idConfig` int(11) NOT NULL,
  `nombre` varchar(200) NOT NULL,
  `ruc` int(20) NOT NULL,
  `telefono` int(15) NOT NULL,
  `direccion` varchar(200) NOT NULL,
  `razon` varchar(200) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `config`
--

INSERT INTO `config` (`idConfig`, `nombre`, `ruc`, `telefono`, `direccion`, `razon`) VALUES
(1, 'INFOSYSTEM GAMER', 2147483647, 922924830, 'CALL. JUAN CUGLIEVAN NRO. 859', 'INFOSYSTEM S.A.C');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `detalleventa`
--

CREATE TABLE `detalleventa` (
  `idDetalleVenta` int(11) NOT NULL,
  `codProducto` int(11) NOT NULL,
  `cantidad` int(11) NOT NULL,
  `precio` decimal(10,2) NOT NULL,
  `id_venta` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `detalleventa`
--

INSERT INTO `detalleventa` (`idDetalleVenta`, `codProducto`, `cantidad`, `precio`, `id_venta`) VALUES
(5, 2540, 5, 1000.00, 4),
(6, 2530, 2, 1500.00, 4),
(7, 2610, 3, 1500.00, 5),
(8, 2560, 5, 1800.00, 5),
(9, 2540, 6, 1000.00, 6),
(10, 2540, 5, 1000.00, 7),
(11, 2540, 2, 1000.00, 8),
(12, 2560, 1, 1800.00, 9),
(13, 2560, 1, 1800.00, 10),
(14, 2540, 1, 1000.00, 11),
(15, 2540, 1, 1000.00, 12),
(16, 2530, 1, 1500.00, 13),
(17, 2540, 1, 1000.00, 17),
(18, 2540, 1, 1000.00, 18),
(19, 2540, 1, 1000.00, 19),
(20, 2540, 1, 1000.00, 20),
(21, 2540, 1, 1000.00, 21),
(22, 2530, 1, 1500.00, 22),
(23, 2530, 1, 1500.00, 24),
(24, 2530, 1, 1500.00, 25),
(25, 2540, 1, 1000.00, 26),
(26, 2540, 1, 1000.00, 27),
(27, 2540, 1, 1000.00, 28),
(28, 2540, 1, 1000.00, 29),
(29, 2530, 2, 1500.00, 29),
(30, 2540, 1, 1000.00, 30),
(31, 2540, 1, 1000.00, 31),
(32, 2540, 1, 1000.00, 32),
(33, 2540, 1, 1000.00, 33),
(34, 2540, 1, 1000.00, 34),
(35, 2540, 1, 1000.00, 35),
(36, 2540, 1, 1000.00, 36),
(37, 2540, 1, 1000.00, 38),
(38, 2540, 1, 1000.00, 39),
(39, 2540, 1, 1000.00, 40),
(40, 2540, 1, 1000.00, 41),
(41, 2540, 1, 1000.00, 42),
(42, 2540, 1, 1000.00, 43),
(43, 2540, 1, 1000.00, 44),
(44, 2540, 1, 1000.00, 45),
(45, 2540, 1, 1000.00, 46),
(46, 2530, 1, 1500.00, 47),
(47, 2530, 1, 1500.00, 48),
(48, 2530, 1, 1500.00, 49),
(49, 2530, 1, 1500.00, 50),
(50, 2530, 1, 1500.00, 51),
(51, 2530, 1, 1500.00, 52),
(52, 2540, 1, 1000.00, 53),
(53, 2540, 1, 1000.00, 54),
(54, 2540, 1, 1000.00, 55),
(55, 2540, 1, 1000.00, 56),
(56, 2540, 1, 1000.00, 57),
(57, 2540, 1, 1000.00, 58),
(58, 2540, 1, 1000.00, 86),
(59, 2540, 1, 1000.00, 88),
(60, 2540, 1, 1000.00, 89),
(61, 2540, 1, 1000.00, 90),
(62, 2540, 1, 1000.00, 91),
(63, 2540, 1, 1000.00, 92),
(64, 2540, 1, 1000.00, 93),
(65, 2540, 1, 1000.00, 94),
(66, 2540, 1, 1000.00, 95),
(67, 2540, 1, 1000.00, 96),
(68, 2540, 1, 1000.00, 97),
(69, 2540, 1, 1000.00, 98),
(70, 2540, 2, 1000.00, 99),
(71, 2540, 1, 1000.00, 100),
(72, 2540, 2, 1000.00, 101),
(73, 2540, 1, 1000.00, 102),
(74, 2530, 2, 1500.00, 102),
(75, 2540, 1, 1000.00, 103),
(76, 2540, 1, 1000.00, 104),
(77, 2540, 1, 1000.00, 105),
(78, 2540, 1, 1000.00, 107),
(79, 2510, 2, 1456.00, 107),
(80, 2540, 1, 1000.00, 108);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `producto`
--

CREATE TABLE `producto` (
  `idProducto` int(11) NOT NULL,
  `codigo` varchar(30) NOT NULL,
  `nombre` varchar(255) NOT NULL,
  `proveedor` varchar(100) NOT NULL,
  `cantidad` int(11) NOT NULL,
  `precio` decimal(10,2) NOT NULL,
  `fecha` datetime NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `producto`
--

INSERT INTO `producto` (`idProducto`, `codigo`, `nombre`, `proveedor`, `cantidad`, `precio`, `fecha`) VALUES
(1, '2520', 'Nvidia Geforce RTX', 'Nvidia', 10, 2360.00, '2023-12-06 17:42:35'),
(3, '2530', 'Laptop Lenovo', 'Lenovo', 6, 1500.00, '2023-10-14 23:43:14'),
(4, '2550', 'Laptop Acer', 'Acer', 5, 2000.00, '2023-10-14 23:44:38'),
(5, '2560', 'Laptop Apple', 'Apple', 8, 1800.00, '2023-10-14 23:45:53'),
(6, '2610', 'Tarjeta Grafica RTX 3060', 'IMPORTSCORPORATION', 2, 1500.00, '2023-10-20 16:48:50'),
(7, '2590', 'BOETEC GEFORCE GT610', 'Lenovo', 5, 1380.00, '2023-12-06 17:44:16'),
(8, '2580', 'DVD LG EXTERNO USB', 'LG', 4, 139.00, '2023-12-06 17:49:44'),
(9, '2570', 'LAPTOP ASUS CORE I5-11400H ', 'IMPORTSCORPORATION', 10, 3083.00, '2023-12-06 17:54:30'),
(10, '2560', 'PROCESADOR AMD RYZEN 5 3600', 'IMPORTSCORPORATION', 12, 780.00, '2023-12-06 17:55:20'),
(11, '2620', 'MEMORIA KIGSTON 4GB', 'IMPORTSCORPORATION', 20, 85.00, '2023-12-06 17:56:44'),
(12, '2510', 'Apple Notion', 'Apple', 6, 1456.00, '2025-04-30 12:17:32'),
(13, '2820', 'Apple Notion LG', 'Nvidia', 10, 1456.00, '2025-05-28 11:23:02');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `proveedor`
--

CREATE TABLE `proveedor` (
  `idProveedor` int(11) NOT NULL,
  `ruc` int(20) NOT NULL,
  `nombre` varchar(200) NOT NULL,
  `telefono` int(15) NOT NULL,
  `direccion` varchar(200) NOT NULL,
  `razon` varchar(200) NOT NULL,
  `fecha` datetime NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `proveedor`
--

INSERT INTO `proveedor` (`idProveedor`, `ruc`, `nombre`, `telefono`, `direccion`, `razon`, `fecha`) VALUES
(1, 2060785452, 'IMPORTSCORPORATION', 936533649, 'Lima', 'SAC', '2023-10-20 16:47:02'),
(3, 2050935642, 'SEMAK', 963657845, 'Chiclayo', 'SAC', '2023-12-06 17:36:17'),
(4, 2050935620, 'Lenovo', 906464567, 'Lima', 'SAC', '2023-12-06 17:37:18'),
(5, 2055785642, 'Apple', 974096125, 'Lima', 'SAC', '2023-12-06 17:38:38'),
(6, 2050931202, 'Acer', 963657464, 'Lima', 'SAC', '2023-12-06 17:40:18'),
(7, 2053467642, 'Nvidia', 954989034, 'Lima', 'SAC', '2023-12-06 17:47:41'),
(8, 2055345642, 'LG', 90645345, 'Lima', 'SAC', '2023-12-06 17:50:23'),
(9, 2055785423, 'Sonic', 986562452, 'Lima', 'SAC', '2025-04-30 12:16:35'),
(10, 2060785452, 'IMPORTSCORPORATION', 936533649, 'Lima', 'SAC', '2025-04-30 13:59:50'),
(11, 2065458587, 'Lenovo Mac', 985563598, 'Lima', 'SAC', '2025-04-30 14:00:30');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `reposicion`
--

CREATE TABLE `reposicion` (
  `idReposicion` int(11) NOT NULL,
  `codigo` varchar(20) DEFAULT NULL,
  `descripcion` varchar(100) DEFAULT NULL,
  `stock_anterior` int(11) DEFAULT NULL,
  `cantidad_ingresada` int(11) DEFAULT NULL,
  `stock_actual` int(11) DEFAULT NULL,
  `fecha` datetime DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `usuario`
--

CREATE TABLE `usuario` (
  `idUsuario` int(11) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `correo` varchar(100) NOT NULL,
  `pass` varchar(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `usuario`
--

INSERT INTO `usuario` (`idUsuario`, `nombre`, `correo`, `pass`) VALUES
(1, 'cristian', 'cristian@gmail.com', '123'),
(2, 'Administrador', 'admin@hotmail.com', '123456'),
(3, 'Gustavo', 'gustavo@hotmail.com', '123456'),
(4, 'Vicente', 'vicente@hotmail.com', '123456'),
(5, 'Noe', 'noe@hotmail.com', '123456');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `venta`
--

CREATE TABLE `venta` (
  `idVenta` int(11) NOT NULL,
  `cliente` varchar(100) NOT NULL,
  `vendedor` varchar(100) NOT NULL,
  `total` decimal(10,2) NOT NULL,
  `fecha` datetime NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `venta`
--

INSERT INTO `venta` (`idVenta`, `cliente`, `vendedor`, `total`, `fecha`) VALUES
(4, 'Cristian', 'InfoSystem', 8000.00, '2023-11-02 00:19:07'),
(5, 'Cristian', 'InfoSystem', 13500.00, '2023-11-02 00:28:19'),
(6, 'Cristian', 'InfoSystem', 6000.00, '2023-11-07 23:41:34'),
(47, 'Gustavo', 'InfoSystem', 1500.00, '2023-11-10 11:00:19'),
(48, 'Gustavo', 'InfoSystem', 1500.00, '2023-11-10 11:01:36'),
(49, 'Gustavo', 'InfoSystem', 1500.00, '2023-11-10 11:03:36'),
(67, '', 'InfoSystem', 0.00, '2023-11-17 17:19:58'),
(68, '', 'InfoSystem', 0.00, '2023-11-17 17:19:58'),
(69, '', 'InfoSystem', 0.00, '2023-11-17 17:19:58'),
(70, '', 'InfoSystem', 0.00, '2023-11-17 17:20:46'),
(71, '', 'InfoSystem', 0.00, '2023-11-17 17:28:05'),
(72, '', 'InfoSystem', 0.00, '2023-11-17 17:28:48'),
(73, '', 'InfoSystem', 0.00, '2023-11-17 17:29:39'),
(74, '', 'InfoSystem', 0.00, '2023-11-17 17:34:33'),
(75, '', 'InfoSystem', 0.00, '2023-11-17 17:37:43'),
(76, '', 'InfoSystem', 0.00, '2023-11-17 17:38:58'),
(77, '', 'InfoSystem', 0.00, '2023-11-17 17:40:03'),
(78, '', 'InfoSystem', 0.00, '2023-11-17 17:40:06'),
(79, '', 'InfoSystem', 0.00, '2023-11-17 17:40:54'),
(80, '', 'InfoSystem', 0.00, '2023-11-17 17:43:27'),
(81, '', 'InfoSystem', 0.00, '2023-11-17 17:44:40'),
(82, '', 'InfoSystem', 0.00, '2023-11-17 17:46:13'),
(83, '', 'InfoSystem', 0.00, '2023-11-17 17:47:04'),
(84, '', 'InfoSystem', 0.00, '2023-11-17 17:48:02'),
(85, '', 'InfoSystem', 0.00, '2023-11-17 17:52:09'),
(86, 'Gustavo', 'InfoSystem', 1000.00, '2023-11-17 17:55:34'),
(87, '', 'InfoSystem', 0.00, '2023-11-17 18:06:01'),
(88, 'Gustavo', 'InfoSystem', 1000.00, '2023-11-17 18:06:22'),
(89, 'Gustavo', 'InfoSystem', 1000.00, '2023-11-17 18:11:11'),
(90, 'Gustavo', 'InfoSystem', 1000.00, '2023-11-17 18:11:15'),
(91, 'Gustavo', 'InfoSystem', 1000.00, '2023-11-17 18:11:15'),
(92, 'Gustavo', 'InfoSystem', 1000.00, '2023-11-17 20:16:55'),
(93, 'Gustavo', 'InfoSystem', 1000.00, '2023-11-17 20:19:19'),
(94, 'Gustavo', 'InfoSystem', 1000.00, '2023-11-17 20:21:06'),
(95, 'Gustavo', 'InfoSystem', 1000.00, '2023-11-17 20:24:16'),
(96, 'Gustavo', 'InfoSystem', 1000.00, '2023-12-01 15:26:08'),
(97, 'Gustavo', 'InfoSystem', 1000.00, '2023-12-01 15:30:58'),
(98, 'Gustavo', 'InfoSystem', 1000.00, '2023-12-01 15:33:40'),
(99, 'Gustavo', 'InfoSystem', 2000.00, '2023-12-01 15:35:44'),
(100, 'Gustavo', 'InfoSystem', 1000.00, '2023-12-01 15:36:55'),
(101, 'Gustavo', 'InfoSystem', 2000.00, '2023-12-06 17:15:49'),
(102, 'Gustavo', 'InfoSystem', 4000.00, '2023-12-06 17:17:31'),
(103, 'Jorge', 'InfoSystem', 1000.00, '2025-04-30 12:15:18'),
(104, 'Jorge', 'InfoSystem', 1000.00, '2025-04-30 12:15:30'),
(105, 'Jorge', 'InfoSystem', 1000.00, '2025-04-30 13:58:33'),
(106, '', 'InfoSystem', 1000.00, '2025-04-30 13:58:43'),
(107, '', 'InfoSystem', 3912.00, '2025-04-30 13:58:58'),
(108, 'Jorge', 'InfoSystem', 1000.00, '2025-05-28 01:17:19'),
(109, 'Jorge', 'InfoSystem', 1000.00, '2025-05-28 01:17:39');

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `boleta`
--
ALTER TABLE `boleta`
  ADD PRIMARY KEY (`ID_Boleta`);

--
-- Indices de la tabla `cliente`
--
ALTER TABLE `cliente`
  ADD PRIMARY KEY (`idCliente`);

--
-- Indices de la tabla `config`
--
ALTER TABLE `config`
  ADD PRIMARY KEY (`idConfig`);

--
-- Indices de la tabla `detalleventa`
--
ALTER TABLE `detalleventa`
  ADD PRIMARY KEY (`idDetalleVenta`);

--
-- Indices de la tabla `producto`
--
ALTER TABLE `producto`
  ADD PRIMARY KEY (`idProducto`);

--
-- Indices de la tabla `proveedor`
--
ALTER TABLE `proveedor`
  ADD PRIMARY KEY (`idProveedor`);

--
-- Indices de la tabla `reposicion`
--
ALTER TABLE `reposicion`
  ADD PRIMARY KEY (`idReposicion`);

--
-- Indices de la tabla `usuario`
--
ALTER TABLE `usuario`
  ADD PRIMARY KEY (`idUsuario`);

--
-- Indices de la tabla `venta`
--
ALTER TABLE `venta`
  ADD PRIMARY KEY (`idVenta`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

--
-- AUTO_INCREMENT de la tabla `cliente`
--
ALTER TABLE `cliente`
  MODIFY `idCliente` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=13;

--
-- AUTO_INCREMENT de la tabla `config`
--
ALTER TABLE `config`
  MODIFY `idConfig` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT de la tabla `detalleventa`
--
ALTER TABLE `detalleventa`
  MODIFY `idDetalleVenta` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=81;

--
-- AUTO_INCREMENT de la tabla `producto`
--
ALTER TABLE `producto`
  MODIFY `idProducto` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=14;

--
-- AUTO_INCREMENT de la tabla `proveedor`
--
ALTER TABLE `proveedor`
  MODIFY `idProveedor` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=18;

--
-- AUTO_INCREMENT de la tabla `reposicion`
--
ALTER TABLE `reposicion`
  MODIFY `idReposicion` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT de la tabla `usuario`
--
ALTER TABLE `usuario`
  MODIFY `idUsuario` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT de la tabla `venta`
--
ALTER TABLE `venta`
  MODIFY `idVenta` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=110;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
