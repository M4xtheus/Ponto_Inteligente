-- phpMyAdmin SQL Dump
-- version 5.2.3
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Tempo de geração: 27/11/2026 às 05:02
-- Versão do servidor: 10.11.16-MariaDB
-- Versão do PHP: 8.5.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Banco de dados: `ponto_inteligente`
--

-- --------------------------------------------------------

--
-- Estrutura para tabela `boarding_calls`
--

CREATE TABLE `boarding_calls` (
  `id` int(11) NOT NULL,
  `ponto_id` int(11) DEFAULT NULL,
  `placa` varchar(20) NOT NULL,
  `nome` varchar(100) NOT NULL,
  `tipo_veiculo` varchar(20) NOT NULL DEFAULT 'CARRO',
  `status` varchar(20) NOT NULL DEFAULT 'AGUARDANDO',
  `data_chamada` timestamp NOT NULL DEFAULT current_timestamp(),
  `data_liberacao` timestamp NULL DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estrutura para tabela `pontos`
--

CREATE TABLE `pontos` (
  `id` int(11) NOT NULL,
  `nome` varchar(100) NOT NULL,
  `descricao` text DEFAULT NULL,
  `endereco` varchar(255) NOT NULL,
  `criado_por` int(11) DEFAULT NULL,
  `data_cadastro` timestamp NOT NULL DEFAULT current_timestamp(),
  `status` varchar(20) NOT NULL DEFAULT 'LIVRE'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Despejando dados para a tabela `pontos`
--

INSERT INTO `pontos` (`id`, `nome`, `descricao`, `endereco`, `criado_por`, `data_cadastro`, `status`) VALUES
(1, 'Ponto Principal', 'Embarque próximo à entrada principal, com fácil acesso ao Senac.', 'Av. Eng. Eusébio Stevaux, 823 - Campo Grande', 1, '2026-10-08 20:55:57', 'LIVRE'),
(2, 'Ponto Secundario', 'Área segura para embarque próximo ao estacionamento atrás do Senac.', 'Rua Professor Campos de Oliveira, 631-613 - Jardim Anhanguera', 2, '2026-10-08 20:55:57', 'LIVRE');

-- --------------------------------------------------------

--
-- Estrutura para tabela `usuarios`
--

CREATE TABLE `usuarios` (
  `id` int(11) NOT NULL,
  `nome` varchar(100) NOT NULL,
  `email` varchar(150) NOT NULL,
  `senha` varchar(255) NOT NULL,
  `data_cadastro` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Despejando dados para a tabela `usuarios`
--

INSERT INTO `usuarios` (`id`, `nome`, `email`, `senha`, `data_cadastro`) VALUES
(1, 'Isaac Marinho', 'isaac@email.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', '2026-10-08 20:55:57'),
(2, 'Joao Silva', 'joao@email.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', '2026-10-08 20:55:57'),
(3, 'Maria Souza', 'maria@email.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', '2026-10-08 20:55:57'),
(5, 'Aaron', 'aarondaikondo@gmail.com', '$2a$10$psMeE05czI6nkJCwlDdZru17O9IF.Vpv1tIyvtDsb5wwOmSfp7y5y', '2026-11-23 23:40:54'),
(6, 'Teste', 'teste@gmail.com', '$2a$10$Vjf4vjNQ4tt2SMm2d21dPOgJ7f.980xsI2K383zOxRojnUp64qcwK', '2026-11-27 03:54:34');

--
-- Índices para tabelas despejadas
--

--
-- Índices de tabela `boarding_calls`
--
ALTER TABLE `boarding_calls`
  ADD PRIMARY KEY (`id`),
  ADD KEY `fk_boarding_calls_ponto` (`ponto_id`);

--
-- Índices de tabela `pontos`
--
ALTER TABLE `pontos`
  ADD PRIMARY KEY (`id`),
  ADD KEY `criado_por` (`criado_por`);

--
-- Índices de tabela `usuarios`
--
ALTER TABLE `usuarios`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `email` (`email`);

--
-- AUTO_INCREMENT para tabelas despejadas
--

--
-- AUTO_INCREMENT de tabela `boarding_calls`
--
ALTER TABLE `boarding_calls`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT de tabela `pontos`
--
ALTER TABLE `pontos`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT de tabela `usuarios`
--
ALTER TABLE `usuarios`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;

--
-- Restrições para tabelas despejadas
--

--
-- Restrições para tabelas `boarding_calls`
--
ALTER TABLE `boarding_calls`
  ADD CONSTRAINT `fk_boarding_calls_ponto` FOREIGN KEY (`ponto_id`) REFERENCES `pontos` (`id`) ON DELETE SET NULL ON UPDATE CASCADE;

--
-- Restrições para tabelas `pontos`
--
ALTER TABLE `pontos`
  ADD CONSTRAINT `pontos_ibfk_1` FOREIGN KEY (`criado_por`) REFERENCES `usuarios` (`id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
