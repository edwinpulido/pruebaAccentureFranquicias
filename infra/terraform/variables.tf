variable "aws_region" {
  type        = string
  default     = "us-east-1"
  description = "Región AWS para el aprovisionamiento"
}

variable "project_name" {
  type        = string
  default     = "franquicisas"
  description = "Prefijo de recursos"
}

variable "db_name" {
  type        = string
  default     = "franchises_db"
}

variable "db_username" {
  type        = string
  default     = "postgres"
}

variable "db_password" {
  type        = string
  sensitive   = true
  description = "Inyectar mediante TF_VAR_db_password"
}