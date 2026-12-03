#include <iostream>
#include <vector>

using namespace std;

int main() {
	ios_base::sync_with_stdio(false);
	cin.tie(NULL);
	
	int H, W;
	if (!(cin >> H >> W)) return 0;
	
	vector<vector<int>> A(H, vector<int>(W));
	for (int i = 0; i < H; ++i) {
		for (int j = 0; j < W; ++j) {
			cin >> A[i][j];
		}
	}
	
	for (int j = 0; j < W; ++j) {
		for (int i = 0; i < H; ++i) {
			cout << A[i][j];
			if (i < H - 1) cout << " ";
		}
		cout << "\n";
	}
	
	return 0;
}
