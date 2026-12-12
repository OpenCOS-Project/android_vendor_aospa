package com.heytap.nearx.track.event.dao;

import com.heytap.nearx.track.TrackContext;

public interface ITrack {
    ITrack add(String name, Object value);
    void commit(TrackContext context);
}
