function maxProfi(prices:number[]):number{
    let maxProfit:number=0;
    let minPrice:number=prices[0];

    for(let i = 1; i < prices.length; i++){
        let currentPrice = prices[i];
        maxProfit = Math.max(maxProfit, currentPrice - minPrice);
        minPrice = Math.min(minPrice, currentPrice);
        }

    return maxProfit;
}