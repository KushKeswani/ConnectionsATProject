package Maze;

public class MazeSolver {
    private char [][] maze;
    private int x,y;
    private int exitx,exity;
public MazeSolver(char[][] maz , int x,int y)
{
maze = maz;
    this.x = x ;
    this.y=y;
    exitx = 0;
    exity=0;
}
public int getIExit(){
    return exitx;
}

public int getJExit(){
    return exity;
}


public void display(){
		for (int r = 0; r < maze.length; r++){
			for (int c = 0; c < maze[r].length; c++){
				System.out.print((maze[r][c] + " "));
			}
		System.out.println();
		}
}

public boolean findExit()
{
	boolean[][] visited = new boolean[maze.length][maze[0].length];
	return escapeVisited(x, y, visited);
}

private boolean escapeVisited(int r, int c, boolean[][] visited)
{
	if (r < 0 || r >= maze.length || c < 0 || c >= maze[0].length) return false;

	if (maze[r][c] == '*' || visited[r][c]) return false;

	if ((r == 0 || r == maze.length - 1 || c == 0 || c == maze[0].length - 1) && maze[r][c] == ' ') {
		exitx = r;
		exity = c;
		return true;
	}

	if (maze[r][c] != ' ' && maze[r][c] != '.' && maze[r][c] != '?') return false;

	visited[r][c] = true;

	if (escapeVisited(r - 1, c, visited)) 
	return true;
	if (escapeVisited(r + 1, c, visited))
	 return true;
	if (escapeVisited(r, c - 1, visited)) 
	return true;
	if (escapeVisited(r, c + 1, visited)) 
	return true;

	return false;
}


}
