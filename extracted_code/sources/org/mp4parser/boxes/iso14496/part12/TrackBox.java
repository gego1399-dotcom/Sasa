package org.mp4parser.boxes.iso14496.part12;

import java.util.List;
import org.mp4parser.support.b;
import rm.c;

/* loaded from: classes4.dex */
public class TrackBox extends b {
    public static final String TYPE = "trak";
    private SampleTableBox sampleTableBox;

    public TrackBox() {
        super(TYPE);
    }

    public MediaBox getMediaBox() {
        return (MediaBox) zm.b.a(this, "mdia[0]");
    }

    public SampleTableBox getSampleTableBox() {
        MediaInformationBox mediaInformationBox;
        SampleTableBox sampleTableBox = this.sampleTableBox;
        if (sampleTableBox != null) {
            return sampleTableBox;
        }
        MediaBox mediaBox = getMediaBox();
        if (mediaBox == null || (mediaInformationBox = mediaBox.getMediaInformationBox()) == null) {
            return null;
        }
        SampleTableBox sampleTableBox2 = mediaInformationBox.getSampleTableBox();
        this.sampleTableBox = sampleTableBox2;
        return sampleTableBox2;
    }

    public TrackHeaderBox getTrackHeaderBox() {
        return (TrackHeaderBox) zm.b.a(this, "tkhd[0]");
    }

    @Override // rm.b, org.mp4parser.boxes.sampleentry.SampleEntry
    public void setBoxes(List<? extends c> list) {
        super.setBoxes(list);
        this.sampleTableBox = null;
    }
}
