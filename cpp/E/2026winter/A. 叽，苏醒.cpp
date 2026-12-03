#include<bits/stdc++.h>
using namespace std;


uint32_t calculate_hash(string s){
	uint32_t h = 0x811C9DC5;
	uint32_t p = 0x01000193;
	for(int i=0;i<s.size();i++){
		h = (h ^ (uint8_t)s[i]) * p;
	}
	return h;
}

int main() {
	ios_base::sync_with_stdio(false);
	cin.tie(NULL);
	
	int T;
	cin >> T;
	string s;
	uint32_t t;
	for(int i=0;i<T;i++){
		cin >> s >> t;
		if(calculate_hash(s) == t){
			cout << "true" << "\n";
		}else{
			cout << "false" << "\n";
		}
	}
	return 0;
}
