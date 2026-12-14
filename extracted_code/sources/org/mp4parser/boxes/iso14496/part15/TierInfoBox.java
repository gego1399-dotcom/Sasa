package org.mp4parser.boxes.iso14496.part15;

import java.nio.ByteBuffer;
import mi.AbstractC4307q;
import org.mp4parser.support.a;

/* loaded from: classes4.dex */
public class TierInfoBox extends a {
    public static final String TYPE = "tiri";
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
    int constantFrameRate;
    int discardable;
    int frameRate;
    int levelIndication;
    int profileIndication;
    int profile_compatibility;
    int reserved1;
    int reserved2;
    int tierID;
    int visualHeight;
    int visualWidth;

    static {
        ajc$preClinit();
    }

    public TierInfoBox() {
        super(TYPE);
        this.reserved1 = 0;
        this.reserved2 = 0;
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("TierInfoBox.java", TierInfoBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("getTierID", "org.mp4parser.boxes.iso14496.part15.TierInfoBox", "", "", "", "int"));
        ajc$tjp_1 = aVar.e(aVar.d("setTierID", "org.mp4parser.boxes.iso14496.part15.TierInfoBox", "int", "tierID", "", "void"));
        ajc$tjp_10 = aVar.e(aVar.d("getVisualWidth", "org.mp4parser.boxes.iso14496.part15.TierInfoBox", "", "", "", "int"));
        ajc$tjp_11 = aVar.e(aVar.d("setVisualWidth", "org.mp4parser.boxes.iso14496.part15.TierInfoBox", "int", "visualWidth", "", "void"));
        ajc$tjp_12 = aVar.e(aVar.d("getVisualHeight", "org.mp4parser.boxes.iso14496.part15.TierInfoBox", "", "", "", "int"));
        ajc$tjp_13 = aVar.e(aVar.d("setVisualHeight", "org.mp4parser.boxes.iso14496.part15.TierInfoBox", "int", "visualHeight", "", "void"));
        ajc$tjp_14 = aVar.e(aVar.d("getDiscardable", "org.mp4parser.boxes.iso14496.part15.TierInfoBox", "", "", "", "int"));
        ajc$tjp_15 = aVar.e(aVar.d("setDiscardable", "org.mp4parser.boxes.iso14496.part15.TierInfoBox", "int", "discardable", "", "void"));
        ajc$tjp_16 = aVar.e(aVar.d("getConstantFrameRate", "org.mp4parser.boxes.iso14496.part15.TierInfoBox", "", "", "", "int"));
        ajc$tjp_17 = aVar.e(aVar.d("setConstantFrameRate", "org.mp4parser.boxes.iso14496.part15.TierInfoBox", "int", "constantFrameRate", "", "void"));
        ajc$tjp_18 = aVar.e(aVar.d("getReserved2", "org.mp4parser.boxes.iso14496.part15.TierInfoBox", "", "", "", "int"));
        ajc$tjp_19 = aVar.e(aVar.d("setReserved2", "org.mp4parser.boxes.iso14496.part15.TierInfoBox", "int", "reserved2", "", "void"));
        ajc$tjp_2 = aVar.e(aVar.d("getProfileIndication", "org.mp4parser.boxes.iso14496.part15.TierInfoBox", "", "", "", "int"));
        ajc$tjp_20 = aVar.e(aVar.d("getFrameRate", "org.mp4parser.boxes.iso14496.part15.TierInfoBox", "", "", "", "int"));
        ajc$tjp_21 = aVar.e(aVar.d("setFrameRate", "org.mp4parser.boxes.iso14496.part15.TierInfoBox", "int", "frameRate", "", "void"));
        ajc$tjp_3 = aVar.e(aVar.d("setProfileIndication", "org.mp4parser.boxes.iso14496.part15.TierInfoBox", "int", "profileIndication", "", "void"));
        ajc$tjp_4 = aVar.e(aVar.d("getProfile_compatibility", "org.mp4parser.boxes.iso14496.part15.TierInfoBox", "", "", "", "int"));
        ajc$tjp_5 = aVar.e(aVar.d("setProfile_compatibility", "org.mp4parser.boxes.iso14496.part15.TierInfoBox", "int", "profile_compatibility", "", "void"));
        ajc$tjp_6 = aVar.e(aVar.d("getLevelIndication", "org.mp4parser.boxes.iso14496.part15.TierInfoBox", "", "", "", "int"));
        ajc$tjp_7 = aVar.e(aVar.d("setLevelIndication", "org.mp4parser.boxes.iso14496.part15.TierInfoBox", "int", "levelIndication", "", "void"));
        ajc$tjp_8 = aVar.e(aVar.d("getReserved1", "org.mp4parser.boxes.iso14496.part15.TierInfoBox", "", "", "", "int"));
        ajc$tjp_9 = aVar.e(aVar.d("setReserved1", "org.mp4parser.boxes.iso14496.part15.TierInfoBox", "int", "reserved1", "", "void"));
    }

    @Override // org.mp4parser.support.a
    public void _parseDetails(ByteBuffer byteBuffer) {
        this.tierID = zm.a.u(byteBuffer);
        this.profileIndication = zm.a.a(byteBuffer.get());
        this.profile_compatibility = zm.a.a(byteBuffer.get());
        this.levelIndication = zm.a.a(byteBuffer.get());
        this.reserved1 = zm.a.a(byteBuffer.get());
        this.visualWidth = zm.a.u(byteBuffer);
        this.visualHeight = zm.a.u(byteBuffer);
        int a2 = zm.a.a(byteBuffer.get());
        this.discardable = (a2 & 192) >> 6;
        this.constantFrameRate = (a2 & 48) >> 4;
        this.reserved2 = a2 & 15;
        this.frameRate = zm.a.u(byteBuffer);
    }

    public int getConstantFrameRate() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_16, this, this));
        return this.constantFrameRate;
    }

    @Override // org.mp4parser.support.a
    public void getContent(ByteBuffer byteBuffer) {
        zm.a.G(this.tierID, byteBuffer);
        byteBuffer.put((byte) (this.profileIndication & 255));
        byteBuffer.put((byte) (this.profile_compatibility & 255));
        byteBuffer.put((byte) (this.levelIndication & 255));
        byteBuffer.put((byte) (this.reserved1 & 255));
        zm.a.G(this.visualWidth, byteBuffer);
        zm.a.G(this.visualHeight, byteBuffer);
        byteBuffer.put((byte) (((this.discardable << 6) + (this.constantFrameRate << 4) + this.reserved2) & 255));
        zm.a.G(this.frameRate, byteBuffer);
    }

    @Override // org.mp4parser.support.a
    public long getContentSize() {
        return 13L;
    }

    public int getDiscardable() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_14, this, this));
        return this.discardable;
    }

    public int getFrameRate() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_20, this, this));
        return this.frameRate;
    }

    public int getLevelIndication() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_6, this, this));
        return this.levelIndication;
    }

    public int getProfileIndication() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_2, this, this));
        return this.profileIndication;
    }

    public int getProfile_compatibility() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_4, this, this));
        return this.profile_compatibility;
    }

    public int getReserved1() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_8, this, this));
        return this.reserved1;
    }

    public int getReserved2() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_18, this, this));
        return this.reserved2;
    }

    public int getTierID() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_0, this, this));
        return this.tierID;
    }

    public int getVisualHeight() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_12, this, this));
        return this.visualHeight;
    }

    public int getVisualWidth() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_10, this, this));
        return this.visualWidth;
    }

    public void setConstantFrameRate(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_17, this, this, new Integer(i10)));
        this.constantFrameRate = i10;
    }

    public void setDiscardable(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_15, this, this, new Integer(i10)));
        this.discardable = i10;
    }

    public void setFrameRate(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_21, this, this, new Integer(i10)));
        this.frameRate = i10;
    }

    public void setLevelIndication(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_7, this, this, new Integer(i10)));
        this.levelIndication = i10;
    }

    public void setProfileIndication(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_3, this, this, new Integer(i10)));
        this.profileIndication = i10;
    }

    public void setProfile_compatibility(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_5, this, this, new Integer(i10)));
        this.profile_compatibility = i10;
    }

    public void setReserved1(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_9, this, this, new Integer(i10)));
        this.reserved1 = i10;
    }

    public void setReserved2(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_19, this, this, new Integer(i10)));
        this.reserved2 = i10;
    }

    public void setTierID(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_1, this, this, new Integer(i10)));
        this.tierID = i10;
    }

    public void setVisualHeight(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_13, this, this, new Integer(i10)));
        this.visualHeight = i10;
    }

    public void setVisualWidth(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_11, this, this, new Integer(i10)));
        this.visualWidth = i10;
    }
}
