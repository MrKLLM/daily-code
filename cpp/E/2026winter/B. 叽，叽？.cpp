#include<bits/stdc++.h>
using namespace std;


int main() {
	ios_base::sync_with_stdio(false);
	cin.tie(NULL);
	
	int n;
	cin >> n;
	set<string> haved;
	for(int i=0;i<n;i++){
		string tmp;
		cin >> tmp;
		if(haved.count(tmp)){
			
		}else{
			cout << "chii~?" << "\n";
			haved.insert(tmp);
		}
		
	}
	return 0;
}
