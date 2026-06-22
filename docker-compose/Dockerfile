# 1단계: 도커 내부 가상 공간에서 스프링부트 빌드하기
FROM gradle:8.5-jdk17 AS build
WORKDIR /app

# 빌드 설정 파일들을 먼저 복사 (캐시 활용)
COPY build.gradle.kts settings.gradle gradlew ./
COPY gradle ./gradle
RUN chmod +x gradlew

# 소스코드 전체 복사 후 빌드 진행 (.jar 파일 생성)
COPY src ./src
RUN ./gradlew bootJar --no-daemon -x test

# 2단계: 경량화된 실행 환경 만들기
FROM eclipse-temurin:17-jre
WORKDIR /app
# 1단계 빌드 공장에서 구워진 jar 파일만 쏙 빼서 복사
COPY --from=build /app/build/libs/*.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]