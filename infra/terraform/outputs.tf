output "db_host" {
  value       = aws_db_instance.postgres.address
  description = "Valor para DB_HOST en Spring Boot R2DBC"
}

output "db_port" {
  value       = aws_db_instance.postgres.port
  description = "Valor para DB_PORT en Spring Boot R2DBC"
}

output "db_name" {
  value       = aws_db_instance.postgres.db_name
  description = "Valor para DB_NAME en Spring Boot R2DBC"
}