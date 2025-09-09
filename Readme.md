# 자기소개 웹 애플리케이션
## 프로젝트 개요
이 프로젝트는 Spring Boot와 Thymeleaf를 사용하여 간단한 자기소개 웹 애플리케이션입니다.    
사용자가 웹 폼을 통해 개인 정보를 입력하면, 서버가 이를 처리하여 결과 페이지에 보기 좋게 출력하는 기능을 목표로 합니다.

## 학습 목표 
- **HTML 폼과 Thymeleaf 통합:** th:field 문법을 활용하여 HTML <form> 태그를 스프링 모델 객체와 바인딩하는 방법을 익힙니다.
- **서버-클라이언트 데이터 통신:** HTTP POST 요청을 통해 클라이언트에서 서버로 데이터를 전송하는 과정을 이해합니다.
- **Thymeleaf 출력:** Thymeleaf 표현식을 사용하여 서버로부터 전달받은 데이터를 HTML 페이지에 동적으로 렌더링하는 기술을 습득합니다.

## 개발 환경 
- Java 
- Spring Boot 
- Thymeleaf 
- IntelliJ

## 주요 기능
- 자기소개 입력 폼
  - 사용자의 정보를 입력받는 HTML 폼을 제공합니다.
  - 이 폼은 Thymeleaf를 이용해 개발되어, 자바 객체와 유기적으로 연결됩니다.
- 데이터 처리 및 결과 출력
  - 폼이 제출되면 서버는 입력된 데이터를 하나의 자바 객체로 받아 결과 페이지로 전달합니다.
  - 결과 페이지에서는 "안녕하세요, 000입니다~..."와 같은 텍스트 형식으로 자기소개를 출력합니다.

## 폴더 구조 
```
📁 practical2_starter
└── 📁 src
   └── 📁 main
       ├── 📁 java
       │   └── 📁 com
       │       └── 📁 practical2_starter
       │           ├── 📄 Practical2StarterApplication.java
       │           ├── 📄 Person.java 👈 (폼 데이터 모델)
       │           └── 📄 IntroController.java 👈 (새로 추가할 컨트롤러)
       └── 📁 resources
           └── 📁 templates
               ├── 📄 form.html 👈 (입력 폼 페이지)
               └── 📄 result.html 👈 (결과 출력 페이지)
```
## 실행 방법 
- IDE에서 `SpringBootApplication` 클래스를 실행합니다.
- 실행 후 브라우저를 열고 다음 주소로 접속합니다.   
  http://localhost:8080/form
  
## 실행 화면
<img width="1462" height="538" alt="image" src="https://github.com/user-attachments/assets/f0c08bf7-610b-4e36-94bb-11b6d460cbfc" />

## 트러블 슈팅 
**Spring Boot에서 HTML 페이지 띄우기**    
스프링 부트에서 HTML 페이지를 브라우저에 띄우려고 했지만, `http://localhost:8080` 접속 시 페이지가 표시되지 않아 문제를 겪었습니다.     
원인은 스프링 부트가 기본적으로 루트 경로(`/`)에서 `index.html`만 찾고 `@GetMapping("/")`이 설정되지 않았기 때문입니다.    
해결을 위해 원하는 HTML 파일을 작성하고 해당 경로에 대한 `@GetMapping` 메서드를 추가하여 브라우저에서 정상적으로 페이지를 확인할 수 있게 했습니다.   
