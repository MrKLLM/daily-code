#include<bits/stdc++.h>
using namespace std;


int main() {
	ios_base::sync_with_stdio(false);
	cin.tie(NULL);
	
	int n;
	cin >> n;
	if(n>=42){
		n += 1;
	}
	cout << "AGC" << setfill('0') << setw(3) << n ;
	return 0;
}
