package org.mp4parser.boxes.iso14496.part12;

import A.B;
import de.C2959j;
import java.nio.ByteBuffer;
import mi.AbstractC4307q;
import org.mp4parser.support.c;
import org.mp4parser.support.e;
import rm.f;
import sm.a;

/* loaded from: classes4.dex */
public class SampleAuxiliaryInformationSizesBox extends c {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final String TYPE = "saiz";
    private static /* synthetic */ a ajc$tjp_0;
    private static /* synthetic */ a ajc$tjp_1;
    private static /* synthetic */ a ajc$tjp_10;
    private static /* synthetic */ a ajc$tjp_11;
    private static /* synthetic */ a ajc$tjp_2;
    private static /* synthetic */ a ajc$tjp_3;
    private static /* synthetic */ a ajc$tjp_4;
    private static /* synthetic */ a ajc$tjp_5;
    private static /* synthetic */ a ajc$tjp_6;
    private static /* synthetic */ a ajc$tjp_7;
    private static /* synthetic */ a ajc$tjp_8;
    private static /* synthetic */ a ajc$tjp_9;
    private String auxInfoType;
    private String auxInfoTypeParameter;
    private short defaultSampleInfoSize;
    private int sampleCount;
    private short[] sampleInfoSizes;

    static {
        ajc$preClinit();
    }

    public SampleAuxiliaryInformationSizesBox() {
        super(TYPE);
        this.sampleInfoSizes = new short[0];
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("SampleAuxiliaryInformationSizesBox.java", SampleAuxiliaryInformationSizesBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("getSize", "org.mp4parser.boxes.iso14496.part12.SampleAuxiliaryInformationSizesBox", "int", "index", "", "short"));
        ajc$tjp_1 = aVar.e(aVar.d("getAuxInfoType", "org.mp4parser.boxes.iso14496.part12.SampleAuxiliaryInformationSizesBox", "", "", "", "java.lang.String"));
        ajc$tjp_10 = aVar.e(aVar.d("setSampleCount", "org.mp4parser.boxes.iso14496.part12.SampleAuxiliaryInformationSizesBox", "int", "sampleCount", "", "void"));
        ajc$tjp_11 = aVar.e(aVar.d("toString", "org.mp4parser.boxes.iso14496.part12.SampleAuxiliaryInformationSizesBox", "", "", "", "java.lang.String"));
        ajc$tjp_2 = aVar.e(aVar.d("setAuxInfoType", "org.mp4parser.boxes.iso14496.part12.SampleAuxiliaryInformationSizesBox", "java.lang.String", "auxInfoType", "", "void"));
        ajc$tjp_3 = aVar.e(aVar.d("getAuxInfoTypeParameter", "org.mp4parser.boxes.iso14496.part12.SampleAuxiliaryInformationSizesBox", "", "", "", "java.lang.String"));
        ajc$tjp_4 = aVar.e(aVar.d("setAuxInfoTypeParameter", "org.mp4parser.boxes.iso14496.part12.SampleAuxiliaryInformationSizesBox", "java.lang.String", "auxInfoTypeParameter", "", "void"));
        ajc$tjp_5 = aVar.e(aVar.d("getDefaultSampleInfoSize", "org.mp4parser.boxes.iso14496.part12.SampleAuxiliaryInformationSizesBox", "", "", "", "int"));
        ajc$tjp_6 = aVar.e(aVar.d("setDefaultSampleInfoSize", "org.mp4parser.boxes.iso14496.part12.SampleAuxiliaryInformationSizesBox", "int", "defaultSampleInfoSize", "", "void"));
        ajc$tjp_7 = aVar.e(aVar.d("getSampleInfoSizes", "org.mp4parser.boxes.iso14496.part12.SampleAuxiliaryInformationSizesBox", "", "", "", "[S"));
        ajc$tjp_8 = aVar.e(aVar.d("setSampleInfoSizes", "org.mp4parser.boxes.iso14496.part12.SampleAuxiliaryInformationSizesBox", "[S", "sampleInfoSizes", "", "void"));
        ajc$tjp_9 = aVar.e(aVar.d("getSampleCount", "org.mp4parser.boxes.iso14496.part12.SampleAuxiliaryInformationSizesBox", "", "", "", "int"));
    }

    @Override // org.mp4parser.support.a
    public void _parseDetails(ByteBuffer byteBuffer) {
        parseVersionAndFlags(byteBuffer);
        if ((getFlags() & 1) == 1) {
            this.auxInfoType = zm.a.n(byteBuffer);
            this.auxInfoTypeParameter = zm.a.n(byteBuffer);
        }
        this.defaultSampleInfoSize = (short) zm.a.z(byteBuffer);
        int l10 = zm.a.l(zm.a.x(byteBuffer));
        this.sampleCount = l10;
        if (this.defaultSampleInfoSize == 0) {
            this.sampleInfoSizes = new short[l10];
            for (int i10 = 0; i10 < this.sampleCount; i10++) {
                this.sampleInfoSizes[i10] = (short) zm.a.a(byteBuffer.get());
            }
        }
    }

    public String getAuxInfoType() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_1, this, this));
        return this.auxInfoType;
    }

    public String getAuxInfoTypeParameter() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_3, this, this));
        return this.auxInfoTypeParameter;
    }

    @Override // org.mp4parser.support.a
    public void getContent(ByteBuffer byteBuffer) {
        writeVersionAndFlags(byteBuffer);
        if ((getFlags() & 1) == 1) {
            byteBuffer.put(f.b(this.auxInfoType));
            byteBuffer.put(f.b(this.auxInfoTypeParameter));
        }
        zm.a.J(this.defaultSampleInfoSize, byteBuffer);
        if (this.defaultSampleInfoSize != 0) {
            byteBuffer.putInt(this.sampleCount);
            return;
        }
        byteBuffer.putInt(this.sampleInfoSizes.length);
        for (short s6 : this.sampleInfoSizes) {
            byteBuffer.put((byte) (s6 & 255));
        }
    }

    @Override // org.mp4parser.support.a
    public long getContentSize() {
        return ((getFlags() & 1) == 1 ? 12 : 4) + 5 + (this.defaultSampleInfoSize == 0 ? this.sampleInfoSizes.length : 0);
    }

    public int getDefaultSampleInfoSize() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_5, this, this));
        return this.defaultSampleInfoSize;
    }

    public int getSampleCount() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_9, this, this));
        return this.sampleCount;
    }

    public short[] getSampleInfoSizes() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_7, this, this));
        short[] sArr = this.sampleInfoSizes;
        short[] sArr2 = new short[sArr.length];
        System.arraycopy(sArr, 0, sArr2, 0, sArr.length);
        return sArr2;
    }

    public short getSize(int i10) {
        C2959j c2 = tm.a.c(ajc$tjp_0, this, this, new Integer(i10));
        e.a().getClass();
        e.b(c2);
        return getDefaultSampleInfoSize() == 0 ? this.sampleInfoSizes[i10] : this.defaultSampleInfoSize;
    }

    public void setAuxInfoType(String str) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_2, this, this, str));
        this.auxInfoType = str;
    }

    public void setAuxInfoTypeParameter(String str) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_4, this, this, str));
        this.auxInfoTypeParameter = str;
    }

    public void setDefaultSampleInfoSize(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_6, this, this, new Integer(i10)));
        this.defaultSampleInfoSize = (short) i10;
    }

    public void setSampleCount(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_10, this, this, new Integer(i10)));
        this.sampleCount = i10;
    }

    public void setSampleInfoSizes(short[] sArr) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_8, this, this, sArr));
        short[] sArr2 = new short[sArr.length];
        this.sampleInfoSizes = sArr2;
        System.arraycopy(sArr, 0, sArr2, 0, sArr.length);
    }

    public String toString() {
        StringBuilder h6 = AbstractC4307q.h(tm.a.b(ajc$tjp_11, this, this), "SampleAuxiliaryInformationSizesBox{defaultSampleInfoSize=");
        h6.append((int) this.defaultSampleInfoSize);
        h6.append(", sampleCount=");
        h6.append(this.sampleCount);
        h6.append(", auxInfoType='");
        h6.append(this.auxInfoType);
        h6.append("', auxInfoTypeParameter='");
        return B.q(h6, this.auxInfoTypeParameter, "'}");
    }
}
