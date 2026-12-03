#include<bits/stdc++.h>
using namespace std;


int main() {
	ios_base::sync_with_stdio(false);
	cin.tie(NULL);
	
	int n;
	cin >> n;
	double x,y;
	double prex = 0;
	double prey = 0;
	double len = 0;
	for(int i=0;i<n;i++){
		double x,y;
		cin >> x >> y;
		len += sqrt(pow(x-prex,2)+pow(y-prey,2));
		prex = x;
		prey = y;
	}
	cout << fixed << setprecision(10)<< len;
	return 0;
}
