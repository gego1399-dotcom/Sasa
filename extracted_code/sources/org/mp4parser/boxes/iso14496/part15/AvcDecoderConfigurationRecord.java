package org.mp4parser.boxes.iso14496.part15;

import j0.f;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.mp4parser.boxes.iso14496.part1.objectdescriptors.BitReaderBuffer;
import org.mp4parser.boxes.iso14496.part1.objectdescriptors.BitWriterBuffer;
import zm.a;

/* loaded from: classes4.dex */
public class AvcDecoderConfigurationRecord {
    public int avcLevelIndication;
    public int avcProfileIndication;
    public int bitDepthChromaMinus8;
    public int bitDepthChromaMinus8PaddingBits;
    public int bitDepthLumaMinus8;
    public int bitDepthLumaMinus8PaddingBits;
    public int chromaFormat;
    public int chromaFormatPaddingBits;
    public int configurationVersion;
    public boolean hasExts;
    public int lengthSizeMinusOne;
    public int lengthSizeMinusOnePaddingBits;
    public int numberOfSequenceParameterSetsPaddingBits;
    public List<ByteBuffer> pictureParameterSets;
    public int profileCompatibility;
    public List<ByteBuffer> sequenceParameterSetExts;
    public List<ByteBuffer> sequenceParameterSets;

    public AvcDecoderConfigurationRecord() {
        this.sequenceParameterSets = new ArrayList();
        this.pictureParameterSets = new ArrayList();
        this.hasExts = true;
        this.chromaFormat = 1;
        this.bitDepthLumaMinus8 = 0;
        this.bitDepthChromaMinus8 = 0;
        this.sequenceParameterSetExts = new ArrayList();
        this.lengthSizeMinusOnePaddingBits = 63;
        this.numberOfSequenceParameterSetsPaddingBits = 7;
        this.chromaFormatPaddingBits = 31;
        this.bitDepthLumaMinus8PaddingBits = 31;
        this.bitDepthChromaMinus8PaddingBits = 31;
    }

    public void getContent(ByteBuffer byteBuffer) {
        a.J(this.configurationVersion, byteBuffer);
        byteBuffer.put((byte) (this.avcProfileIndication & 255));
        byteBuffer.put((byte) (this.profileCompatibility & 255));
        byteBuffer.put((byte) (this.avcLevelIndication & 255));
        BitWriterBuffer bitWriterBuffer = new BitWriterBuffer(byteBuffer);
        bitWriterBuffer.writeBits(this.lengthSizeMinusOnePaddingBits, 6);
        bitWriterBuffer.writeBits(this.lengthSizeMinusOne, 2);
        bitWriterBuffer.writeBits(this.numberOfSequenceParameterSetsPaddingBits, 3);
        bitWriterBuffer.writeBits(this.pictureParameterSets.size(), 5);
        for (ByteBuffer byteBuffer2 : this.sequenceParameterSets) {
            a.G(byteBuffer2.limit(), byteBuffer);
            byteBuffer.put((ByteBuffer) byteBuffer2.rewind());
        }
        byteBuffer.put((byte) (this.pictureParameterSets.size() & 255));
        for (ByteBuffer byteBuffer3 : this.pictureParameterSets) {
            a.G(byteBuffer3.limit(), byteBuffer);
            byteBuffer.put((ByteBuffer) byteBuffer3.rewind());
        }
        if (this.hasExts) {
            int i10 = this.avcProfileIndication;
            if (i10 == 100 || i10 == 110 || i10 == 122 || i10 == 144) {
                BitWriterBuffer bitWriterBuffer2 = new BitWriterBuffer(byteBuffer);
                bitWriterBuffer2.writeBits(this.chromaFormatPaddingBits, 6);
                bitWriterBuffer2.writeBits(this.chromaFormat, 2);
                bitWriterBuffer2.writeBits(this.bitDepthLumaMinus8PaddingBits, 5);
                bitWriterBuffer2.writeBits(this.bitDepthLumaMinus8, 3);
                bitWriterBuffer2.writeBits(this.bitDepthChromaMinus8PaddingBits, 5);
                bitWriterBuffer2.writeBits(this.bitDepthChromaMinus8, 3);
                for (ByteBuffer byteBuffer4 : this.sequenceParameterSetExts) {
                    a.G(byteBuffer4.limit(), byteBuffer);
                    byteBuffer.put((ByteBuffer) byteBuffer4.reset());
                }
            }
        }
    }

    public long getContentSize() {
        int i10;
        long j10 = 6;
        while (this.sequenceParameterSets.iterator().hasNext()) {
            j10 = j10 + 2 + r0.next().limit();
        }
        long j11 = j10 + 1;
        while (this.pictureParameterSets.iterator().hasNext()) {
            j11 = j11 + 2 + r3.next().limit();
        }
        if (!this.hasExts || ((i10 = this.avcProfileIndication) != 100 && i10 != 110 && i10 != 122 && i10 != 144)) {
            return j11;
        }
        long j12 = j11 + 4;
        while (this.sequenceParameterSetExts.iterator().hasNext()) {
            j12 = j12 + 2 + r0.next().limit();
        }
        return j12;
    }

    public List<String> getPictureParameterSetsAsStrings() {
        ArrayList arrayList = new ArrayList(this.pictureParameterSets.size());
        Iterator<ByteBuffer> it = this.pictureParameterSets.iterator();
        while (it.hasNext()) {
            arrayList.add(a.j(it.next()));
        }
        return arrayList;
    }

    public List<String> getSequenceParameterSetExtsAsStrings() {
        ArrayList arrayList = new ArrayList(this.sequenceParameterSetExts.size());
        Iterator<ByteBuffer> it = this.sequenceParameterSetExts.iterator();
        while (it.hasNext()) {
            arrayList.add(a.j(it.next()));
        }
        return arrayList;
    }

    public List<String> getSequenceParameterSetsAsStrings() {
        ArrayList arrayList = new ArrayList(this.sequenceParameterSets.size());
        Iterator<ByteBuffer> it = this.sequenceParameterSets.iterator();
        while (it.hasNext()) {
            arrayList.add(a.j(it.next()));
        }
        return arrayList;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("AvcDecoderConfigurationRecord{configurationVersion=");
        sb2.append(this.configurationVersion);
        sb2.append(", avcProfileIndication=");
        sb2.append(this.avcProfileIndication);
        sb2.append(", profileCompatibility=");
        sb2.append(this.profileCompatibility);
        sb2.append(", avcLevelIndication=");
        sb2.append(this.avcLevelIndication);
        sb2.append(", lengthSizeMinusOne=");
        sb2.append(this.lengthSizeMinusOne);
        sb2.append(", hasExts=");
        sb2.append(this.hasExts);
        sb2.append(", chromaFormat=");
        sb2.append(this.chromaFormat);
        sb2.append(", bitDepthLumaMinus8=");
        sb2.append(this.bitDepthLumaMinus8);
        sb2.append(", bitDepthChromaMinus8=");
        sb2.append(this.bitDepthChromaMinus8);
        sb2.append(", lengthSizeMinusOnePaddingBits=");
        sb2.append(this.lengthSizeMinusOnePaddingBits);
        sb2.append(", numberOfSequenceParameterSetsPaddingBits=");
        sb2.append(this.numberOfSequenceParameterSetsPaddingBits);
        sb2.append(", chromaFormatPaddingBits=");
        sb2.append(this.chromaFormatPaddingBits);
        sb2.append(", bitDepthLumaMinus8PaddingBits=");
        sb2.append(this.bitDepthLumaMinus8PaddingBits);
        sb2.append(", bitDepthChromaMinus8PaddingBits=");
        return f.j(sb2, this.bitDepthChromaMinus8PaddingBits, '}');
    }

    public AvcDecoderConfigurationRecord(ByteBuffer byteBuffer) {
        int i10;
        this.sequenceParameterSets = new ArrayList();
        this.pictureParameterSets = new ArrayList();
        this.hasExts = true;
        this.chromaFormat = 1;
        this.bitDepthLumaMinus8 = 0;
        this.bitDepthChromaMinus8 = 0;
        this.sequenceParameterSetExts = new ArrayList();
        this.lengthSizeMinusOnePaddingBits = 63;
        this.numberOfSequenceParameterSetsPaddingBits = 7;
        this.chromaFormatPaddingBits = 31;
        this.bitDepthLumaMinus8PaddingBits = 31;
        this.bitDepthChromaMinus8PaddingBits = 31;
        this.configurationVersion = a.z(byteBuffer);
        this.avcProfileIndication = a.a(byteBuffer.get());
        this.profileCompatibility = a.a(byteBuffer.get());
        this.avcLevelIndication = a.a(byteBuffer.get());
        BitReaderBuffer bitReaderBuffer = new BitReaderBuffer(byteBuffer);
        this.lengthSizeMinusOnePaddingBits = bitReaderBuffer.readBits(6);
        this.lengthSizeMinusOne = bitReaderBuffer.readBits(2);
        this.numberOfSequenceParameterSetsPaddingBits = bitReaderBuffer.readBits(3);
        int readBits = bitReaderBuffer.readBits(5);
        for (int i11 = 0; i11 < readBits; i11++) {
            byte[] bArr = new byte[a.u(byteBuffer)];
            byteBuffer.get(bArr);
            this.sequenceParameterSets.add(ByteBuffer.wrap(bArr));
        }
        long a2 = a.a(byteBuffer.get());
        for (int i12 = 0; i12 < a2; i12++) {
            byte[] bArr2 = new byte[a.u(byteBuffer)];
            byteBuffer.get(bArr2);
            this.pictureParameterSets.add(ByteBuffer.wrap(bArr2));
        }
        if (byteBuffer.remaining() < 4) {
            this.hasExts = false;
        }
        if (this.hasExts && ((i10 = this.avcProfileIndication) == 100 || i10 == 110 || i10 == 122 || i10 == 144)) {
            BitReaderBuffer bitReaderBuffer2 = new BitReaderBuffer(byteBuffer);
            this.chromaFormatPaddingBits = bitReaderBuffer2.readBits(6);
            this.chromaFormat = bitReaderBuffer2.readBits(2);
            this.bitDepthLumaMinus8PaddingBits = bitReaderBuffer2.readBits(5);
            this.bitDepthLumaMinus8 = bitReaderBuffer2.readBits(3);
            this.bitDepthChromaMinus8PaddingBits = bitReaderBuffer2.readBits(5);
            this.bitDepthChromaMinus8 = bitReaderBuffer2.readBits(3);
            long a10 = a.a(byteBuffer.get());
            for (int i13 = 0; i13 < a10; i13++) {
                byte[] bArr3 = new byte[a.u(byteBuffer)];
                byteBuffer.get(bArr3);
                this.sequenceParameterSetExts.add(ByteBuffer.wrap(bArr3));
            }
            return;
        }
        this.chromaFormat = -1;
        this.bitDepthLumaMinus8 = -1;
        this.bitDepthChromaMinus8 = -1;
    }
}
