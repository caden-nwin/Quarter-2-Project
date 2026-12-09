public class Obstacle {

    Obstacle[] obs = new Obstacle[5];

    int x;

    public Obstacle(int x) {
        this.x = x;
    }

    // Method or separate constructor to populate the array
    public void createObstacles() {
        for (int i = 0; i < obs.length; i++) {
            obs[i] = new Obstacle(50 + 50 * i);
        }
    }
}