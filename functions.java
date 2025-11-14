import java.util.*;
public class functions {
	static void pattern(int n){
		for(int i = 1; i<=n;i++){
			for(int j = 1; j<=i;j++){
			System.out.print("*");
		}
		System.out.print("\n");
	}
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a value");
		int a = sc.nextInt();
		pattern(a);
	}
}
// #include <iostream>
// using namespace std;
// void printPattern(void)
// {
// 	for (int i = 1; i <= 5; i++)
// 	{

// 		for (int j = 1; j <= i; j++)
// 		{
// 			cout << i <<" ";
// 		}
// 		cout << endl;
// 	}
// }
// int main()
// {
// 	cout << "the pattern is :" << endl;
// 	printPattern();
// 	return 0;
//}