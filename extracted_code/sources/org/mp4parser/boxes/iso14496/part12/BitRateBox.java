package org.mp4parser.boxes.iso14496.part12;

import com.adjust.sdk.Constants;
import java.nio.ByteBuffer;
import mi.AbstractC4307q;
import org.mp4parser.support.a;

/* loaded from: classes4.dex */
public final class BitRateBox extends a {
    public static final String TYPE = "btrt";
    private static /* synthetic */ sm.a ajc$tjp_0;
    private static /* synthetic */ sm.a ajc$tjp_1;
    private static /* synthetic */ sm.a ajc$tjp_2;
    private static /* synthetic */ sm.a ajc$tjp_3;
    private static /* synthetic */ sm.a ajc$tjp_4;
    private static /* synthetic */ sm.a ajc$tjp_5;
    private long avgBitrate;
    private long bufferSizeDb;
    private long maxBitrate;

    static {
        ajc$preClinit();
    }

    public BitRateBox() {
        super(TYPE);
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("BitRateBox.java", BitRateBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("getBufferSizeDb", "org.mp4parser.boxes.iso14496.part12.BitRateBox", "", "", "", Constants.LONG));
        ajc$tjp_1 = aVar.e(aVar.d("setBufferSizeDb", "org.mp4parser.boxes.iso14496.part12.BitRateBox", Constants.LONG, "bufferSizeDb", "", "void"));
        ajc$tjp_2 = aVar.e(aVar.d("getMaxBitrate", "org.mp4parser.boxes.iso14496.part12.BitRateBox", "", "", "", Constants.LONG));
        ajc$tjp_3 = aVar.e(aVar.d("setMaxBitrate", "org.mp4parser.boxes.iso14496.part12.BitRateBox", Constants.LONG, "maxBitrate", "", "void"));
        ajc$tjp_4 = aVar.e(aVar.d("getAvgBitrate", "org.mp4parser.boxes.iso14496.part12.BitRateBox", "", "", "", Constants.LONG));
        ajc$tjp_5 = aVar.e(aVar.d("setAvgBitrate", "org.mp4parser.boxes.iso14496.part12.BitRateBox", Constants.LONG, "avgBitrate", "", "void"));
    }

    @Override // org.mp4parser.support.a
    public void _parseDetails(ByteBuffer byteBuffer) {
        this.bufferSizeDb = zm.a.x(byteBuffer);
        this.maxBitrate = zm.a.x(byteBuffer);
        this.avgBitrate = zm.a.x(byteBuffer);
    }

    public long getAvgBitrate() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_4, this, this));
        return this.avgBitrate;
    }

    public long getBufferSizeDb() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_0, this, this));
        return this.bufferSizeDb;
    }

    @Override // org.mp4parser.support.a
    public void getContent(ByteBuffer byteBuffer) {
        byteBuffer.putInt((int) this.bufferSizeDb);
        byteBuffer.putInt((int) this.maxBitrate);
        byteBuffer.putInt((int) this.avgBitrate);
    }

    @Override // org.mp4parser.support.a
    public long getContentSize() {
        return 12L;
    }

    public long getMaxBitrate() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_2, this, this));
        return this.maxBitrate;
    }

    public void setAvgBitrate(long j10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_5, this, this, new Long(j10)));
        this.avgBitrate = j10;
    }

    public void setBufferSizeDb(long j10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_1, this, this, new Long(j10)));
        this.bufferSizeDb = j10;
    }

    public void setMaxBitrate(long j10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_3, this, this, new Long(j10)));
        this.maxBitrate = j10;
    }
}
