#include<bits/stdc++.h>
using namespace std;

pair<int, int> query(long long p, long long q) {
	cout << "? " << p << " " << q << endl;
	int x, y;
	cin >> x >> y;
	return {x, y};
}

void fun() {
	long long n, a, m;
	cin >> n >> a >> m;
	
	long long p = 1;
	while (p + m <= n) {
		pair res = query(p, p + m);
		if (res.first + res.second == 1) break;
		p += m;
	}
	
	long long l = max(1LL, p - m);
	long long r = p;
	
	while (l < r) {
		long long mid = (l + r) / 2;
		long long q = mid + m;
		if (q > n) q = n;
		auto res = query(mid, q);
		if (res.first + res.second == 1) {
			r = mid;
		} else {
			l = mid + 1;
		}
	}
	
	cout << "! " << l << endl;
}

int main() {
	ios_base::sync_with_stdio(false);
	cin.tie(NULL);
	
	fun();
	
	return 0;
}
