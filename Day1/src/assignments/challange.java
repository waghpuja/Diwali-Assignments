//Coding Challenges 
//1. You are given an array of strings. Your task is to determine the length of the 
//longest string in the array. 

package assignments;

public class challange {

	public static void main(String[] args) {
		String[] fruits = {"Apple", "banana", "Strawberry", "Orange", "ghdgjskajkjashdja", "greps" };
		int maxLength=0;
		for (int i=0; i<fruits.length; i++) {
			if(fruits[i].length()> maxLength) {
				maxLength= fruits[i].length();
			}
		}
		System.out.println("Maximum length is "+maxLength);
	}

}
