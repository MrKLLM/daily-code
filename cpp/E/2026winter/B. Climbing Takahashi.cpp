#include<bits/stdc++.h>
using namespace std;


int main() {
	ios_base::sync_with_stdio(false);
	cin.tie(NULL);
	
	int n;
	cin >> n;
	int pre = 0;
	for(int i=0;i<n;i++){
		
		int tmp;
		cin >> tmp;
		if(i==0){
			pre = tmp;
		}else{
			if(pre>=tmp){
				break;
			}else{
				pre=tmp;
			}
		}
	}
	cout << pre;
	return 0;
}
