package org.mp4parser.boxes.dolby;

import java.nio.ByteBuffer;
import mi.AbstractC4307q;
import org.mp4parser.boxes.iso14496.part1.objectdescriptors.BitReaderBuffer;
import org.mp4parser.boxes.iso14496.part1.objectdescriptors.BitWriterBuffer;
import org.mp4parser.support.a;

/* loaded from: classes4.dex */
public class MLPSpecificBox extends a {
    public static final String TYPE = "dmlp";
    private static /* synthetic */ sm.a ajc$tjp_0;
    private static /* synthetic */ sm.a ajc$tjp_1;
    private static /* synthetic */ sm.a ajc$tjp_2;
    private static /* synthetic */ sm.a ajc$tjp_3;
    private static /* synthetic */ sm.a ajc$tjp_4;
    private static /* synthetic */ sm.a ajc$tjp_5;
    private static /* synthetic */ sm.a ajc$tjp_6;
    private static /* synthetic */ sm.a ajc$tjp_7;
    int format_info;
    int peak_data_rate;
    int reserved;
    int reserved2;

    static {
        ajc$preClinit();
    }

    public MLPSpecificBox() {
        super(TYPE);
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("MLPSpecificBox.java", MLPSpecificBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("getFormat_info", "org.mp4parser.boxes.dolby.MLPSpecificBox", "", "", "", "int"));
        ajc$tjp_1 = aVar.e(aVar.d("setFormat_info", "org.mp4parser.boxes.dolby.MLPSpecificBox", "int", "format_info", "", "void"));
        ajc$tjp_2 = aVar.e(aVar.d("getPeak_data_rate", "org.mp4parser.boxes.dolby.MLPSpecificBox", "", "", "", "int"));
        ajc$tjp_3 = aVar.e(aVar.d("setPeak_data_rate", "org.mp4parser.boxes.dolby.MLPSpecificBox", "int", "peak_data_rate", "", "void"));
        ajc$tjp_4 = aVar.e(aVar.d("getReserved", "org.mp4parser.boxes.dolby.MLPSpecificBox", "", "", "", "int"));
        ajc$tjp_5 = aVar.e(aVar.d("setReserved", "org.mp4parser.boxes.dolby.MLPSpecificBox", "int", "reserved", "", "void"));
        ajc$tjp_6 = aVar.e(aVar.d("getReserved2", "org.mp4parser.boxes.dolby.MLPSpecificBox", "", "", "", "int"));
        ajc$tjp_7 = aVar.e(aVar.d("setReserved2", "org.mp4parser.boxes.dolby.MLPSpecificBox", "int", "reserved2", "", "void"));
    }

    @Override // org.mp4parser.support.a
    public void _parseDetails(ByteBuffer byteBuffer) {
        BitReaderBuffer bitReaderBuffer = new BitReaderBuffer(byteBuffer);
        this.format_info = bitReaderBuffer.readBits(32);
        this.peak_data_rate = bitReaderBuffer.readBits(15);
        this.reserved = bitReaderBuffer.readBits(1);
        this.reserved2 = bitReaderBuffer.readBits(32);
    }

    @Override // org.mp4parser.support.a
    public void getContent(ByteBuffer byteBuffer) {
        BitWriterBuffer bitWriterBuffer = new BitWriterBuffer(byteBuffer);
        bitWriterBuffer.writeBits(this.format_info, 32);
        bitWriterBuffer.writeBits(this.peak_data_rate, 15);
        bitWriterBuffer.writeBits(this.reserved, 1);
        bitWriterBuffer.writeBits(this.reserved2, 32);
    }

    @Override // org.mp4parser.support.a
    public long getContentSize() {
        return 10L;
    }

    public int getFormat_info() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_0, this, this));
        return this.format_info;
    }

    public int getPeak_data_rate() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_2, this, this));
        return this.peak_data_rate;
    }

    public int getReserved() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_4, this, this));
        return this.reserved;
    }

    public int getReserved2() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_6, this, this));
        return this.reserved2;
    }

    public void setFormat_info(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_1, this, this, new Integer(i10)));
        this.format_info = i10;
    }

    public void setPeak_data_rate(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_3, this, this, new Integer(i10)));
        this.peak_data_rate = i10;
    }

    public void setReserved(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_5, this, this, new Integer(i10)));
        this.reserved = i10;
    }

    public void setReserved2(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_7, this, this, new Integer(i10)));
        this.reserved2 = i10;
    }
}
