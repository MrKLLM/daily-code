#include<bits/stdc++.h>
using namespace std;


int main() {
	ios_base::sync_with_stdio(false);
	cin.tie(NULL);
	
	int n;
	string s;
	cin >> n >> s;
	int zero_regions = 0;
	for(int i=0;i<n;i++){
		
		if(s[i]=='0'){
			
			if(i==s.size()-1||s[i+1]=='1'){

				zero_regions++;
			}
		}
	}
	cout << zero_regions;
	return 0;
}
