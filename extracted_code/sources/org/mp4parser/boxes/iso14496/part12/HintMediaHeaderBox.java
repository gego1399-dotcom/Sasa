package org.mp4parser.boxes.iso14496.part12;

import Rh.C;
import com.adjust.sdk.Constants;
import java.nio.ByteBuffer;
import mi.AbstractC4307q;
import sm.a;

/* loaded from: classes4.dex */
public class HintMediaHeaderBox extends AbstractMediaHeaderBox {
    public static final String TYPE = "hmhd";
    private static /* synthetic */ a ajc$tjp_0;
    private static /* synthetic */ a ajc$tjp_1;
    private static /* synthetic */ a ajc$tjp_2;
    private static /* synthetic */ a ajc$tjp_3;
    private static /* synthetic */ a ajc$tjp_4;
    private long avgBitrate;
    private int avgPduSize;
    private long maxBitrate;
    private int maxPduSize;

    static {
        ajc$preClinit();
    }

    public HintMediaHeaderBox() {
        super(TYPE);
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("HintMediaHeaderBox.java", HintMediaHeaderBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("getMaxPduSize", "org.mp4parser.boxes.iso14496.part12.HintMediaHeaderBox", "", "", "", "int"));
        ajc$tjp_1 = aVar.e(aVar.d("getAvgPduSize", "org.mp4parser.boxes.iso14496.part12.HintMediaHeaderBox", "", "", "", "int"));
        ajc$tjp_2 = aVar.e(aVar.d("getMaxBitrate", "org.mp4parser.boxes.iso14496.part12.HintMediaHeaderBox", "", "", "", Constants.LONG));
        ajc$tjp_3 = aVar.e(aVar.d("getAvgBitrate", "org.mp4parser.boxes.iso14496.part12.HintMediaHeaderBox", "", "", "", Constants.LONG));
        ajc$tjp_4 = aVar.e(aVar.d("toString", "org.mp4parser.boxes.iso14496.part12.HintMediaHeaderBox", "", "", "", "java.lang.String"));
    }

    @Override // org.mp4parser.support.a
    public void _parseDetails(ByteBuffer byteBuffer) {
        parseVersionAndFlags(byteBuffer);
        this.maxPduSize = zm.a.u(byteBuffer);
        this.avgPduSize = zm.a.u(byteBuffer);
        this.maxBitrate = zm.a.x(byteBuffer);
        this.avgBitrate = zm.a.x(byteBuffer);
        zm.a.x(byteBuffer);
    }

    public long getAvgBitrate() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_3, this, this));
        return this.avgBitrate;
    }

    public int getAvgPduSize() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_1, this, this));
        return this.avgPduSize;
    }

    @Override // org.mp4parser.support.a
    public void getContent(ByteBuffer byteBuffer) {
        writeVersionAndFlags(byteBuffer);
        zm.a.G(this.maxPduSize, byteBuffer);
        zm.a.G(this.avgPduSize, byteBuffer);
        byteBuffer.putInt((int) this.maxBitrate);
        byteBuffer.putInt((int) this.avgBitrate);
        byteBuffer.putInt((int) 0);
    }

    @Override // org.mp4parser.support.a
    public long getContentSize() {
        return 20L;
    }

    public long getMaxBitrate() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_2, this, this));
        return this.maxBitrate;
    }

    public int getMaxPduSize() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_0, this, this));
        return this.maxPduSize;
    }

    public String toString() {
        StringBuilder h6 = AbstractC4307q.h(tm.a.b(ajc$tjp_4, this, this), "HintMediaHeaderBox{maxPduSize=");
        h6.append(this.maxPduSize);
        h6.append(", avgPduSize=");
        h6.append(this.avgPduSize);
        h6.append(", maxBitrate=");
        h6.append(this.maxBitrate);
        h6.append(", avgBitrate=");
        return C.r(h6, this.avgBitrate, '}');
    }
}
