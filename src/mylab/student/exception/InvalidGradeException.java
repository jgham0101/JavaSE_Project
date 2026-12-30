package mylab.student.exception;

// 잘못된 학년 입력 시 발생하는 사용자 정의 예외 클래스
public class InvalidGradeException extends Exception {

    public InvalidGradeException(String errorMessage) {
        // 부모 클래스의 생성자 호출
        super(errorMessage);
    }
}