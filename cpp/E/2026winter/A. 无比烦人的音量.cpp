#include<bits/stdc++.h>
using namespace std;



int main() {
	ios_base::sync_with_stdio(false);
	cin.tie(NULL);
	
	long long a,b,k;

	cin >> a >> b >> k;
	if (a == b) {
		cout << 0;
		return 0;
	}
	if (b < a) {
		cout << (a - b);
		return 0;
	}
    long long d = b - a;
	long long m = (d + k - 1) / k;
	long long reach = a + m * k;
	long long ans = m + (reach - b);
	cout << ans;
	return 0;
}
