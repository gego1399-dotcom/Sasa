package org.mp4parser.boxes.iso14496.part12;

import org.mp4parser.support.b;

/* loaded from: classes4.dex */
public class MediaBox extends b {
    public static final String TYPE = "mdia";

    public MediaBox() {
        super(TYPE);
    }

    public HandlerBox getHandlerBox() {
        return (HandlerBox) zm.b.a(this, "hdlr[0]");
    }

    public MediaHeaderBox getMediaHeaderBox() {
        return (MediaHeaderBox) zm.b.a(this, "mdhd[0]");
    }

    public MediaInformationBox getMediaInformationBox() {
        return (MediaInformationBox) zm.b.a(this, "minf[0]");
    }
}
