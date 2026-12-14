package org.mp4parser.boxes.microsoft;

import mi.AbstractC4307q;
import org.mp4parser.boxes.UserBox;
import org.mp4parser.boxes.iso23001.part7.AbstractSampleEncryptionBox;

/* loaded from: classes4.dex */
public class PiffSampleEncryptionBox extends AbstractSampleEncryptionBox {
    private static /* synthetic */ sm.a ajc$tjp_0;
    private static /* synthetic */ sm.a ajc$tjp_1;
    private static /* synthetic */ sm.a ajc$tjp_2;
    private static /* synthetic */ sm.a ajc$tjp_3;
    private static /* synthetic */ sm.a ajc$tjp_4;
    private static /* synthetic */ sm.a ajc$tjp_5;

    static {
        ajc$preClinit();
    }

    public PiffSampleEncryptionBox() {
        super(UserBox.TYPE);
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("PiffSampleEncryptionBox.java", PiffSampleEncryptionBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("getAlgorithmId", "org.mp4parser.boxes.microsoft.PiffSampleEncryptionBox", "", "", "", "int"));
        ajc$tjp_1 = aVar.e(aVar.d("setAlgorithmId", "org.mp4parser.boxes.microsoft.PiffSampleEncryptionBox", "int", "algorithmId", "", "void"));
        ajc$tjp_2 = aVar.e(aVar.d("getIvSize", "org.mp4parser.boxes.microsoft.PiffSampleEncryptionBox", "", "", "", "int"));
        ajc$tjp_3 = aVar.e(aVar.d("setIvSize", "org.mp4parser.boxes.microsoft.PiffSampleEncryptionBox", "int", "ivSize", "", "void"));
        ajc$tjp_4 = aVar.e(aVar.d("getKid", "org.mp4parser.boxes.microsoft.PiffSampleEncryptionBox", "", "", "", "[B"));
        ajc$tjp_5 = aVar.e(aVar.d("setKid", "org.mp4parser.boxes.microsoft.PiffSampleEncryptionBox", "[B", "kid", "", "void"));
    }

    public int getAlgorithmId() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_0, this, this));
        return this.algorithmId;
    }

    public int getIvSize() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_2, this, this));
        return this.ivSize;
    }

    public byte[] getKid() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_4, this, this));
        return this.kid;
    }

    @Override // org.mp4parser.support.a
    public byte[] getUserType() {
        return new byte[]{-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    }

    @Override // org.mp4parser.boxes.iso23001.part7.AbstractSampleEncryptionBox
    public boolean isOverrideTrackEncryptionBoxParameters() {
        return (getFlags() & 1) > 0;
    }

    public void setAlgorithmId(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_1, this, this, new Integer(i10)));
        this.algorithmId = i10;
    }

    public void setIvSize(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_3, this, this, new Integer(i10)));
        this.ivSize = i10;
    }

    public void setKid(byte[] bArr) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_5, this, this, bArr));
        this.kid = bArr;
    }

    public void setOverrideTrackEncryptionBoxParameters(boolean z5) {
        if (z5) {
            setFlags(getFlags() | 1);
        } else {
            setFlags(getFlags() & 16777214);
        }
    }
}
