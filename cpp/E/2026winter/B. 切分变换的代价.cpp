#include<bits/stdc++.h>
using namespace std;


int main() {
	ios_base::sync_with_stdio(false);
	cin.tie(NULL);
	
	int n;
	cin >> n;
	vector<int> a(n+1);
	int total_ones = 0;
	for(int i=1;i<=n;i++){
		cin >> a[i];
		if(a[i] == 1){
			total_ones++;
		}
	}
	vector<int> dp(n+2,0);//表示以i为分割点的最小操作数
	
	dp[1]=total_ones;//初态：分割点在1，全为0，所以要将所有1变0
	int min_ops = dp[1];
	for(int i=2;i<=n+1;i++){
		//状态转移
		if(a[i-1]==1){
			dp[i]=dp[i-1]-1;
		}else{
			dp[i]=dp[i-1]+1;
		}
		min_ops = min(min_ops,dp[i]);
	}
	cout << min_ops;
	return 0;
}
