package opps;

import java.util.Scanner;

public class Smallproject {

	static char gradeFunction(double avg) {
		if(avg>=90) return 'A';
		else if(avg >=80) return 'B';
		else if(avg >=70) return 'c';

		else if(avg >=50) return 'D';

		
		return 'f';
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		
		System.out.println("how many grades 1 to 5");
		int count=sc.nextInt();
//		if(count<1 || count>5) {
//			sc.close();
//			return;
//		}
//		
		double sum = 0.0;
		for(int i=1;i<=count;i++) {
			double grade=sc.nextDouble();
			sum+=grade;
		}
		double avg = sum / count;
		System.out.println("Average: " + avg);
		System.out.println("letter grade: "+gradeFunction(avg));
		sc.close();

	}

}
