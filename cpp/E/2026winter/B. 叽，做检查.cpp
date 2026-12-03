#include<bits/stdc++.h>
using namespace std;


int main() {
	ios_base::sync_with_stdio(false);
	cin.tie(NULL);
	
	int m;
	long long v;
	cin >> m >> v;
	long long cnt = 1;
	long long sum = 0;
	for(int i=0;i<m;i++){
		long long tmp;
		cin >> tmp;
		
		if(sum+tmp>v){
			cnt++;
			sum = tmp;
		}else{
			sum+=tmp;
		}
	}
	cout << cnt;
	return 0;
}
