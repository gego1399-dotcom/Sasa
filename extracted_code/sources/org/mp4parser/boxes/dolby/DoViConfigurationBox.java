package org.mp4parser.boxes.dolby;

import com.adjust.sdk.Constants;
import java.nio.ByteBuffer;
import mi.AbstractC4307q;
import org.mp4parser.support.a;

/* loaded from: classes4.dex */
public class DoViConfigurationBox extends a {
    public static final String TYPE = "dvcC";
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
    private static /* synthetic */ sm.a ajc$tjp_22;
    private static /* synthetic */ sm.a ajc$tjp_23;
    private static /* synthetic */ sm.a ajc$tjp_3;
    private static /* synthetic */ sm.a ajc$tjp_4;
    private static /* synthetic */ sm.a ajc$tjp_5;
    private static /* synthetic */ sm.a ajc$tjp_6;
    private static /* synthetic */ sm.a ajc$tjp_7;
    private static /* synthetic */ sm.a ajc$tjp_8;
    private static /* synthetic */ sm.a ajc$tjp_9;
    private boolean blPresentFlag;
    private int dvLevel;
    private int dvProfile;
    private int dvVersionMajor;
    private int dvVersionMinor;
    private boolean elPresentFlag;
    private long reserved1;
    private long reserved2;
    private long reserved3;
    private long reserved4;
    private long reserved5;
    private boolean rpuPresentFlag;

    static {
        ajc$preClinit();
    }

    public DoViConfigurationBox() {
        super(TYPE);
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("DoViConfigurationBox.java", DoViConfigurationBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("getDvVersionMajor", "org.mp4parser.boxes.dolby.DoViConfigurationBox", "", "", "", "int"));
        ajc$tjp_1 = aVar.e(aVar.d("setDvVersionMajor", "org.mp4parser.boxes.dolby.DoViConfigurationBox", "int", "dvVersionMajor", "", "void"));
        ajc$tjp_10 = aVar.e(aVar.d("isElPresentFlag", "org.mp4parser.boxes.dolby.DoViConfigurationBox", "", "", "", "boolean"));
        ajc$tjp_11 = aVar.e(aVar.d("setElPresentFlag", "org.mp4parser.boxes.dolby.DoViConfigurationBox", "boolean", "elPresentFlag", "", "void"));
        ajc$tjp_12 = aVar.e(aVar.d("isBlPresentFlag", "org.mp4parser.boxes.dolby.DoViConfigurationBox", "", "", "", "boolean"));
        ajc$tjp_13 = aVar.e(aVar.d("setBlPresentFlag", "org.mp4parser.boxes.dolby.DoViConfigurationBox", "boolean", "blPresentFlag", "", "void"));
        ajc$tjp_14 = aVar.e(aVar.d("getReserved1", "org.mp4parser.boxes.dolby.DoViConfigurationBox", "", "", "", Constants.LONG));
        ajc$tjp_15 = aVar.e(aVar.d("setReserved1", "org.mp4parser.boxes.dolby.DoViConfigurationBox", Constants.LONG, "reserved1", "", "void"));
        ajc$tjp_16 = aVar.e(aVar.d("getReserved2", "org.mp4parser.boxes.dolby.DoViConfigurationBox", "", "", "", Constants.LONG));
        ajc$tjp_17 = aVar.e(aVar.d("setReserved2", "org.mp4parser.boxes.dolby.DoViConfigurationBox", Constants.LONG, "reserved2", "", "void"));
        ajc$tjp_18 = aVar.e(aVar.d("getReserved3", "org.mp4parser.boxes.dolby.DoViConfigurationBox", "", "", "", Constants.LONG));
        ajc$tjp_19 = aVar.e(aVar.d("setReserved3", "org.mp4parser.boxes.dolby.DoViConfigurationBox", Constants.LONG, "reserved3", "", "void"));
        ajc$tjp_2 = aVar.e(aVar.d("getDvVersionMinor", "org.mp4parser.boxes.dolby.DoViConfigurationBox", "", "", "", "int"));
        ajc$tjp_20 = aVar.e(aVar.d("getReserved4", "org.mp4parser.boxes.dolby.DoViConfigurationBox", "", "", "", Constants.LONG));
        ajc$tjp_21 = aVar.e(aVar.d("setReserved4", "org.mp4parser.boxes.dolby.DoViConfigurationBox", Constants.LONG, "reserved4", "", "void"));
        ajc$tjp_22 = aVar.e(aVar.d("getReserved5", "org.mp4parser.boxes.dolby.DoViConfigurationBox", "", "", "", Constants.LONG));
        ajc$tjp_23 = aVar.e(aVar.d("setReserved5", "org.mp4parser.boxes.dolby.DoViConfigurationBox", Constants.LONG, "reserved5", "", "void"));
        ajc$tjp_3 = aVar.e(aVar.d("setDvVersionMinor", "org.mp4parser.boxes.dolby.DoViConfigurationBox", "int", "dvVersionMinor", "", "void"));
        ajc$tjp_4 = aVar.e(aVar.d("getDvProfile", "org.mp4parser.boxes.dolby.DoViConfigurationBox", "", "", "", "int"));
        ajc$tjp_5 = aVar.e(aVar.d("setDvProfile", "org.mp4parser.boxes.dolby.DoViConfigurationBox", "int", "dvProfile", "", "void"));
        ajc$tjp_6 = aVar.e(aVar.d("getDvLevel", "org.mp4parser.boxes.dolby.DoViConfigurationBox", "", "", "", "int"));
        ajc$tjp_7 = aVar.e(aVar.d("setDvLevel", "org.mp4parser.boxes.dolby.DoViConfigurationBox", "int", "dvLevel", "", "void"));
        ajc$tjp_8 = aVar.e(aVar.d("isRpuPresentFlag", "org.mp4parser.boxes.dolby.DoViConfigurationBox", "", "", "", "boolean"));
        ajc$tjp_9 = aVar.e(aVar.d("setRpuPresentFlag", "org.mp4parser.boxes.dolby.DoViConfigurationBox", "boolean", "rpuPresentFlag", "", "void"));
    }

    @Override // org.mp4parser.support.a
    public void _parseDetails(ByteBuffer byteBuffer) {
        this.dvVersionMajor = zm.a.z(byteBuffer);
        this.dvVersionMinor = zm.a.a(byteBuffer.get());
        int u = zm.a.u(byteBuffer);
        this.dvProfile = (u >> 9) & 127;
        this.dvLevel = (u >> 3) & 63;
        this.rpuPresentFlag = (u & 4) > 0;
        this.elPresentFlag = (u & 2) > 0;
        this.blPresentFlag = (u & 1) > 0;
        this.reserved1 = zm.a.x(byteBuffer);
        this.reserved2 = zm.a.x(byteBuffer);
        this.reserved3 = zm.a.x(byteBuffer);
        this.reserved4 = zm.a.x(byteBuffer);
        this.reserved5 = zm.a.x(byteBuffer);
    }

    @Override // org.mp4parser.support.a
    public void getContent(ByteBuffer byteBuffer) {
        zm.a.J(this.dvVersionMajor, byteBuffer);
        byteBuffer.put((byte) (this.dvVersionMinor & 255));
        int i10 = this.dvProfile;
        zm.a.G(((i10 & 127) << 9) + ((i10 & 63) << 3) + (this.rpuPresentFlag ? 4 : 0) + (this.elPresentFlag ? 2 : 0) + (this.blPresentFlag ? 1 : 0), byteBuffer);
        byteBuffer.putInt((int) this.reserved1);
        byteBuffer.putInt((int) this.reserved2);
        byteBuffer.putInt((int) this.reserved3);
        byteBuffer.putInt((int) this.reserved4);
        byteBuffer.putInt((int) this.reserved5);
    }

    @Override // org.mp4parser.support.a
    public long getContentSize() {
        return 24L;
    }

    public int getDvLevel() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_6, this, this));
        return this.dvLevel;
    }

    public int getDvProfile() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_4, this, this));
        return this.dvProfile;
    }

    public int getDvVersionMajor() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_0, this, this));
        return this.dvVersionMajor;
    }

    public int getDvVersionMinor() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_2, this, this));
        return this.dvVersionMinor;
    }

    public long getReserved1() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_14, this, this));
        return this.reserved1;
    }

    public long getReserved2() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_16, this, this));
        return this.reserved2;
    }

    public long getReserved3() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_18, this, this));
        return this.reserved3;
    }

    public long getReserved4() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_20, this, this));
        return this.reserved4;
    }

    public long getReserved5() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_22, this, this));
        return this.reserved5;
    }

    public boolean isBlPresentFlag() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_12, this, this));
        return this.blPresentFlag;
    }

    public boolean isElPresentFlag() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_10, this, this));
        return this.elPresentFlag;
    }

    public boolean isRpuPresentFlag() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_8, this, this));
        return this.rpuPresentFlag;
    }

    public void setBlPresentFlag(boolean z5) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_13, this, this, new Boolean(z5)));
        this.blPresentFlag = z5;
    }

    public void setDvLevel(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_7, this, this, new Integer(i10)));
        this.dvLevel = i10;
    }

    public void setDvProfile(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_5, this, this, new Integer(i10)));
        this.dvProfile = i10;
    }

    public void setDvVersionMajor(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_1, this, this, new Integer(i10)));
        this.dvVersionMajor = i10;
    }

    public void setDvVersionMinor(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_3, this, this, new Integer(i10)));
        this.dvVersionMinor = i10;
    }

    public void setElPresentFlag(boolean z5) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_11, this, this, new Boolean(z5)));
        this.elPresentFlag = z5;
    }

    public void setReserved1(long j10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_15, this, this, new Long(j10)));
        this.reserved1 = j10;
    }

    public void setReserved2(long j10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_17, this, this, new Long(j10)));
        this.reserved2 = j10;
    }

    public void setReserved3(long j10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_19, this, this, new Long(j10)));
        this.reserved3 = j10;
    }

    public void setReserved4(long j10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_21, this, this, new Long(j10)));
        this.reserved4 = j10;
    }

    public void setReserved5(long j10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_23, this, this, new Long(j10)));
        this.reserved5 = j10;
    }

    public void setRpuPresentFlag(boolean z5) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_9, this, this, new Boolean(z5)));
        this.rpuPresentFlag = z5;
    }
}
