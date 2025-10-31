# petstore-api-tests

Автотесты для REST API сервиса PetStore (https://petstore.swagger.io/)

## О проекте

Проект содержит автотесты для проверки работы REST API сервиса PetStore. Реализованы тесты для всех основных HTTP методов: GET, POST, PUT, DELETE с разнообразными параметрами.

## Технологии

- **Java 11**
- **JUnit 5** - фреймворк для тестирования
- **RestAssured** - библиотека для REST API тестирования
- **Maven** - система сборки
- **Maven Wrapper** - для гарантии одинаковой версии Maven
- **Lombok** - для сокращения boilerplate кода
- 
## Быстрый запуск

```bash
# Клонируйте репозиторий
git clone https://github.com/your-username/petstore-api-tests.git
cd petstore-api-tests

# Запустите тесты
.\mvnw test