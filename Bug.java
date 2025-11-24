public class Bug {
    private int position;
    private boolean facingRight; // true 表示向右，false 表示向左

    public Bug(int initialPosition) {
        position = initialPosition;
        facingRight = true;
    }

    public void turn() {
        facingRight = !facingRight;
    }

    public void move() {
        if (facingRight) {
            position++;
        } else {
            position--;
        }
    }

    public int getPosition() {
        return position;
    }
}
