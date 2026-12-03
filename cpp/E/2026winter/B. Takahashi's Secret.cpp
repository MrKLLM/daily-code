#include<bits/stdc++.h>
using namespace std;


int main() {
	ios_base::sync_with_stdio(false);
	cin.tie(NULL);
	
	int n,x;
	cin >> n >> x;
	vector<int> A(n+5,0);
	vector<int> know(n+5,0);
	for(int i=1;i<=n;i++){
		cin >> A[i];
	}
	
	int ans = 0;
	int frd = x;
	
	while(know[frd] == 0){
		know[frd] = 1;
		ans++;
		frd = A[frd];
	}
	cout << ans;
	return 0;
}
