# spring-advanced-2

`spring-resttemplate-client`와 `spring-resttemplate-server`를 함께 관리하는 모노레포입니다.

## 구조

- `spring-resttemplate-client`: RestTemplate 클라이언트
- `spring-resttemplate-server`: API 서버

## 실행

기본 설정에서는 두 모듈 모두 8080 포트를 사용하므로 동시에 실행할 때 포트를 분리해야 합니다.

```bash
# 터미널 1: server 실행(8081)
cd spring-resttemplate-server
./gradlew bootRun --args='--server.port=8081'
```

```bash
# 터미널 2: client 실행(8080)
cd spring-resttemplate-client
./gradlew bootRun
```

## 테스트

```bash
cd spring-resttemplate-client
./gradlew test
```

```bash
cd spring-resttemplate-server
./gradlew test
```

## 참고

- `spring-resttemplate-client/HELP.md`
- `spring-resttemplate-server/HELP.md`

