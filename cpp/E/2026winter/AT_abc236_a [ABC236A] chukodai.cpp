#include<bits/stdc++.h>
using namespace std;
#ifndef DEBUG
#define DEBUG (0)
#endif

int main() {
	ios_base::sync_with_stdio(false);
	cin.tie(NULL);
	
	string s;
	int a,b;
	cin >> s >> a >> b;
	char tmp = s[a-1];
	s[a-1] = s[b-1];
	s[b-1] = tmp;
	cout << s;
	return 0;
}
