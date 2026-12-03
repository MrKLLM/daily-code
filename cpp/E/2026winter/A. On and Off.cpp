#include<bits/stdc++.h>
using namespace std;


int main() {
	ios_base::sync_with_stdio(false);
	cin.tie(NULL);
	
	int s,t,x;
	cin >> s >> t >> x;
	if(t == 0){
		t = 24;
	}
	if(s < t){
		if(s <= x && x < t){
			cout << "Yes";
		}else{
			cout << "No";
		}
	}else{
		if(s <= x || x < t){
			cout << "Yes";
		}else{
			cout << "No";
		}
	}
	return 0;
}
