package org.mp4parser.boxes.sampleentry;

import java.nio.ByteBuffer;
import mi.AbstractC4307q;
import rm.f;

/* loaded from: classes4.dex */
public class AmrSpecificBox extends org.mp4parser.support.a {
    public static final String TYPE = "damr";
    private static /* synthetic */ sm.a ajc$tjp_0;
    private static /* synthetic */ sm.a ajc$tjp_1;
    private static /* synthetic */ sm.a ajc$tjp_2;
    private static /* synthetic */ sm.a ajc$tjp_3;
    private static /* synthetic */ sm.a ajc$tjp_4;
    private static /* synthetic */ sm.a ajc$tjp_5;
    private static /* synthetic */ sm.a ajc$tjp_6;
    private int decoderVersion;
    private int framesPerSample;
    private int modeChangePeriod;
    private int modeSet;
    private String vendor;

    static {
        ajc$preClinit();
    }

    public AmrSpecificBox() {
        super(TYPE);
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("AmrSpecificBox.java", AmrSpecificBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("getVendor", "org.mp4parser.boxes.sampleentry.AmrSpecificBox", "", "", "", "java.lang.String"));
        ajc$tjp_1 = aVar.e(aVar.d("getDecoderVersion", "org.mp4parser.boxes.sampleentry.AmrSpecificBox", "", "", "", "int"));
        ajc$tjp_2 = aVar.e(aVar.d("getModeSet", "org.mp4parser.boxes.sampleentry.AmrSpecificBox", "", "", "", "int"));
        ajc$tjp_3 = aVar.e(aVar.d("getModeChangePeriod", "org.mp4parser.boxes.sampleentry.AmrSpecificBox", "", "", "", "int"));
        ajc$tjp_4 = aVar.e(aVar.d("getFramesPerSample", "org.mp4parser.boxes.sampleentry.AmrSpecificBox", "", "", "", "int"));
        ajc$tjp_5 = aVar.e(aVar.d("getContent", "org.mp4parser.boxes.sampleentry.AmrSpecificBox", "java.nio.ByteBuffer", "byteBuffer", "", "void"));
        ajc$tjp_6 = aVar.e(aVar.d("toString", "org.mp4parser.boxes.sampleentry.AmrSpecificBox", "", "", "", "java.lang.String"));
    }

    @Override // org.mp4parser.support.a
    public void _parseDetails(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[4];
        byteBuffer.get(bArr);
        this.vendor = f.a(bArr);
        this.decoderVersion = zm.a.a(byteBuffer.get());
        this.modeSet = zm.a.u(byteBuffer);
        this.modeChangePeriod = zm.a.a(byteBuffer.get());
        this.framesPerSample = zm.a.a(byteBuffer.get());
    }

    @Override // org.mp4parser.support.a
    public void getContent(ByteBuffer byteBuffer) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_5, this, this, byteBuffer));
        byteBuffer.put(f.b(this.vendor));
        byteBuffer.put((byte) (this.decoderVersion & 255));
        zm.a.G(this.modeSet, byteBuffer);
        byteBuffer.put((byte) (this.modeChangePeriod & 255));
        byteBuffer.put((byte) (this.framesPerSample & 255));
    }

    @Override // org.mp4parser.support.a
    public long getContentSize() {
        return 9L;
    }

    public int getDecoderVersion() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_1, this, this));
        return this.decoderVersion;
    }

    public int getFramesPerSample() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_4, this, this));
        return this.framesPerSample;
    }

    public int getModeChangePeriod() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_3, this, this));
        return this.modeChangePeriod;
    }

    public int getModeSet() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_2, this, this));
        return this.modeSet;
    }

    public String getVendor() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_0, this, this));
        return this.vendor;
    }

    public String toString() {
        StringBuilder h6 = AbstractC4307q.h(tm.a.b(ajc$tjp_6, this, this), "AmrSpecificBox[vendor=");
        h6.append(getVendor());
        h6.append(";decoderVersion=");
        h6.append(getDecoderVersion());
        h6.append(";modeSet=");
        h6.append(getModeSet());
        h6.append(";modeChangePeriod=");
        h6.append(getModeChangePeriod());
        h6.append(";framesPerSample=");
        h6.append(getFramesPerSample());
        h6.append("]");
        return h6.toString();
    }
}
