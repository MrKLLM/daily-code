#include<bits/stdc++.h>
using namespace std;


int main() {
	ios_base::sync_with_stdio(false);
	cin.tie(NULL);
	
	int n;
	cin >> n;
	vector<int> pp(n,0);
	long long total_sum = 0;
	for(int i=0;i<n;i++){
		cin >> pp[i];
		total_sum+=pp[i];
	}
	sort(pp.begin(),pp.end());

	int k = (n/2);
	long long pre_sum = 0;
	
	
	for(int i=0;i<k;i++){
		
		pre_sum+=pp[i];
	}
	long long max_diff_sum = total_sum-2*pre_sum;
	int min_diff_cnt = n%2;
	cout  << min_diff_cnt << ' ' << max_diff_sum ;
	return 0;
}
