#include<bits/stdc++.h>
using namespace std;


int main() {
	ios_base::sync_with_stdio(false);
	cin.tie(NULL);
	
	int n;
	cin >> n;
	unordered_map<string,int> votes;
	string name;

	for(int i=0;i<n;i++){
		cin >> name;
		votes[name]++;
	}
	
	string winnner;
	int max_votes = -1;
	
	for(auto pair:votes){
		if(pair.second>max_votes){
			max_votes = pair.second;
			winnner = pair.first;
		}
	}
	cout << winnner;
	return 0;
}
