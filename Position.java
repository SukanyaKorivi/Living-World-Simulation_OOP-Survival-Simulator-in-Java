public class Position {

    private int x;
    private int y;

    public Position(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void move(int dx, int dy) {
    x += dx;
    y += dy;
}

public int getX() {
    return x;
}

public int getY() {
    return y;
}


public int distanceTo(Position other) {

    int dx = x - other.x;
    int dy = y - other.y;

    return Math.abs(dx) + Math.abs(dy);
}

public boolean samePosition(Position other) {
    return x == other.x && y == other.y;
}
 @Override
    public String toString() {
        return "(" + x + "," + y + ")";
    }
}