#include<bits/stdc++.h>
using namespace std;

#define MAX (100)


int C = 0;//总容量
int n = 0;//个数
int w[MAX];//重量
int p[MAX];//价值
vector<int> x;//第i个是否放入背包，放入为1
vector<int> bestx;//最佳选择
int cw = 0;//当前重量
int cp = 0;//当前价值
int bestp = 0;//最大价值
int r = 0;//剩余价值


void backtrack(int t,int cw,int cp){
	if(t >= n){
		if(bestp<cp){
			bestx = x;
			bestp = cp;
		}
		return;
	}
	r-=p[t];
	
	if(cw + w[t] <= C){
		x[t] = 1;//放
		backtrack(t+1,cw + w[t],cp + p[t]);
	}
	x[t] = 0;
	if(cp+r>bestp){
		backtrack(t+1,cw,cp);
	}
	r+=p[t];
}

int main() {
	cin >> n >> C;
	for(int i=0;i<n;i++){
		cin >> w[i] >> p[i];
		r+=p[i];
	}
	x.assign(n,0);
	bestx.assign(n,0);
	
	backtrack(0,cw,cp);
	cout << bestp << endl;
	for(int i=0;i<n;i++){
		cout << bestx[i] << ' ';
	}
	return 0;
}

