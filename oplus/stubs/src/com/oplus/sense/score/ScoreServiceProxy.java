package com.oplus.sense.score;

public class ScoreServiceProxy {
    private static final ScoreServiceProxy INSTANCE = new ScoreServiceProxy();

    public static ScoreServiceProxy getInstance() {
        return INSTANCE;
    }

    public void registerScoreChanged(int a, int b, int c, int d, IScoreCallback callback) {}
}
