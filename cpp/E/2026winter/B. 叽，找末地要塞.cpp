#include<bits/stdc++.h>
using namespace std;


int main() {
	ios_base::sync_with_stdio(false);
	cin.tie(NULL);
	
	double xa,ya,pa,qa,xb,yb,pb,qb;
	cin >> xa >> ya >> pa >> qa >> xb >> yb >> pb >> qb; 
    double ka = pa / qa;
	double kb = pb / qb;
    double x = (yb - ya + ka * xa - kb * xb) / (ka - kb);
    double y = ka * (x - xa) + ya;
	cout << fixed << setprecision(6) << x << ' ' << y;
	return 0;
}
