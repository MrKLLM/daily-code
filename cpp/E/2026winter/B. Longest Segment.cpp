#include<bits/stdc++.h>
using namespace std;



int main() {
	ios_base::sync_with_stdio(false);
	cin.tie(NULL);
	
	int n;
	cin >> n;
	vector<pair<int,int>> points(n);
	
	long long maxd_sq = 0;
	for(int i=0;i<n;i++){
		cin >> points[i].first >> points[i].second;
	}
	for(int i=0;i<n;i++){
		for(int j=i+1;j<n;j++){
			long long dx = points[i].first-points[j].first;
			long long dy = points[i].second-points[j].second;
			long long dist_sq = pow(dx,2)+pow(dy,2);
			if(dist_sq>maxd_sq){
				maxd_sq=dist_sq;
			}
			
		}
	}
	double ans = sqrt((double)maxd_sq);
	cout << fixed << setprecision(10) << ans << "\n";
	return 0;
}
