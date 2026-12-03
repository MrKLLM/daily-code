#include<bits/stdc++.h>
using namespace std;


int main() {
	ios_base::sync_with_stdio(false);
	cin.tie(NULL);
	
	string s;
	cin >> s;
	string t;
	for(int i=0;i<100000;i++){
		t+="oxx";
	}
	if(t.find(s)!=string::npos){
		cout << "Yes";
	}else{
		cout << "No";
	}
	return 0;
}
