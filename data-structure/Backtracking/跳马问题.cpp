#include<bits/stdc++.h>
using namespace std;

#define MAX (100)



const int N = 9;//个数
int bests = INT_MAX;//最少路程

int checkerboard[N][N];//棋盘
int dx[8] = {1,2,2,1,-1,-2,-2,-1};
int dy[8] = {-2,-1,1,2,2,1,-1,-2};
int end_x = -1;
int end_y = -1;
int A[N][N]{0};//标记数组
bool isfound = 0;

void backtrack(int t,int x,int y){
	if(x<1 || y<1 || x>8 || y>8){
		return;
	}
	if (t >= bests) return;
	
	if(x == end_x && y == end_y){
		isfound = 1;
		
		if(bests > t){
			bests=t;
		}
	}else{
		A[x][y] = 1;//走过了
		int nx = 0;
		int ny = 0;
		for(int i=0;i<8;i++){
			nx = x+dx[i];
			ny = y+dy[i];
			if(A[nx][ny] == 0){
				
				backtrack(t+1,nx,ny);
			}
		}
		A[x][y]=0;
	}
	
	return;
}

int main() {
	int st_x,st_y;
	cin >> st_x >> st_y >> end_x >> end_y;
	
	backtrack(0,st_x,st_y);
	
	if(isfound==1){
		cout<<bests;
	}else{
		cout<<"-1";
	}
	
	return 0;
}

