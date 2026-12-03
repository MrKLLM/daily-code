#include<bits/stdc++.h>
using namespace std;

int f(int x){
	return pow(x,2)+x*2+3;
}

int main() {
	ios_base::sync_with_stdio(false);
	cin.tie(NULL);
	
	int t;
	cin >> t;
	int sum = f(f(f(t)+t)+f(f(t)));
//	if(){
//		
//	}
	cout << sum;
	return 0;
}
