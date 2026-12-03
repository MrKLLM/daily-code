#include<bits/stdc++.h>
using namespace std;


int main() {
	ios_base::sync_with_stdio(false);
	cin.tie(NULL);
	
	int t;
	cin >> t;
	char mp[256] = {0};
	mp['<'] = 'a';
	mp['^'] = 'w';
	mp['v'] = 's';
	mp['>'] = 'd';
	mp['A'] = 'u';
	mp['B'] = 'i';
	mp['L'] = 'j';
	mp['R'] = 'k';
	for(int i=0;i<t;i++){
		int n;
		string s;
		cin >> n >> s;
		string ans = "";
		for(int i=0;i<n;i++){
			ans+=mp[s[i]];
		}
		cout << ans << endl;
	}
	return 0;
}
