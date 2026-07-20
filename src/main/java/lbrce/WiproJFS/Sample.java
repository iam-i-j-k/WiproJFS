package lbrce.WiproJFS;

import java.sql.SQLException;

public class Sample {

	public static void main(String[] args) throws SQLException {
		int[] arr = {-1,-2,-3,-4,-5,-6};
		System.out.println(findMax(arr));
	}
	static int findMax(int[] arr) {
		int max = arr[0];
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>max) max = arr[i];
		}
		return max;
	}
}
