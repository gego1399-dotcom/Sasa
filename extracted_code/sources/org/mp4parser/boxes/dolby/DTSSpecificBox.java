package org.mp4parser.boxes.dolby;

import com.adjust.sdk.Constants;
import java.nio.ByteBuffer;
import mi.AbstractC4307q;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import org.mp4parser.boxes.iso14496.part1.objectdescriptors.BitReaderBuffer;
import org.mp4parser.boxes.iso14496.part1.objectdescriptors.BitWriterBuffer;
import org.mp4parser.support.a;

/* loaded from: classes4.dex */
public class DTSSpecificBox extends a {
    public static final String TYPE = "ddts";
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
    private static /* synthetic */ sm.a ajc$tjp_28;
    private static /* synthetic */ sm.a ajc$tjp_29;
    private static /* synthetic */ sm.a ajc$tjp_3;
    private static /* synthetic */ sm.a ajc$tjp_30;
    private static /* synthetic */ sm.a ajc$tjp_31;
    private static /* synthetic */ sm.a ajc$tjp_4;
    private static /* synthetic */ sm.a ajc$tjp_5;
    private static /* synthetic */ sm.a ajc$tjp_6;
    private static /* synthetic */ sm.a ajc$tjp_7;
    private static /* synthetic */ sm.a ajc$tjp_8;
    private static /* synthetic */ sm.a ajc$tjp_9;
    long DTSSamplingFrequency;
    int LBRDurationMod;
    long avgBitRate;
    int channelLayout;
    int coreLFEPresent;
    int coreLayout;
    int coreSize;
    int frameDuration;
    long maxBitRate;
    int multiAssetFlag;
    int pcmSampleDepth;
    int representationType;
    int reserved;
    int reservedBoxPresent;
    int stereoDownmix;
    int streamConstruction;

    static {
        ajc$preClinit();
    }

    public DTSSpecificBox() {
        super(TYPE);
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("DTSSpecificBox.java", DTSSpecificBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("getAvgBitRate", "org.mp4parser.boxes.dolby.DTSSpecificBox", "", "", "", Constants.LONG));
        ajc$tjp_1 = aVar.e(aVar.d("setAvgBitRate", "org.mp4parser.boxes.dolby.DTSSpecificBox", Constants.LONG, "avgBitRate", "", "void"));
        ajc$tjp_10 = aVar.e(aVar.d("getStreamConstruction", "org.mp4parser.boxes.dolby.DTSSpecificBox", "", "", "", "int"));
        ajc$tjp_11 = aVar.e(aVar.d("setStreamConstruction", "org.mp4parser.boxes.dolby.DTSSpecificBox", "int", "streamConstruction", "", "void"));
        ajc$tjp_12 = aVar.e(aVar.d("getCoreLFEPresent", "org.mp4parser.boxes.dolby.DTSSpecificBox", "", "", "", "int"));
        ajc$tjp_13 = aVar.e(aVar.d("setCoreLFEPresent", "org.mp4parser.boxes.dolby.DTSSpecificBox", "int", "coreLFEPresent", "", "void"));
        ajc$tjp_14 = aVar.e(aVar.d("getCoreLayout", "org.mp4parser.boxes.dolby.DTSSpecificBox", "", "", "", "int"));
        ajc$tjp_15 = aVar.e(aVar.d("setCoreLayout", "org.mp4parser.boxes.dolby.DTSSpecificBox", "int", "coreLayout", "", "void"));
        ajc$tjp_16 = aVar.e(aVar.d("getCoreSize", "org.mp4parser.boxes.dolby.DTSSpecificBox", "", "", "", "int"));
        ajc$tjp_17 = aVar.e(aVar.d("setCoreSize", "org.mp4parser.boxes.dolby.DTSSpecificBox", "int", "coreSize", "", "void"));
        ajc$tjp_18 = aVar.e(aVar.d("getStereoDownmix", "org.mp4parser.boxes.dolby.DTSSpecificBox", "", "", "", "int"));
        ajc$tjp_19 = aVar.e(aVar.d("setStereoDownmix", "org.mp4parser.boxes.dolby.DTSSpecificBox", "int", "stereoDownmix", "", "void"));
        ajc$tjp_2 = aVar.e(aVar.d("getDTSSamplingFrequency", "org.mp4parser.boxes.dolby.DTSSpecificBox", "", "", "", Constants.LONG));
        ajc$tjp_20 = aVar.e(aVar.d("getRepresentationType", "org.mp4parser.boxes.dolby.DTSSpecificBox", "", "", "", "int"));
        ajc$tjp_21 = aVar.e(aVar.d("setRepresentationType", "org.mp4parser.boxes.dolby.DTSSpecificBox", "int", "representationType", "", "void"));
        ajc$tjp_22 = aVar.e(aVar.d("getChannelLayout", "org.mp4parser.boxes.dolby.DTSSpecificBox", "", "", "", "int"));
        ajc$tjp_23 = aVar.e(aVar.d("setChannelLayout", "org.mp4parser.boxes.dolby.DTSSpecificBox", "int", "channelLayout", "", "void"));
        ajc$tjp_24 = aVar.e(aVar.d("getMultiAssetFlag", "org.mp4parser.boxes.dolby.DTSSpecificBox", "", "", "", "int"));
        ajc$tjp_25 = aVar.e(aVar.d("setMultiAssetFlag", "org.mp4parser.boxes.dolby.DTSSpecificBox", "int", "multiAssetFlag", "", "void"));
        ajc$tjp_26 = aVar.e(aVar.d("getLBRDurationMod", "org.mp4parser.boxes.dolby.DTSSpecificBox", "", "", "", "int"));
        ajc$tjp_27 = aVar.e(aVar.d("setLBRDurationMod", "org.mp4parser.boxes.dolby.DTSSpecificBox", "int", "LBRDurationMod", "", "void"));
        ajc$tjp_28 = aVar.e(aVar.d("getReserved", "org.mp4parser.boxes.dolby.DTSSpecificBox", "", "", "", "int"));
        ajc$tjp_29 = aVar.e(aVar.d("setReserved", "org.mp4parser.boxes.dolby.DTSSpecificBox", "int", "reserved", "", "void"));
        ajc$tjp_3 = aVar.e(aVar.d("setDTSSamplingFrequency", "org.mp4parser.boxes.dolby.DTSSpecificBox", Constants.LONG, "DTSSamplingFrequency", "", "void"));
        ajc$tjp_30 = aVar.e(aVar.d("getReservedBoxPresent", "org.mp4parser.boxes.dolby.DTSSpecificBox", "", "", "", "int"));
        ajc$tjp_31 = aVar.e(aVar.d("setReservedBoxPresent", "org.mp4parser.boxes.dolby.DTSSpecificBox", "int", "reservedBoxPresent", "", "void"));
        ajc$tjp_4 = aVar.e(aVar.d("getMaxBitRate", "org.mp4parser.boxes.dolby.DTSSpecificBox", "", "", "", Constants.LONG));
        ajc$tjp_5 = aVar.e(aVar.d("setMaxBitRate", "org.mp4parser.boxes.dolby.DTSSpecificBox", Constants.LONG, "maxBitRate", "", "void"));
        ajc$tjp_6 = aVar.e(aVar.d("getPcmSampleDepth", "org.mp4parser.boxes.dolby.DTSSpecificBox", "", "", "", "int"));
        ajc$tjp_7 = aVar.e(aVar.d("setPcmSampleDepth", "org.mp4parser.boxes.dolby.DTSSpecificBox", "int", "pcmSampleDepth", "", "void"));
        ajc$tjp_8 = aVar.e(aVar.d("getFrameDuration", "org.mp4parser.boxes.dolby.DTSSpecificBox", "", "", "", "int"));
        ajc$tjp_9 = aVar.e(aVar.d("setFrameDuration", "org.mp4parser.boxes.dolby.DTSSpecificBox", "int", "frameDuration", "", "void"));
    }

    @Override // org.mp4parser.support.a
    public void _parseDetails(ByteBuffer byteBuffer) {
        this.DTSSamplingFrequency = zm.a.x(byteBuffer);
        this.maxBitRate = zm.a.x(byteBuffer);
        this.avgBitRate = zm.a.x(byteBuffer);
        this.pcmSampleDepth = zm.a.a(byteBuffer.get());
        BitReaderBuffer bitReaderBuffer = new BitReaderBuffer(byteBuffer);
        this.frameDuration = bitReaderBuffer.readBits(2);
        this.streamConstruction = bitReaderBuffer.readBits(5);
        this.coreLFEPresent = bitReaderBuffer.readBits(1);
        this.coreLayout = bitReaderBuffer.readBits(6);
        this.coreSize = bitReaderBuffer.readBits(14);
        this.stereoDownmix = bitReaderBuffer.readBits(1);
        this.representationType = bitReaderBuffer.readBits(3);
        this.channelLayout = bitReaderBuffer.readBits(16);
        this.multiAssetFlag = bitReaderBuffer.readBits(1);
        this.LBRDurationMod = bitReaderBuffer.readBits(1);
        this.reservedBoxPresent = bitReaderBuffer.readBits(1);
        this.reserved = bitReaderBuffer.readBits(5);
    }

    public long getAvgBitRate() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_0, this, this));
        return this.avgBitRate;
    }

    public int getChannelLayout() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_22, this, this));
        return this.channelLayout;
    }

    @Override // org.mp4parser.support.a
    public void getContent(ByteBuffer byteBuffer) {
        byteBuffer.putInt((int) this.DTSSamplingFrequency);
        byteBuffer.putInt((int) this.maxBitRate);
        byteBuffer.putInt((int) this.avgBitRate);
        byteBuffer.put((byte) (this.pcmSampleDepth & 255));
        BitWriterBuffer bitWriterBuffer = new BitWriterBuffer(byteBuffer);
        bitWriterBuffer.writeBits(this.frameDuration, 2);
        bitWriterBuffer.writeBits(this.streamConstruction, 5);
        bitWriterBuffer.writeBits(this.coreLFEPresent, 1);
        bitWriterBuffer.writeBits(this.coreLayout, 6);
        bitWriterBuffer.writeBits(this.coreSize, 14);
        bitWriterBuffer.writeBits(this.stereoDownmix, 1);
        bitWriterBuffer.writeBits(this.representationType, 3);
        bitWriterBuffer.writeBits(this.channelLayout, 16);
        bitWriterBuffer.writeBits(this.multiAssetFlag, 1);
        bitWriterBuffer.writeBits(this.LBRDurationMod, 1);
        bitWriterBuffer.writeBits(this.reservedBoxPresent, 1);
        bitWriterBuffer.writeBits(this.reserved, 5);
    }

    @Override // org.mp4parser.support.a
    public long getContentSize() {
        return 20L;
    }

    public int getCoreLFEPresent() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_12, this, this));
        return this.coreLFEPresent;
    }

    public int getCoreLayout() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_14, this, this));
        return this.coreLayout;
    }

    public int getCoreSize() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_16, this, this));
        return this.coreSize;
    }

    public long getDTSSamplingFrequency() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_2, this, this));
        return this.DTSSamplingFrequency;
    }

    public int[] getDashAudioChannelConfiguration() {
        int i10;
        int channelLayout = getChannelLayout();
        int i11 = 1;
        if ((channelLayout & 1) == 1) {
            i10 = 4;
        } else {
            i11 = 0;
            i10 = 0;
        }
        if ((channelLayout & 2) == 2) {
            i11 += 2;
            i10 |= 3;
        }
        if ((channelLayout & 4) == 4) {
            i11 += 2;
            i10 |= 48;
        }
        if ((channelLayout & 8) == 8) {
            i11++;
            i10 |= 8;
        }
        if ((channelLayout & 16) == 16) {
            i11++;
            i10 |= 256;
        }
        if ((channelLayout & 32) == 32) {
            i11 += 2;
            i10 |= 20480;
        }
        if ((channelLayout & 64) == 64) {
            i11 += 2;
            i10 |= 48;
        }
        if ((channelLayout & 128) == 128) {
            i11++;
            i10 |= JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        }
        if ((channelLayout & 256) == 256) {
            i11++;
            i10 |= 2048;
        }
        if ((channelLayout & 512) == 512) {
            i11 += 2;
            i10 |= 192;
        }
        if ((channelLayout & 1024) == 1024) {
            i11 += 2;
            i10 |= 1536;
        }
        if ((channelLayout & 2048) == 2048) {
            i11 += 2;
            i10 |= 48;
        }
        if ((channelLayout & 4096) == 4096) {
            i11++;
            i10 |= 8;
        }
        if ((channelLayout & JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE) == 8192) {
            i11 += 2;
            i10 |= 48;
        }
        if ((channelLayout & 16384) == 16384) {
            i11++;
            i10 |= 65536;
        }
        if ((channelLayout & 32768) == 32768) {
            i11 += 2;
            i10 |= 163840;
        }
        if ((channelLayout & 65536) == 65536) {
            i11++;
        }
        if ((channelLayout & 131072) == 131072) {
            i11 += 2;
        }
        return new int[]{i11, i10};
    }

    public int getFrameDuration() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_8, this, this));
        return this.frameDuration;
    }

    public int getLBRDurationMod() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_26, this, this));
        return this.LBRDurationMod;
    }

    public long getMaxBitRate() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_4, this, this));
        return this.maxBitRate;
    }

    public int getMultiAssetFlag() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_24, this, this));
        return this.multiAssetFlag;
    }

    public int getPcmSampleDepth() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_6, this, this));
        return this.pcmSampleDepth;
    }

    public int getRepresentationType() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_20, this, this));
        return this.representationType;
    }

    public int getReserved() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_28, this, this));
        return this.reserved;
    }

    public int getReservedBoxPresent() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_30, this, this));
        return this.reservedBoxPresent;
    }

    public int getStereoDownmix() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_18, this, this));
        return this.stereoDownmix;
    }

    public int getStreamConstruction() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_10, this, this));
        return this.streamConstruction;
    }

    public void setAvgBitRate(long j10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_1, this, this, new Long(j10)));
        this.avgBitRate = j10;
    }

    public void setChannelLayout(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_23, this, this, new Integer(i10)));
        this.channelLayout = i10;
    }

    public void setCoreLFEPresent(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_13, this, this, new Integer(i10)));
        this.coreLFEPresent = i10;
    }

    public void setCoreLayout(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_15, this, this, new Integer(i10)));
        this.coreLayout = i10;
    }

    public void setCoreSize(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_17, this, this, new Integer(i10)));
        this.coreSize = i10;
    }

    public void setDTSSamplingFrequency(long j10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_3, this, this, new Long(j10)));
        this.DTSSamplingFrequency = j10;
    }

    public void setFrameDuration(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_9, this, this, new Integer(i10)));
        this.frameDuration = i10;
    }

    public void setLBRDurationMod(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_27, this, this, new Integer(i10)));
        this.LBRDurationMod = i10;
    }

    public void setMaxBitRate(long j10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_5, this, this, new Long(j10)));
        this.maxBitRate = j10;
    }

    public void setMultiAssetFlag(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_25, this, this, new Integer(i10)));
        this.multiAssetFlag = i10;
    }

    public void setPcmSampleDepth(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_7, this, this, new Integer(i10)));
        this.pcmSampleDepth = i10;
    }

    public void setRepresentationType(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_21, this, this, new Integer(i10)));
        this.representationType = i10;
    }

    public void setReserved(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_29, this, this, new Integer(i10)));
        this.reserved = i10;
    }

    public void setReservedBoxPresent(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_31, this, this, new Integer(i10)));
        this.reservedBoxPresent = i10;
    }

    public void setStereoDownmix(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_19, this, this, new Integer(i10)));
        this.stereoDownmix = i10;
    }

    public void setStreamConstruction(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_11, this, this, new Integer(i10)));
        this.streamConstruction = i10;
    }
}
