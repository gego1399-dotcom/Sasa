package org.mp4parser.boxes.iso14496.part12;

import org.mp4parser.support.b;
import rm.c;

/* loaded from: classes4.dex */
public class TrackFragmentBox extends b {
    public static final String TYPE = "traf";

    public TrackFragmentBox() {
        super(TYPE);
    }

    public TrackFragmentHeaderBox getTrackFragmentHeaderBox() {
        for (c cVar : getBoxes()) {
            if (cVar instanceof TrackFragmentHeaderBox) {
                return (TrackFragmentHeaderBox) cVar;
            }
        }
        return null;
    }
}
