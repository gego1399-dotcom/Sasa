package org.mp4parser.boxes.dolby;

import j0.f;
import java.nio.ByteBuffer;
import mi.AbstractC4307q;
import org.mp4parser.boxes.iso14496.part1.objectdescriptors.BitReaderBuffer;
import org.mp4parser.boxes.iso14496.part1.objectdescriptors.BitWriterBuffer;
import org.mp4parser.support.a;

/* loaded from: classes4.dex */
public class AC3SpecificBox extends a {
    public static final String TYPE = "dac3";
    private static /* synthetic */ sm.a ajc$tjp_0;
    private static /* synthetic */ sm.a ajc$tjp_1;
    private static /* synthetic */ sm.a ajc$tjp_10;
    private static /* synthetic */ sm.a ajc$tjp_11;
    private static /* synthetic */ sm.a ajc$tjp_12;
    private static /* synthetic */ sm.a ajc$tjp_13;
    private static /* synthetic */ sm.a ajc$tjp_14;
    private static /* synthetic */ sm.a ajc$tjp_2;
    private static /* synthetic */ sm.a ajc$tjp_3;
    private static /* synthetic */ sm.a ajc$tjp_4;
    private static /* synthetic */ sm.a ajc$tjp_5;
    private static /* synthetic */ sm.a ajc$tjp_6;
    private static /* synthetic */ sm.a ajc$tjp_7;
    private static /* synthetic */ sm.a ajc$tjp_8;
    private static /* synthetic */ sm.a ajc$tjp_9;
    int acmod;
    int bitRateCode;
    int bsid;
    int bsmod;
    int fscod;
    int lfeon;
    int reserved;

    static {
        ajc$preClinit();
    }

    public AC3SpecificBox() {
        super(TYPE);
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("AC3SpecificBox.java", AC3SpecificBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("getFscod", "org.mp4parser.boxes.dolby.AC3SpecificBox", "", "", "", "int"));
        ajc$tjp_1 = aVar.e(aVar.d("setFscod", "org.mp4parser.boxes.dolby.AC3SpecificBox", "int", "fscod", "", "void"));
        ajc$tjp_10 = aVar.e(aVar.d("getBitRateCode", "org.mp4parser.boxes.dolby.AC3SpecificBox", "", "", "", "int"));
        ajc$tjp_11 = aVar.e(aVar.d("setBitRateCode", "org.mp4parser.boxes.dolby.AC3SpecificBox", "int", "bitRateCode", "", "void"));
        ajc$tjp_12 = aVar.e(aVar.d("getReserved", "org.mp4parser.boxes.dolby.AC3SpecificBox", "", "", "", "int"));
        ajc$tjp_13 = aVar.e(aVar.d("setReserved", "org.mp4parser.boxes.dolby.AC3SpecificBox", "int", "reserved", "", "void"));
        ajc$tjp_14 = aVar.e(aVar.d("toString", "org.mp4parser.boxes.dolby.AC3SpecificBox", "", "", "", "java.lang.String"));
        ajc$tjp_2 = aVar.e(aVar.d("getBsid", "org.mp4parser.boxes.dolby.AC3SpecificBox", "", "", "", "int"));
        ajc$tjp_3 = aVar.e(aVar.d("setBsid", "org.mp4parser.boxes.dolby.AC3SpecificBox", "int", "bsid", "", "void"));
        ajc$tjp_4 = aVar.e(aVar.d("getBsmod", "org.mp4parser.boxes.dolby.AC3SpecificBox", "", "", "", "int"));
        ajc$tjp_5 = aVar.e(aVar.d("setBsmod", "org.mp4parser.boxes.dolby.AC3SpecificBox", "int", "bsmod", "", "void"));
        ajc$tjp_6 = aVar.e(aVar.d("getAcmod", "org.mp4parser.boxes.dolby.AC3SpecificBox", "", "", "", "int"));
        ajc$tjp_7 = aVar.e(aVar.d("setAcmod", "org.mp4parser.boxes.dolby.AC3SpecificBox", "int", "acmod", "", "void"));
        ajc$tjp_8 = aVar.e(aVar.d("getLfeon", "org.mp4parser.boxes.dolby.AC3SpecificBox", "", "", "", "int"));
        ajc$tjp_9 = aVar.e(aVar.d("setLfeon", "org.mp4parser.boxes.dolby.AC3SpecificBox", "int", "lfeon", "", "void"));
    }

    @Override // org.mp4parser.support.a
    public void _parseDetails(ByteBuffer byteBuffer) {
        BitReaderBuffer bitReaderBuffer = new BitReaderBuffer(byteBuffer);
        this.fscod = bitReaderBuffer.readBits(2);
        this.bsid = bitReaderBuffer.readBits(5);
        this.bsmod = bitReaderBuffer.readBits(3);
        this.acmod = bitReaderBuffer.readBits(3);
        this.lfeon = bitReaderBuffer.readBits(1);
        this.bitRateCode = bitReaderBuffer.readBits(5);
        this.reserved = bitReaderBuffer.readBits(5);
    }

    public int getAcmod() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_6, this, this));
        return this.acmod;
    }

    public int getBitRateCode() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_10, this, this));
        return this.bitRateCode;
    }

    public int getBsid() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_2, this, this));
        return this.bsid;
    }

    public int getBsmod() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_4, this, this));
        return this.bsmod;
    }

    @Override // org.mp4parser.support.a
    public void getContent(ByteBuffer byteBuffer) {
        BitWriterBuffer bitWriterBuffer = new BitWriterBuffer(byteBuffer);
        bitWriterBuffer.writeBits(this.fscod, 2);
        bitWriterBuffer.writeBits(this.bsid, 5);
        bitWriterBuffer.writeBits(this.bsmod, 3);
        bitWriterBuffer.writeBits(this.acmod, 3);
        bitWriterBuffer.writeBits(this.lfeon, 1);
        bitWriterBuffer.writeBits(this.bitRateCode, 5);
        bitWriterBuffer.writeBits(this.reserved, 5);
    }

    @Override // org.mp4parser.support.a
    public long getContentSize() {
        return 3L;
    }

    public int getFscod() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_0, this, this));
        return this.fscod;
    }

    public int getLfeon() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_8, this, this));
        return this.lfeon;
    }

    public int getReserved() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_12, this, this));
        return this.reserved;
    }

    public void setAcmod(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_7, this, this, new Integer(i10)));
        this.acmod = i10;
    }

    public void setBitRateCode(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_11, this, this, new Integer(i10)));
        this.bitRateCode = i10;
    }

    public void setBsid(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_3, this, this, new Integer(i10)));
        this.bsid = i10;
    }

    public void setBsmod(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_5, this, this, new Integer(i10)));
        this.bsmod = i10;
    }

    public void setFscod(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_1, this, this, new Integer(i10)));
        this.fscod = i10;
    }

    public void setLfeon(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_9, this, this, new Integer(i10)));
        this.lfeon = i10;
    }

    public void setReserved(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_13, this, this, new Integer(i10)));
        this.reserved = i10;
    }

    public String toString() {
        StringBuilder h6 = AbstractC4307q.h(tm.a.b(ajc$tjp_14, this, this), "AC3SpecificBox{fscod=");
        h6.append(this.fscod);
        h6.append(", bsid=");
        h6.append(this.bsid);
        h6.append(", bsmod=");
        h6.append(this.bsmod);
        h6.append(", acmod=");
        h6.append(this.acmod);
        h6.append(", lfeon=");
        h6.append(this.lfeon);
        h6.append(", bitRateCode=");
        h6.append(this.bitRateCode);
        h6.append(", reserved=");
        return f.j(h6, this.reserved, '}');
    }
}
