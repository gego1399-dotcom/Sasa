package org.mp4parser.boxes.iso14496.part15;

import java.nio.ByteBuffer;
import mi.AbstractC4307q;
import org.mp4parser.support.a;

/* loaded from: classes4.dex */
public class PriotityRangeBox extends a {
    public static final String TYPE = "svpr";
    private static /* synthetic */ sm.a ajc$tjp_0;
    private static /* synthetic */ sm.a ajc$tjp_1;
    private static /* synthetic */ sm.a ajc$tjp_2;
    private static /* synthetic */ sm.a ajc$tjp_3;
    private static /* synthetic */ sm.a ajc$tjp_4;
    private static /* synthetic */ sm.a ajc$tjp_5;
    private static /* synthetic */ sm.a ajc$tjp_6;
    private static /* synthetic */ sm.a ajc$tjp_7;
    int max_priorityId;
    int min_priorityId;
    int reserved1;
    int reserved2;

    static {
        ajc$preClinit();
    }

    public PriotityRangeBox() {
        super(TYPE);
        this.reserved1 = 0;
        this.reserved2 = 0;
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("PriotityRangeBox.java", PriotityRangeBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("getReserved1", "org.mp4parser.boxes.iso14496.part15.PriotityRangeBox", "", "", "", "int"));
        ajc$tjp_1 = aVar.e(aVar.d("setReserved1", "org.mp4parser.boxes.iso14496.part15.PriotityRangeBox", "int", "reserved1", "", "void"));
        ajc$tjp_2 = aVar.e(aVar.d("getMin_priorityId", "org.mp4parser.boxes.iso14496.part15.PriotityRangeBox", "", "", "", "int"));
        ajc$tjp_3 = aVar.e(aVar.d("setMin_priorityId", "org.mp4parser.boxes.iso14496.part15.PriotityRangeBox", "int", "min_priorityId", "", "void"));
        ajc$tjp_4 = aVar.e(aVar.d("getReserved2", "org.mp4parser.boxes.iso14496.part15.PriotityRangeBox", "", "", "", "int"));
        ajc$tjp_5 = aVar.e(aVar.d("setReserved2", "org.mp4parser.boxes.iso14496.part15.PriotityRangeBox", "int", "reserved2", "", "void"));
        ajc$tjp_6 = aVar.e(aVar.d("getMax_priorityId", "org.mp4parser.boxes.iso14496.part15.PriotityRangeBox", "", "", "", "int"));
        ajc$tjp_7 = aVar.e(aVar.d("setMax_priorityId", "org.mp4parser.boxes.iso14496.part15.PriotityRangeBox", "int", "max_priorityId", "", "void"));
    }

    @Override // org.mp4parser.support.a
    public void _parseDetails(ByteBuffer byteBuffer) {
        int z5 = zm.a.z(byteBuffer);
        this.reserved1 = (z5 & 192) >> 6;
        this.min_priorityId = z5 & 63;
        int a2 = zm.a.a(byteBuffer.get());
        this.reserved2 = (a2 & 192) >> 6;
        this.max_priorityId = a2 & 63;
    }

    @Override // org.mp4parser.support.a
    public void getContent(ByteBuffer byteBuffer) {
        zm.a.J((this.reserved1 << 6) + this.min_priorityId, byteBuffer);
        byteBuffer.put((byte) (((this.reserved2 << 6) + this.max_priorityId) & 255));
    }

    @Override // org.mp4parser.support.a
    public long getContentSize() {
        return 2L;
    }

    public int getMax_priorityId() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_6, this, this));
        return this.max_priorityId;
    }

    public int getMin_priorityId() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_2, this, this));
        return this.min_priorityId;
    }

    public int getReserved1() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_0, this, this));
        return this.reserved1;
    }

    public int getReserved2() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_4, this, this));
        return this.reserved2;
    }

    public void setMax_priorityId(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_7, this, this, new Integer(i10)));
        this.max_priorityId = i10;
    }

    public void setMin_priorityId(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_3, this, this, new Integer(i10)));
        this.min_priorityId = i10;
    }

    public void setReserved1(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_1, this, this, new Integer(i10)));
        this.reserved1 = i10;
    }

    public void setReserved2(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_5, this, this, new Integer(i10)));
        this.reserved2 = i10;
    }
}
