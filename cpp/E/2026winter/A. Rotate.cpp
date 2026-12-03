#include<bits/stdc++.h>
using namespace std;


int main() {
	ios_base::sync_with_stdio(false);
	cin.tie(NULL);
	int num;
	int a,b,c;
	cin >> num;
	c=num%10;
	b=(num/10)%10;
	a=num/100;

	int sum = a*pow(10,2)+b*pow(10,1)+c
	+b*pow(10,2)+c*pow(10,1)+a
	+c*pow(10,2)+a*pow(10,1)+b;
	cout << sum;
	
	
	return 0;
}
