#include<bits/stdc++.h>
using namespace std;


int main() {
	ios_base::sync_with_stdio(false);
	cin.tie(NULL);
	
	int n,q;
	cin >> n >> q;
	vector<int> A;
	for(int i=0;i<n;i++){
		int tmp;
		cin >> tmp;
		A.push_back(tmp);
	}
	
	sort(A.begin(),A.end());
	
	vector<int> ans(q);
	for(int i=0;i<q;i++){
		int standard = 0;
		cin >> standard;
		
		vector<int>::iterator it = lower_bound(A.begin(),A.end(),standard);
		
		ans[i] = A.end() - it;
	}
	
	for(int i=0;i<q;i++){
		cout << ans[i] << "\n";
	}
	return 0;
}
