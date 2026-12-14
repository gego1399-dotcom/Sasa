package org.mp4parser.boxes.iso14496.part15;

import com.adjust.sdk.Constants;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
import mi.AbstractC4307q;
import org.mp4parser.support.a;

/* loaded from: classes4.dex */
public final class AvcConfigurationBox extends a {
    public static final String TYPE = "avcC";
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
    private static /* synthetic */ sm.a ajc$tjp_24;
    private static /* synthetic */ sm.a ajc$tjp_25;
    private static /* synthetic */ sm.a ajc$tjp_26;
    private static /* synthetic */ sm.a ajc$tjp_27;
    private static /* synthetic */ sm.a ajc$tjp_3;
    private static /* synthetic */ sm.a ajc$tjp_4;
    private static /* synthetic */ sm.a ajc$tjp_5;
    private static /* synthetic */ sm.a ajc$tjp_6;
    private static /* synthetic */ sm.a ajc$tjp_7;
    private static /* synthetic */ sm.a ajc$tjp_8;
    private static /* synthetic */ sm.a ajc$tjp_9;
    public AvcDecoderConfigurationRecord avcDecoderConfigurationRecord;

    static {
        ajc$preClinit();
    }

    public AvcConfigurationBox() {
        super(TYPE);
        this.avcDecoderConfigurationRecord = new AvcDecoderConfigurationRecord();
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("AvcConfigurationBox.java", AvcConfigurationBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("getConfigurationVersion", "org.mp4parser.boxes.iso14496.part15.AvcConfigurationBox", "", "", "", "int"));
        ajc$tjp_1 = aVar.e(aVar.d("setConfigurationVersion", "org.mp4parser.boxes.iso14496.part15.AvcConfigurationBox", "int", "configurationVersion", "", "void"));
        ajc$tjp_10 = aVar.e(aVar.d("getSequenceParameterSets", "org.mp4parser.boxes.iso14496.part15.AvcConfigurationBox", "", "", "", "java.util.List"));
        ajc$tjp_11 = aVar.e(aVar.d("setSequenceParameterSets", "org.mp4parser.boxes.iso14496.part15.AvcConfigurationBox", "java.util.List", "sequenceParameterSets", "", "void"));
        ajc$tjp_12 = aVar.e(aVar.d("getPictureParameterSets", "org.mp4parser.boxes.iso14496.part15.AvcConfigurationBox", "", "", "", "java.util.List"));
        ajc$tjp_13 = aVar.e(aVar.d("setPictureParameterSets", "org.mp4parser.boxes.iso14496.part15.AvcConfigurationBox", "java.util.List", "pictureParameterSets", "", "void"));
        ajc$tjp_14 = aVar.e(aVar.d("getChromaFormat", "org.mp4parser.boxes.iso14496.part15.AvcConfigurationBox", "", "", "", "int"));
        ajc$tjp_15 = aVar.e(aVar.d("setChromaFormat", "org.mp4parser.boxes.iso14496.part15.AvcConfigurationBox", "int", "chromaFormat", "", "void"));
        ajc$tjp_16 = aVar.e(aVar.d("getBitDepthLumaMinus8", "org.mp4parser.boxes.iso14496.part15.AvcConfigurationBox", "", "", "", "int"));
        ajc$tjp_17 = aVar.e(aVar.d("setBitDepthLumaMinus8", "org.mp4parser.boxes.iso14496.part15.AvcConfigurationBox", "int", "bitDepthLumaMinus8", "", "void"));
        ajc$tjp_18 = aVar.e(aVar.d("getBitDepthChromaMinus8", "org.mp4parser.boxes.iso14496.part15.AvcConfigurationBox", "", "", "", "int"));
        ajc$tjp_19 = aVar.e(aVar.d("setBitDepthChromaMinus8", "org.mp4parser.boxes.iso14496.part15.AvcConfigurationBox", "int", "bitDepthChromaMinus8", "", "void"));
        ajc$tjp_2 = aVar.e(aVar.d("getAvcProfileIndication", "org.mp4parser.boxes.iso14496.part15.AvcConfigurationBox", "", "", "", "int"));
        ajc$tjp_20 = aVar.e(aVar.d("getSequenceParameterSetExts", "org.mp4parser.boxes.iso14496.part15.AvcConfigurationBox", "", "", "", "java.util.List"));
        ajc$tjp_21 = aVar.e(aVar.d("setSequenceParameterSetExts", "org.mp4parser.boxes.iso14496.part15.AvcConfigurationBox", "java.util.List", "sequenceParameterSetExts", "", "void"));
        ajc$tjp_22 = aVar.e(aVar.d("hasExts", "org.mp4parser.boxes.iso14496.part15.AvcConfigurationBox", "", "", "", "boolean"));
        ajc$tjp_23 = aVar.e(aVar.d("setHasExts", "org.mp4parser.boxes.iso14496.part15.AvcConfigurationBox", "boolean", "hasExts", "", "void"));
        ajc$tjp_24 = aVar.e(aVar.d("getContentSize", "org.mp4parser.boxes.iso14496.part15.AvcConfigurationBox", "", "", "", Constants.LONG));
        ajc$tjp_25 = aVar.e(aVar.d("getContent", "org.mp4parser.boxes.iso14496.part15.AvcConfigurationBox", "java.nio.ByteBuffer", "byteBuffer", "", "void"));
        ajc$tjp_26 = aVar.e(aVar.d("getavcDecoderConfigurationRecord", "org.mp4parser.boxes.iso14496.part15.AvcConfigurationBox", "", "", "", "org.mp4parser.boxes.iso14496.part15.AvcDecoderConfigurationRecord"));
        ajc$tjp_27 = aVar.e(aVar.d("toString", "org.mp4parser.boxes.iso14496.part15.AvcConfigurationBox", "", "", "", "java.lang.String"));
        ajc$tjp_3 = aVar.e(aVar.d("setAvcProfileIndication", "org.mp4parser.boxes.iso14496.part15.AvcConfigurationBox", "int", "avcProfileIndication", "", "void"));
        ajc$tjp_4 = aVar.e(aVar.d("getProfileCompatibility", "org.mp4parser.boxes.iso14496.part15.AvcConfigurationBox", "", "", "", "int"));
        ajc$tjp_5 = aVar.e(aVar.d("setProfileCompatibility", "org.mp4parser.boxes.iso14496.part15.AvcConfigurationBox", "int", "profileCompatibility", "", "void"));
        ajc$tjp_6 = aVar.e(aVar.d("getAvcLevelIndication", "org.mp4parser.boxes.iso14496.part15.AvcConfigurationBox", "", "", "", "int"));
        ajc$tjp_7 = aVar.e(aVar.d("setAvcLevelIndication", "org.mp4parser.boxes.iso14496.part15.AvcConfigurationBox", "int", "avcLevelIndication", "", "void"));
        ajc$tjp_8 = aVar.e(aVar.d("getLengthSizeMinusOne", "org.mp4parser.boxes.iso14496.part15.AvcConfigurationBox", "", "", "", "int"));
        ajc$tjp_9 = aVar.e(aVar.d("setLengthSizeMinusOne", "org.mp4parser.boxes.iso14496.part15.AvcConfigurationBox", "int", "lengthSizeMinusOne", "", "void"));
    }

    @Override // org.mp4parser.support.a
    public void _parseDetails(ByteBuffer byteBuffer) {
        this.avcDecoderConfigurationRecord = new AvcDecoderConfigurationRecord(byteBuffer);
    }

    public int getAvcLevelIndication() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_6, this, this));
        return this.avcDecoderConfigurationRecord.avcLevelIndication;
    }

    public int getAvcProfileIndication() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_2, this, this));
        return this.avcDecoderConfigurationRecord.avcProfileIndication;
    }

    public int getBitDepthChromaMinus8() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_18, this, this));
        return this.avcDecoderConfigurationRecord.bitDepthChromaMinus8;
    }

    public int getBitDepthLumaMinus8() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_16, this, this));
        return this.avcDecoderConfigurationRecord.bitDepthLumaMinus8;
    }

    public int getChromaFormat() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_14, this, this));
        return this.avcDecoderConfigurationRecord.chromaFormat;
    }

    public int getConfigurationVersion() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_0, this, this));
        return this.avcDecoderConfigurationRecord.configurationVersion;
    }

    @Override // org.mp4parser.support.a
    public void getContent(ByteBuffer byteBuffer) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_25, this, this, byteBuffer));
        this.avcDecoderConfigurationRecord.getContent(byteBuffer);
    }

    @Override // org.mp4parser.support.a
    public long getContentSize() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_24, this, this));
        return this.avcDecoderConfigurationRecord.getContentSize();
    }

    public int getLengthSizeMinusOne() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_8, this, this));
        return this.avcDecoderConfigurationRecord.lengthSizeMinusOne;
    }

    public List<ByteBuffer> getPictureParameterSets() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_12, this, this));
        return Collections.unmodifiableList(this.avcDecoderConfigurationRecord.pictureParameterSets);
    }

    public int getProfileCompatibility() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_4, this, this));
        return this.avcDecoderConfigurationRecord.profileCompatibility;
    }

    public List<ByteBuffer> getSequenceParameterSetExts() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_20, this, this));
        return this.avcDecoderConfigurationRecord.sequenceParameterSetExts;
    }

    public List<ByteBuffer> getSequenceParameterSets() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_10, this, this));
        return Collections.unmodifiableList(this.avcDecoderConfigurationRecord.sequenceParameterSets);
    }

    public AvcDecoderConfigurationRecord getavcDecoderConfigurationRecord() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_26, this, this));
        return this.avcDecoderConfigurationRecord;
    }

    public boolean hasExts() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_22, this, this));
        return this.avcDecoderConfigurationRecord.hasExts;
    }

    public void setAvcLevelIndication(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_7, this, this, new Integer(i10)));
        this.avcDecoderConfigurationRecord.avcLevelIndication = i10;
    }

    public void setAvcProfileIndication(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_3, this, this, new Integer(i10)));
        this.avcDecoderConfigurationRecord.avcProfileIndication = i10;
    }

    public void setBitDepthChromaMinus8(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_19, this, this, new Integer(i10)));
        this.avcDecoderConfigurationRecord.bitDepthChromaMinus8 = i10;
    }

    public void setBitDepthLumaMinus8(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_17, this, this, new Integer(i10)));
        this.avcDecoderConfigurationRecord.bitDepthLumaMinus8 = i10;
    }

    public void setChromaFormat(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_15, this, this, new Integer(i10)));
        this.avcDecoderConfigurationRecord.chromaFormat = i10;
    }

    public void setConfigurationVersion(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_1, this, this, new Integer(i10)));
        this.avcDecoderConfigurationRecord.configurationVersion = i10;
    }

    public void setHasExts(boolean z5) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_23, this, this, new Boolean(z5)));
        this.avcDecoderConfigurationRecord.hasExts = z5;
    }

    public void setLengthSizeMinusOne(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_9, this, this, new Integer(i10)));
        this.avcDecoderConfigurationRecord.lengthSizeMinusOne = i10;
    }

    public void setPictureParameterSets(List<ByteBuffer> list) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_13, this, this, list));
        this.avcDecoderConfigurationRecord.pictureParameterSets = list;
    }

    public void setProfileCompatibility(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_5, this, this, new Integer(i10)));
        this.avcDecoderConfigurationRecord.profileCompatibility = i10;
    }

    public void setSequenceParameterSetExts(List<ByteBuffer> list) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_21, this, this, list));
        this.avcDecoderConfigurationRecord.sequenceParameterSetExts = list;
    }

    public void setSequenceParameterSets(List<ByteBuffer> list) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_11, this, this, list));
        this.avcDecoderConfigurationRecord.sequenceParameterSets = list;
    }

    public String toString() {
        StringBuilder h6 = AbstractC4307q.h(tm.a.b(ajc$tjp_27, this, this), "AvcConfigurationBox{avcDecoderConfigurationRecord=");
        h6.append(this.avcDecoderConfigurationRecord);
        h6.append('}');
        return h6.toString();
    }
}
