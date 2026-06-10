import java.util.LinkedList;
import java.util.Queue;

public class QueueMethodsPart2 {

	public static String generateBinary(int n) {
		if (n <= 0) {
			return "";
		}

		Queue<String> q = new LinkedList<String>();
		q.add("1");

		String res = "";
		for (int i = 0; i < n; i++) {
			String front = q.poll();
			if (i > 0) {
				res += " ";
			}
			res += front;

			q.offer(front + "0");
			q.offer(front + "1");
		}
		return res;
	}

	public static int getTapPosition(int count) {


		Queue<Integer> players = new LinkedList<Integer>();
		for (int i = 1; i <= count; i++) {
			players.add(i);
		}

		while (players.size() > 1) {
			for (int i = 0; i < 3; i++) {
				players.add(players.remove());
			}
			players.poll();
		}

		return players.peek();
	}

	public static void main(String[] args) {
		System.out.println("generateBinary(1):  " + generateBinary(1));
		System.out.println("generateBinary(8):  " + generateBinary(8));
		System.out.println("generateBinary(16): " + generateBinary(16));
		System.out.println();

		for (int n = 1; n <= 12; n++) {
			System.out.println("getTapPosition(" + n + ") = " + getTapPosition(n));
		}
	}
}
