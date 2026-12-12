package com.heytap.nearx.track.event;

import com.heytap.nearx.track.TrackContext;
import com.heytap.nearx.track.event.dao.ITrack;

public final class TrackEvent implements ITrack {
    public TrackEvent(String category, String event) {}

    @Override
    public ITrack add(String name, Object value) {
        return this;
    }

    @Override
    public void commit(TrackContext context) {}
}
