package operators;

public class Bitwise_Operators {
	public static void main(String[] argrs) {
		int manager=4; //100
		int staff=2; //010
		// AND(&) Operator
		System.out.println("AND(&):"+(manager&staff));
		// OR(|) Operator
		System.out.println("OR(|):"+(manager|staff));
		// XOR(^) Operator
		System.out.println("XOR(^):"+(manager^staff));
		// NOT(~) Operator
		System.out.println("NOT(~):"+(~manager));
	}

}
