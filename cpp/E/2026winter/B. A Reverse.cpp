#include<bits/stdc++.h>
using namespace std;


int main() {
	ios_base::sync_with_stdio(false);
	cin.tie(NULL);
	
	int l,r;
	string s;
	cin >> l >> r >> s;
	for(int i=0;i<l-1;i++){
		cout << s[i];
	}
	for(int i=r-1;i>=l-1;i--){
		cout << s[i];
	}
	for(int i=r;i<s.size();i++){
		cout << s[i];
	}
	
	return 0;
}
