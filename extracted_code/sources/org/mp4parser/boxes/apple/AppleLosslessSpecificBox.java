package org.mp4parser.boxes.apple;

import com.adjust.sdk.Constants;
import java.nio.ByteBuffer;
import mi.AbstractC4307q;
import org.mp4parser.support.c;
import sm.a;

/* loaded from: classes4.dex */
public final class AppleLosslessSpecificBox extends c {
    public static final String TYPE = "alac";
    private static /* synthetic */ a ajc$tjp_0;
    private static /* synthetic */ a ajc$tjp_1;
    private static /* synthetic */ a ajc$tjp_10;
    private static /* synthetic */ a ajc$tjp_11;
    private static /* synthetic */ a ajc$tjp_12;
    private static /* synthetic */ a ajc$tjp_13;
    private static /* synthetic */ a ajc$tjp_14;
    private static /* synthetic */ a ajc$tjp_15;
    private static /* synthetic */ a ajc$tjp_16;
    private static /* synthetic */ a ajc$tjp_17;
    private static /* synthetic */ a ajc$tjp_18;
    private static /* synthetic */ a ajc$tjp_19;
    private static /* synthetic */ a ajc$tjp_2;
    private static /* synthetic */ a ajc$tjp_20;
    private static /* synthetic */ a ajc$tjp_21;
    private static /* synthetic */ a ajc$tjp_3;
    private static /* synthetic */ a ajc$tjp_4;
    private static /* synthetic */ a ajc$tjp_5;
    private static /* synthetic */ a ajc$tjp_6;
    private static /* synthetic */ a ajc$tjp_7;
    private static /* synthetic */ a ajc$tjp_8;
    private static /* synthetic */ a ajc$tjp_9;
    private long bitRate;
    private int channels;
    private int historyMult;
    private int initialHistory;
    private int kModifier;
    private long maxCodedFrameSize;
    private long maxSamplePerFrame;
    private long sampleRate;
    private int sampleSize;
    private int unknown1;
    private int unknown2;

    static {
        ajc$preClinit();
    }

    public AppleLosslessSpecificBox() {
        super("alac");
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("AppleLosslessSpecificBox.java", AppleLosslessSpecificBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("getMaxSamplePerFrame", "org.mp4parser.boxes.apple.AppleLosslessSpecificBox", "", "", "", Constants.LONG));
        ajc$tjp_1 = aVar.e(aVar.d("setMaxSamplePerFrame", "org.mp4parser.boxes.apple.AppleLosslessSpecificBox", "int", "maxSamplePerFrame", "", "void"));
        ajc$tjp_10 = aVar.e(aVar.d("getKModifier", "org.mp4parser.boxes.apple.AppleLosslessSpecificBox", "", "", "", "int"));
        ajc$tjp_11 = aVar.e(aVar.d("setKModifier", "org.mp4parser.boxes.apple.AppleLosslessSpecificBox", "int", "kModifier", "", "void"));
        ajc$tjp_12 = aVar.e(aVar.d("getChannels", "org.mp4parser.boxes.apple.AppleLosslessSpecificBox", "", "", "", "int"));
        ajc$tjp_13 = aVar.e(aVar.d("setChannels", "org.mp4parser.boxes.apple.AppleLosslessSpecificBox", "int", "channels", "", "void"));
        ajc$tjp_14 = aVar.e(aVar.d("getUnknown2", "org.mp4parser.boxes.apple.AppleLosslessSpecificBox", "", "", "", "int"));
        ajc$tjp_15 = aVar.e(aVar.d("setUnknown2", "org.mp4parser.boxes.apple.AppleLosslessSpecificBox", "int", "unknown2", "", "void"));
        ajc$tjp_16 = aVar.e(aVar.d("getMaxCodedFrameSize", "org.mp4parser.boxes.apple.AppleLosslessSpecificBox", "", "", "", Constants.LONG));
        ajc$tjp_17 = aVar.e(aVar.d("setMaxCodedFrameSize", "org.mp4parser.boxes.apple.AppleLosslessSpecificBox", "int", "maxCodedFrameSize", "", "void"));
        ajc$tjp_18 = aVar.e(aVar.d("getBitRate", "org.mp4parser.boxes.apple.AppleLosslessSpecificBox", "", "", "", Constants.LONG));
        ajc$tjp_19 = aVar.e(aVar.d("setBitRate", "org.mp4parser.boxes.apple.AppleLosslessSpecificBox", "int", "bitRate", "", "void"));
        ajc$tjp_2 = aVar.e(aVar.d("getUnknown1", "org.mp4parser.boxes.apple.AppleLosslessSpecificBox", "", "", "", "int"));
        ajc$tjp_20 = aVar.e(aVar.d("getSampleRate", "org.mp4parser.boxes.apple.AppleLosslessSpecificBox", "", "", "", Constants.LONG));
        ajc$tjp_21 = aVar.e(aVar.d("setSampleRate", "org.mp4parser.boxes.apple.AppleLosslessSpecificBox", "int", "sampleRate", "", "void"));
        ajc$tjp_3 = aVar.e(aVar.d("setUnknown1", "org.mp4parser.boxes.apple.AppleLosslessSpecificBox", "int", "unknown1", "", "void"));
        ajc$tjp_4 = aVar.e(aVar.d("getSampleSize", "org.mp4parser.boxes.apple.AppleLosslessSpecificBox", "", "", "", "int"));
        ajc$tjp_5 = aVar.e(aVar.d("setSampleSize", "org.mp4parser.boxes.apple.AppleLosslessSpecificBox", "int", "sampleSize", "", "void"));
        ajc$tjp_6 = aVar.e(aVar.d("getHistoryMult", "org.mp4parser.boxes.apple.AppleLosslessSpecificBox", "", "", "", "int"));
        ajc$tjp_7 = aVar.e(aVar.d("setHistoryMult", "org.mp4parser.boxes.apple.AppleLosslessSpecificBox", "int", "historyMult", "", "void"));
        ajc$tjp_8 = aVar.e(aVar.d("getInitialHistory", "org.mp4parser.boxes.apple.AppleLosslessSpecificBox", "", "", "", "int"));
        ajc$tjp_9 = aVar.e(aVar.d("setInitialHistory", "org.mp4parser.boxes.apple.AppleLosslessSpecificBox", "int", "initialHistory", "", "void"));
    }

    @Override // org.mp4parser.support.a
    public void _parseDetails(ByteBuffer byteBuffer) {
        parseVersionAndFlags(byteBuffer);
        this.maxSamplePerFrame = zm.a.x(byteBuffer);
        this.unknown1 = zm.a.a(byteBuffer.get());
        this.sampleSize = zm.a.a(byteBuffer.get());
        this.historyMult = zm.a.a(byteBuffer.get());
        this.initialHistory = zm.a.a(byteBuffer.get());
        this.kModifier = zm.a.a(byteBuffer.get());
        this.channels = zm.a.a(byteBuffer.get());
        this.unknown2 = zm.a.u(byteBuffer);
        this.maxCodedFrameSize = zm.a.x(byteBuffer);
        this.bitRate = zm.a.x(byteBuffer);
        this.sampleRate = zm.a.x(byteBuffer);
    }

    public long getBitRate() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_18, this, this));
        return this.bitRate;
    }

    public int getChannels() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_12, this, this));
        return this.channels;
    }

    @Override // org.mp4parser.support.a
    public void getContent(ByteBuffer byteBuffer) {
        writeVersionAndFlags(byteBuffer);
        byteBuffer.putInt((int) this.maxSamplePerFrame);
        byteBuffer.put((byte) (this.unknown1 & 255));
        byteBuffer.put((byte) (this.sampleSize & 255));
        byteBuffer.put((byte) (this.historyMult & 255));
        byteBuffer.put((byte) (this.initialHistory & 255));
        byteBuffer.put((byte) (this.kModifier & 255));
        byteBuffer.put((byte) (this.channels & 255));
        zm.a.G(this.unknown2, byteBuffer);
        byteBuffer.putInt((int) this.maxCodedFrameSize);
        byteBuffer.putInt((int) this.bitRate);
        byteBuffer.putInt((int) this.sampleRate);
    }

    @Override // org.mp4parser.support.a
    public long getContentSize() {
        return 28L;
    }

    public int getHistoryMult() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_6, this, this));
        return this.historyMult;
    }

    public int getInitialHistory() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_8, this, this));
        return this.initialHistory;
    }

    public int getKModifier() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_10, this, this));
        return this.kModifier;
    }

    public long getMaxCodedFrameSize() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_16, this, this));
        return this.maxCodedFrameSize;
    }

    public long getMaxSamplePerFrame() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_0, this, this));
        return this.maxSamplePerFrame;
    }

    public long getSampleRate() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_20, this, this));
        return this.sampleRate;
    }

    public int getSampleSize() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_4, this, this));
        return this.sampleSize;
    }

    public int getUnknown1() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_2, this, this));
        return this.unknown1;
    }

    public int getUnknown2() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_14, this, this));
        return this.unknown2;
    }

    public void setBitRate(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_19, this, this, new Integer(i10)));
        this.bitRate = i10;
    }

    public void setChannels(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_13, this, this, new Integer(i10)));
        this.channels = i10;
    }

    public void setHistoryMult(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_7, this, this, new Integer(i10)));
        this.historyMult = i10;
    }

    public void setInitialHistory(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_9, this, this, new Integer(i10)));
        this.initialHistory = i10;
    }

    public void setKModifier(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_11, this, this, new Integer(i10)));
        this.kModifier = i10;
    }

    public void setMaxCodedFrameSize(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_17, this, this, new Integer(i10)));
        this.maxCodedFrameSize = i10;
    }

    public void setMaxSamplePerFrame(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_1, this, this, new Integer(i10)));
        this.maxSamplePerFrame = i10;
    }

    public void setSampleRate(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_21, this, this, new Integer(i10)));
        this.sampleRate = i10;
    }

    public void setSampleSize(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_5, this, this, new Integer(i10)));
        this.sampleSize = i10;
    }

    public void setUnknown1(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_3, this, this, new Integer(i10)));
        this.unknown1 = i10;
    }

    public void setUnknown2(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_15, this, this, new Integer(i10)));
        this.unknown2 = i10;
    }
}
