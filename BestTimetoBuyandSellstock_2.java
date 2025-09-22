package youtube.practice.questions;

//In this question we have given an array and each index of an array denotes a stock of each day and we have to find the day in which 
//the person can earn maximum total overall profit and person can buy and then sell the stock at any day but only one share at a day 
public class BestTimetoBuyandSellstock_2 {

	public static void main(String[] args) {

		int stocks[] = { 10, 15, 5, 6, 3, 6, 4 };

		int maxprofit = MaximumProfit(stocks);
		System.out.println(maxprofit);

	}

	private static int MaximumProfit(int[] stocks) {

		int maximum_profit = 0;

		for (int i = 0; i < stocks.length - 1; i++) {

			if (stocks[i + 1] > stocks[i]) {

				maximum_profit += stocks[i + 1] - stocks[i];
			}

		}
		return maximum_profit;

	}
}