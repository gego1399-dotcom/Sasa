package org.mp4parser.boxes.oma;

import java.nio.ByteBuffer;
import mi.AbstractC4307q;
import org.mp4parser.support.c;
import sm.a;

/* loaded from: classes4.dex */
public final class OmaDrmAccessUnitFormatBox extends c {
    public static final String TYPE = "odaf";
    private static /* synthetic */ a ajc$tjp_0;
    private static /* synthetic */ a ajc$tjp_1;
    private static /* synthetic */ a ajc$tjp_2;
    private static /* synthetic */ a ajc$tjp_3;
    private static /* synthetic */ a ajc$tjp_4;
    private static /* synthetic */ a ajc$tjp_5;
    private byte allBits;
    private int initVectorLength;
    private int keyIndicatorLength;
    private boolean selectiveEncryption;

    static {
        ajc$preClinit();
    }

    public OmaDrmAccessUnitFormatBox() {
        super(TYPE);
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("OmaDrmAccessUnitFormatBox.java", OmaDrmAccessUnitFormatBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("isSelectiveEncryption", "org.mp4parser.boxes.oma.OmaDrmAccessUnitFormatBox", "", "", "", "boolean"));
        ajc$tjp_1 = aVar.e(aVar.d("getKeyIndicatorLength", "org.mp4parser.boxes.oma.OmaDrmAccessUnitFormatBox", "", "", "", "int"));
        ajc$tjp_2 = aVar.e(aVar.d("setKeyIndicatorLength", "org.mp4parser.boxes.oma.OmaDrmAccessUnitFormatBox", "int", "keyIndicatorLength", "", "void"));
        ajc$tjp_3 = aVar.e(aVar.d("getInitVectorLength", "org.mp4parser.boxes.oma.OmaDrmAccessUnitFormatBox", "", "", "", "int"));
        ajc$tjp_4 = aVar.e(aVar.d("setInitVectorLength", "org.mp4parser.boxes.oma.OmaDrmAccessUnitFormatBox", "int", "initVectorLength", "", "void"));
        ajc$tjp_5 = aVar.e(aVar.d("setAllBits", "org.mp4parser.boxes.oma.OmaDrmAccessUnitFormatBox", "byte", "allBits", "", "void"));
    }

    @Override // org.mp4parser.support.a
    public void _parseDetails(ByteBuffer byteBuffer) {
        parseVersionAndFlags(byteBuffer);
        byte z5 = (byte) zm.a.z(byteBuffer);
        this.allBits = z5;
        this.selectiveEncryption = (z5 & 128) == 128;
        this.keyIndicatorLength = zm.a.a(byteBuffer.get());
        this.initVectorLength = zm.a.a(byteBuffer.get());
    }

    @Override // org.mp4parser.support.a
    public void getContent(ByteBuffer byteBuffer) {
        writeVersionAndFlags(byteBuffer);
        zm.a.J(this.allBits, byteBuffer);
        byteBuffer.put((byte) (this.keyIndicatorLength & 255));
        byteBuffer.put((byte) (this.initVectorLength & 255));
    }

    @Override // org.mp4parser.support.a
    public long getContentSize() {
        return 7L;
    }

    public int getInitVectorLength() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_3, this, this));
        return this.initVectorLength;
    }

    public int getKeyIndicatorLength() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_1, this, this));
        return this.keyIndicatorLength;
    }

    public boolean isSelectiveEncryption() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_0, this, this));
        return this.selectiveEncryption;
    }

    public void setAllBits(byte b7) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_5, this, this, new Byte(b7)));
        this.allBits = b7;
        this.selectiveEncryption = (b7 & 128) == 128;
    }

    public void setInitVectorLength(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_4, this, this, new Integer(i10)));
        this.initVectorLength = i10;
    }

    public void setKeyIndicatorLength(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_2, this, this, new Integer(i10)));
        this.keyIndicatorLength = i10;
    }
}
