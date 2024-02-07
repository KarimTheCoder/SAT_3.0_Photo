package com.fortitude.shamsulkarim.ieltsfordory.adapters;

/**
 * Created by karim on 1/20/17.
 */

public class FavLearnedState {


    String beginnerLearnedCount, intermediateLearnedCount, advanceLearnedCount;
    String beginnerFavCount, intermediateFavCount, advanceFavCount;
    String name;

    public FavLearnedState(String name, String beginnerLearnedCount, String intermediateLearnedCount, String advanceLearnedCount, String beginnerFavCount, String intermediateFavCount, String advanceFavCount) {
        this.beginnerLearnedCount = beginnerLearnedCount;
        this.intermediateLearnedCount = intermediateLearnedCount;
        this.advanceLearnedCount = advanceLearnedCount;
        this.beginnerFavCount = beginnerFavCount;
        this.intermediateFavCount = intermediateFavCount;
        this.advanceFavCount = advanceFavCount;
        this.name = name;
    }

}
