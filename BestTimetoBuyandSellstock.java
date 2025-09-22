package youtube.practice.questions;

//In this question we have given an array and each index of an array denotes a stock of each day and we have to find the day in which 
//the person can earn maximum profit and person can buy and then sell the stock at any day but only one share at a day 
public class BestTimetoBuyandSellstock {

	public static void main(String[] args) {

		int stocks[] = { 7, 1, 5, 3, 3, 6,4 };

		int maxprofit = MaximumProfit(stocks);
		System.out.println(maxprofit);

	}

	private static int MaximumProfit(int[] stocks) {

		int Buy_price = stocks[0];// 23

		int maximum_profit = 0;

		for (int i = 1; i < stocks.length; i++) {

			int current_purchase = stocks[i] - Buy_price;// -33

			if (Buy_price > stocks[i]) {
				Buy_price = stocks[i];
			}

			if (maximum_profit < current_purchase) {
				maximum_profit = current_purchase;
			}

		}

		return maximum_profit;

	}

}
