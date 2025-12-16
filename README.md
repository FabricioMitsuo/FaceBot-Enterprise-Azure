# FaceBot – Reconhecimento Facial com IA (Enterprise)

Projeto profissional em **Java + Spring Boot**, utilizando **Arquitetura Hexagonal** e **Inteligência Artificial para Reconhecimento Facial**, sem frameworks problemáticos de teste.

## 🚀 Tecnologias
- Java 17
- Spring Boot
- Azure Face API (IA)
- Azure Blob Storage
- Arquitetura Hexagonal (Ports & Adapters)

## 🧱 Arquitetura
- **Domain**: regras e portas
- **Application**: casos de uso
- **Infrastructure**: IA e nuvem
- **API**: REST Controllers

## ⚙️ Variáveis de Ambiente
```
AZURE_FACE_ENDPOINT=
AZURE_FACE_KEY=
AZURE_STORAGE_CONNECTION_STRING=
```

## ▶️ Executar
```
mvn spring-boot:run
```

## 📡 Endpoint
POST /face/detect (multipart/form-data)
