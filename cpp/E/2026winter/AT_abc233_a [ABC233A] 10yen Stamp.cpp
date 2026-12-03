#include<bits/stdc++.h>
using namespace std;


int main() {
	ios_base::sync_with_stdio(false);
	cin.tie(NULL);
	
	int x,y;
	cin >> x >> y;
	if(x >= y){
		cout << 0;
	}else{
		double cnt1 = double(y-x)/10;
		int cnt2 = (y-x)/10;
		if(cnt1-double(cnt2)==0.0){
			cout << cnt2;
		}else{
			cout << cnt2+1;
		}
	}
	
	return 0;
}
