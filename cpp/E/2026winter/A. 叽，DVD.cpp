#include<bits/stdc++.h>
using namespace std;


int main() {
	ios_base::sync_with_stdio(false);
	cin.tie(NULL);
	
	int n;
	string s;
	cin >> n >> s;
	vector<int> d(n,0);
	for(int i=0;i<n;i++){
		if(i==n-1){
			d[i] = s[i]==s[0]?0:1;
		}else{
			d[i] = s[i]==s[i+1]?0:1;
		}
	}
	for(int i=0;i<n;i++){
		cout << d[i];
	}
	return 0;
}
