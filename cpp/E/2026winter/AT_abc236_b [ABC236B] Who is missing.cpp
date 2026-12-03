#include<bits/stdc++.h>
using namespace std;


int main() {
	
	int n;
	cin >> n;
	int arr[100000]{0};
	for(int i=0;i<n*4-1;i++){
		int tmp;
		cin >> tmp;
		arr[tmp]++;
	}
	for(int i=1;i<=n;i++){
		if(arr[i] == 3){
			cout << i;
		}
	}
	return 0;
}
