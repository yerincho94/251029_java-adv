# Java 고급 과정 학습 내용 요약

## 1. 예외 처리 (Exception Handling)

### `Ex01_Exception.java`
- **체크 예외(Checked Exception)**와 **언체크 예외(Unchecked Exception)**의 차이점을 학습합니다.
- `try-catch` 블록을 사용하여 예외를 처리하는 기본적인 방법을 다룹니다.

### `Ex02_tryCatchFinally.java`
- `try-catch-finally` 구문을 통해 예외 발생 여부와 관계없이 항상 실행되는 코드 블록(`finally`)의 사용법을 학습합니다.
- **EAFP**(Easier to Ask Forgiveness than Permission)와 **LBUL**(Look Before You Leap) 코딩 스타일에 대해 알아봅니다.

### `Ex03_throw_multiCatch.java`
- `throw` 키워드를 사용해 인위적으로 예외를 발생시키는 방법과 `throws` 키워드를 사용해 메서드 호출부로 예외 처리를 위임하는 방법을 학습합니다.
- 하나의 `catch` 블록에서 여러 종류의 예외를 처리하는 멀티 캐치(multi-catch) 기능을 다룹니다.
- `Exception` 또는 `RuntimeException`을 상속하여 사용자 정의 예외 클래스를 만드는 방법을 알아봅니다.

## 2. 파일 입출력 (File I/O)

### `Ex04_file.java` & `Ex05_HandleFile.java`
- `File`, `FileWriter`, `BufferedReader` 클래스를 이용한 파일 생성, 쓰기, 읽기 방법을 학습합니다.
- `try-with-resources` 구문을 사용하여 파일 리소스를 안전하고 간편하게 해제하는 방법을 다룹니다.
- `LocalDateTime`을 활용하여 동적인 파일 이름을 생성하고, 파일을 삭제하는 방법을 알아봅니다.

### `Ex06_FileDownload.java`
- `HttpClient`를 사용하여 웹 상의 텍스트 파일이나 이미지 파일을 다운로드하는 방법을 학습합니다.

## 3. Java 17 새로운 기능

### `Ex07_java17_Record.java`
- Java 17부터 도입된 `record` 클래스를 학습합니다.
- `record`를 사용하여 불변(immutable) 데이터 객체를 간결하게 생성하는 방법을 기존 클래스 방식과 비교하며 알아봅니다.
