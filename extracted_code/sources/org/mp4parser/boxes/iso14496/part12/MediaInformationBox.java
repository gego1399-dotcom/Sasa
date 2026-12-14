package org.mp4parser.boxes.iso14496.part12;

import org.mp4parser.support.b;
import rm.c;

/* loaded from: classes4.dex */
public class MediaInformationBox extends b {
    public static final String TYPE = "minf";

    public MediaInformationBox() {
        super(TYPE);
    }

    public AbstractMediaHeaderBox getMediaHeaderBox() {
        for (c cVar : getBoxes()) {
            if (cVar instanceof AbstractMediaHeaderBox) {
                return (AbstractMediaHeaderBox) cVar;
            }
        }
        return null;
    }

    public SampleTableBox getSampleTableBox() {
        return (SampleTableBox) zm.b.a(this, "stbl[0]");
    }
}
