package org.mp4parser.boxes.apple;

import Rh.C;
import com.adjust.sdk.Constants;
import de.C2959j;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.Collections;
import java.util.Hashtable;
import java.util.List;
import mi.AbstractC4307q;
import org.mp4parser.boxes.sampleentry.SampleEntry;
import org.mp4parser.support.a;
import rm.c;
import rm.e;

/* loaded from: classes4.dex */
public class TimeCodeBox extends a implements SampleEntry, e {
    public static final String TYPE = "tmcd";
    private static /* synthetic */ sm.a ajc$tjp_0;
    private static /* synthetic */ sm.a ajc$tjp_1;
    private static /* synthetic */ sm.a ajc$tjp_10;
    private static /* synthetic */ sm.a ajc$tjp_11;
    private static /* synthetic */ sm.a ajc$tjp_12;
    private static /* synthetic */ sm.a ajc$tjp_13;
    private static /* synthetic */ sm.a ajc$tjp_14;
    private static /* synthetic */ sm.a ajc$tjp_15;
    private static /* synthetic */ sm.a ajc$tjp_16;
    private static /* synthetic */ sm.a ajc$tjp_17;
    private static /* synthetic */ sm.a ajc$tjp_18;
    private static /* synthetic */ sm.a ajc$tjp_19;
    private static /* synthetic */ sm.a ajc$tjp_2;
    private static /* synthetic */ sm.a ajc$tjp_20;
    private static /* synthetic */ sm.a ajc$tjp_21;
    private static /* synthetic */ sm.a ajc$tjp_3;
    private static /* synthetic */ sm.a ajc$tjp_4;
    private static /* synthetic */ sm.a ajc$tjp_5;
    private static /* synthetic */ sm.a ajc$tjp_6;
    private static /* synthetic */ sm.a ajc$tjp_7;
    private static /* synthetic */ sm.a ajc$tjp_8;
    private static /* synthetic */ sm.a ajc$tjp_9;
    int dataReferenceIndex;
    long flags;
    int frameDuration;
    int numberOfFrames;
    int reserved1;
    int reserved2;
    byte[] rest;
    int timeScale;

    static {
        ajc$preClinit();
    }

    public TimeCodeBox() {
        super(TYPE);
        this.rest = new byte[0];
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("TimeCodeBox.java", TimeCodeBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("getDataReferenceIndex", "org.mp4parser.boxes.apple.TimeCodeBox", "", "", "", "int"));
        ajc$tjp_1 = aVar.e(aVar.d("setDataReferenceIndex", "org.mp4parser.boxes.apple.TimeCodeBox", "int", "dataReferenceIndex", "", "void"));
        ajc$tjp_10 = aVar.e(aVar.d("setReserved1", "org.mp4parser.boxes.apple.TimeCodeBox", "int", "reserved1", "", "void"));
        ajc$tjp_11 = aVar.e(aVar.d("getReserved2", "org.mp4parser.boxes.apple.TimeCodeBox", "", "", "", "int"));
        ajc$tjp_12 = aVar.e(aVar.d("setReserved2", "org.mp4parser.boxes.apple.TimeCodeBox", "int", "reserved2", "", "void"));
        ajc$tjp_13 = aVar.e(aVar.d("getFlags", "org.mp4parser.boxes.apple.TimeCodeBox", "", "", "", Constants.LONG));
        ajc$tjp_14 = aVar.e(aVar.d("setFlags", "org.mp4parser.boxes.apple.TimeCodeBox", Constants.LONG, "flags", "", "void"));
        ajc$tjp_15 = aVar.e(aVar.d("getRest", "org.mp4parser.boxes.apple.TimeCodeBox", "", "", "", "[B"));
        ajc$tjp_16 = aVar.e(aVar.d("setRest", "org.mp4parser.boxes.apple.TimeCodeBox", "[B", "rest", "", "void"));
        ajc$tjp_17 = aVar.e(aVar.d("getBoxes", "org.mp4parser.boxes.apple.TimeCodeBox", "", "", "", "java.util.List"));
        ajc$tjp_18 = aVar.e(aVar.d("setBoxes", "org.mp4parser.boxes.apple.TimeCodeBox", "java.util.List", "boxes", "", "void"));
        ajc$tjp_19 = aVar.e(aVar.d("getBoxes", "org.mp4parser.boxes.apple.TimeCodeBox", "java.lang.Class", "clazz", "", "java.util.List"));
        ajc$tjp_2 = aVar.e(aVar.d("toString", "org.mp4parser.boxes.apple.TimeCodeBox", "", "", "", "java.lang.String"));
        ajc$tjp_20 = aVar.e(aVar.d("getBoxes", "org.mp4parser.boxes.apple.TimeCodeBox", "java.lang.Class:boolean", "clazz:recursive", "", "java.util.List"));
        ajc$tjp_21 = aVar.e(aVar.d("writeContainer", "org.mp4parser.boxes.apple.TimeCodeBox", "java.nio.channels.WritableByteChannel", "bb", "java.io.IOException", "void"));
        ajc$tjp_3 = aVar.e(aVar.d("getTimeScale", "org.mp4parser.boxes.apple.TimeCodeBox", "", "", "", "int"));
        ajc$tjp_4 = aVar.e(aVar.d("setTimeScale", "org.mp4parser.boxes.apple.TimeCodeBox", "int", "timeScale", "", "void"));
        ajc$tjp_5 = aVar.e(aVar.d("getFrameDuration", "org.mp4parser.boxes.apple.TimeCodeBox", "", "", "", "int"));
        ajc$tjp_6 = aVar.e(aVar.d("setFrameDuration", "org.mp4parser.boxes.apple.TimeCodeBox", "int", "frameDuration", "", "void"));
        ajc$tjp_7 = aVar.e(aVar.d("getNumberOfFrames", "org.mp4parser.boxes.apple.TimeCodeBox", "", "", "", "int"));
        ajc$tjp_8 = aVar.e(aVar.d("setNumberOfFrames", "org.mp4parser.boxes.apple.TimeCodeBox", "int", "numberOfFrames", "", "void"));
        ajc$tjp_9 = aVar.e(aVar.d("getReserved1", "org.mp4parser.boxes.apple.TimeCodeBox", "", "", "", "int"));
    }

    @Override // org.mp4parser.support.a
    public void _parseDetails(ByteBuffer byteBuffer) {
        byteBuffer.position(6);
        this.dataReferenceIndex = zm.a.u(byteBuffer);
        this.reserved1 = byteBuffer.getInt();
        this.flags = zm.a.x(byteBuffer);
        this.timeScale = byteBuffer.getInt();
        this.frameDuration = byteBuffer.getInt();
        this.numberOfFrames = zm.a.a(byteBuffer.get());
        this.reserved2 = zm.a.w(byteBuffer);
        byte[] bArr = new byte[byteBuffer.remaining()];
        this.rest = bArr;
        byteBuffer.get(bArr);
    }

    @Override // org.mp4parser.boxes.sampleentry.SampleEntry, rm.e
    public List<c> getBoxes() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_17, this, this));
        return Collections.EMPTY_LIST;
    }

    @Override // org.mp4parser.support.a
    public void getContent(ByteBuffer byteBuffer) {
        byteBuffer.put(new byte[6]);
        zm.a.G(this.dataReferenceIndex, byteBuffer);
        byteBuffer.putInt(this.reserved1);
        byteBuffer.putInt((int) this.flags);
        byteBuffer.putInt(this.timeScale);
        byteBuffer.putInt(this.frameDuration);
        byteBuffer.put((byte) (this.numberOfFrames & 255));
        zm.a.I(this.reserved2, byteBuffer);
        byteBuffer.put(this.rest);
    }

    @Override // org.mp4parser.support.a
    public long getContentSize() {
        return this.rest.length + 28;
    }

    @Override // org.mp4parser.boxes.sampleentry.SampleEntry
    public int getDataReferenceIndex() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_0, this, this));
        return this.dataReferenceIndex;
    }

    public long getFlags() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_13, this, this));
        return this.flags;
    }

    public int getFrameDuration() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_5, this, this));
        return this.frameDuration;
    }

    public int getNumberOfFrames() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_7, this, this));
        return this.numberOfFrames;
    }

    public int getReserved1() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_9, this, this));
        return this.reserved1;
    }

    public int getReserved2() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_11, this, this));
        return this.reserved2;
    }

    public byte[] getRest() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_15, this, this));
        return this.rest;
    }

    public int getTimeScale() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_3, this, this));
        return this.timeScale;
    }

    @Override // org.mp4parser.boxes.sampleentry.SampleEntry
    public void setBoxes(List<? extends c> list) {
        C2959j c2 = tm.a.c(ajc$tjp_18, this, this, list);
        org.mp4parser.support.e.a().getClass();
        org.mp4parser.support.e.b(c2);
        throw new RuntimeException("Time Code Box doesn't accept any children");
    }

    @Override // org.mp4parser.boxes.sampleentry.SampleEntry
    public void setDataReferenceIndex(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_1, this, this, new Integer(i10)));
        this.dataReferenceIndex = i10;
    }

    public void setFlags(long j10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_14, this, this, new Long(j10)));
        this.flags = j10;
    }

    public void setFrameDuration(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_6, this, this, new Integer(i10)));
        this.frameDuration = i10;
    }

    public void setNumberOfFrames(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_8, this, this, new Integer(i10)));
        this.numberOfFrames = i10;
    }

    public void setReserved1(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_10, this, this, new Integer(i10)));
        this.reserved1 = i10;
    }

    public void setReserved2(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_12, this, this, new Integer(i10)));
        this.reserved2 = i10;
    }

    public void setRest(byte[] bArr) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_16, this, this, bArr));
        this.rest = bArr;
    }

    public void setTimeScale(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_4, this, this, new Integer(i10)));
        this.timeScale = i10;
    }

    public String toString() {
        StringBuilder h6 = AbstractC4307q.h(tm.a.b(ajc$tjp_2, this, this), "TimeCodeBox{timeScale=");
        h6.append(this.timeScale);
        h6.append(", frameDuration=");
        h6.append(this.frameDuration);
        h6.append(", numberOfFrames=");
        h6.append(this.numberOfFrames);
        h6.append(", reserved1=");
        h6.append(this.reserved1);
        h6.append(", reserved2=");
        h6.append(this.reserved2);
        h6.append(", flags=");
        return C.r(h6, this.flags, '}');
    }

    @Override // org.mp4parser.boxes.sampleentry.SampleEntry, rm.e
    public void writeContainer(WritableByteChannel writableByteChannel) throws IOException {
        AbstractC4307q.k(tm.a.c(ajc$tjp_21, this, this, writableByteChannel));
    }

    @Override // org.mp4parser.boxes.sampleentry.SampleEntry, rm.e
    public <T extends c> List<T> getBoxes(Class<T> cls) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_19, this, this, cls));
        return Collections.EMPTY_LIST;
    }

    @Override // org.mp4parser.boxes.sampleentry.SampleEntry, rm.e
    public <T extends c> List<T> getBoxes(Class<T> cls, boolean z5) {
        new Boolean(z5);
        Hashtable hashtable = tm.a.f55272b;
        org.mp4parser.support.e.a().getClass();
        if (!isParsed()) {
            parseDetails();
        }
        return Collections.EMPTY_LIST;
    }
}
