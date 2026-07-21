package overriding;
//child class

public class AxisBank extends Bank {
	
		@Override
		public String getName() {
			return "AxisBank";
		}
		
		public double InterestRate() {
			return 11.69;
		}
	}

