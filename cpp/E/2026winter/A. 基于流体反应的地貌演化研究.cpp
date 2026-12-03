#include<bits/stdc++.h>
using namespace std;


int main() {
	ios_base::sync_with_stdio(false);
	cin.tie(NULL);
	
	int n;
	cin >> n;
    string s1, s2;
	cin >> s1 >> s2;
	int obsidian = 0;
	int cobblestone = 0;
	int stone = 0;
	for(int i=0;i<n;i++){
		if (s1[i] == 'W' && s2[i] == 'L') {
			obsidian++;
		} else if (s1[i] == 'W' && s2[i] == 'F') {
			cobblestone++;
		} else if ((s1[i] == 'L' || s1[i] == 'F') && s2[i] == 'W') {
			stone++;
		}
	}
	cout << obsidian << " " << cobblestone << " " << stone;
	return 0;
}
