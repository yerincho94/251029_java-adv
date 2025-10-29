// try-catch-finally
public class Ex02_tryCatchFinally {
    public static void main(String[] args) {
        // 허락보다 용서가 쉽다.
        // EAFP (It's Easier to Ask Forgiveness than Permission)
        // 오류를 사용해서 catch를 해가지고 로직을 구현하는 것.
        // 즉, throw될 수 있는 상황을 catch를 해서 예외처리하는 것.
        // <-> LBUL (Look Before You Leap)
        // 가능한 if문을 사용해서 에러가 날 수 있는 부분을 분기처리하는 것.

        // 흐름제어, return 처리를 할 때 -> 특정한 예외상황에 대해서 if문 처리를 하게 되면,
        // 메서드/함수 단위에서 할 수 있는게 많이 좁아진다. (throws)

        // 1 방법 : try-catch
        String s = ""; // 초기화
        try {
            int v = 0;
            System.out.println(1 / 0);
            s += "111"; // 중간에 에러가 나면 도달할 수 없다.
            System.out.println(1 / 0);
        } catch (Exception e) {
            // 로그를 남긴다. (print)
        } finally { // 문법적 의미가 강하다?
            // 무조건 실행
            // 여기서 실행하나
        }
        // 여기서 실행하나..?
        System.out.println(s);
        // v <- scope. try-catch문 내에서 쓴 경우에는 변수가 블록내부의 '지역변수' <- 바깥에서 쓸수 없음.
        System.out.println(run());
    }

    static int run() {
        // try-catch, try-finally, try-catch-finally
        try {
            return 1;
        } finally {
            System.out.println("리턴이 나오더라도 finally 구문은 무조건 실행된다.");
            return 2; // 리턴이 덮어씌워짐
        }
    }
}
