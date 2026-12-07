public class Obstacle {

    int x;

    Obstacle[] obs = new Obstacle[5];

    public Obstacle(int x) {
        this.x = x;
    }

    public Obstacle Obstacles(int x) {

        for (int i = 0; i < obs.length; i++) {
            obs[i] = new Obstacle(50 + 50 * i);
        }

        return obs[x];
    }

}