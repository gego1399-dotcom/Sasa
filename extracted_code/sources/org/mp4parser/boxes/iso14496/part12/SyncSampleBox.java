package org.mp4parser.boxes.iso14496.part12;

import Rh.C;
import java.nio.ByteBuffer;
import mi.AbstractC4307q;
import org.mp4parser.support.c;
import sm.a;

/* loaded from: classes4.dex */
public class SyncSampleBox extends c {
    public static final String TYPE = "stss";
    private static /* synthetic */ a ajc$tjp_0;
    private static /* synthetic */ a ajc$tjp_1;
    private static /* synthetic */ a ajc$tjp_2;
    private long[] sampleNumber;

    static {
        ajc$preClinit();
    }

    public SyncSampleBox() {
        super(TYPE);
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("SyncSampleBox.java", SyncSampleBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("getSampleNumber", "org.mp4parser.boxes.iso14496.part12.SyncSampleBox", "", "", "", "[J"));
        ajc$tjp_1 = aVar.e(aVar.d("setSampleNumber", "org.mp4parser.boxes.iso14496.part12.SyncSampleBox", "[J", "sampleNumber", "", "void"));
        ajc$tjp_2 = aVar.e(aVar.d("toString", "org.mp4parser.boxes.iso14496.part12.SyncSampleBox", "", "", "", "java.lang.String"));
    }

    @Override // org.mp4parser.support.a
    public void _parseDetails(ByteBuffer byteBuffer) {
        parseVersionAndFlags(byteBuffer);
        int l10 = zm.a.l(zm.a.x(byteBuffer));
        this.sampleNumber = new long[l10];
        for (int i10 = 0; i10 < l10; i10++) {
            this.sampleNumber[i10] = zm.a.x(byteBuffer);
        }
    }

    @Override // org.mp4parser.support.a
    public void getContent(ByteBuffer byteBuffer) {
        writeVersionAndFlags(byteBuffer);
        byteBuffer.putInt(this.sampleNumber.length);
        for (long j10 : this.sampleNumber) {
            byteBuffer.putInt((int) j10);
        }
    }

    @Override // org.mp4parser.support.a
    public long getContentSize() {
        return (this.sampleNumber.length * 4) + 8;
    }

    public long[] getSampleNumber() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_0, this, this));
        return this.sampleNumber;
    }

    public void setSampleNumber(long[] jArr) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_1, this, this, jArr));
        this.sampleNumber = jArr;
    }

    public String toString() {
        return C.k(this.sampleNumber.length, "]", AbstractC4307q.h(tm.a.b(ajc$tjp_2, this, this), "SyncSampleBox[entryCount="));
    }
}
