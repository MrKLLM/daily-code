#include<bits/stdc++.h>
using namespace std;


int main() {
	ios_base::sync_with_stdio(false);
	cin.tie(NULL);
	
	long long a,b;
	cin >> a >> b;
	bool flag = false;
	while(a>0||b>0){
		int num1 = a%10;
		int num2 = b%10;
		if(num1+num2>=10){
			flag = true;
			break;
		}
		a/=10;
		b/=10;
	}
	if(flag){
		cout << "Hard";
	}else{
		cout << "Easy";
	}
	return 0;
}
