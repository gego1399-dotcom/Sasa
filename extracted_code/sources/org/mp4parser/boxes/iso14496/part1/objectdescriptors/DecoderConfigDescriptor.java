package org.mp4parser.boxes.iso14496.part1.objectdescriptors;

import Am.b;
import Am.d;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import zm.a;

@Descriptor(tags = {4})
/* loaded from: classes4.dex */
public class DecoderConfigDescriptor extends BaseDescriptor {
    private static final b LOG = d.b(DecoderConfigDescriptor.class);
    AudioSpecificConfig audioSpecificInfo;
    long avgBitRate;
    int bufferSizeDB;
    byte[] configDescriptorDeadBytes;
    DecoderSpecificInfo decoderSpecificInfo;
    long maxBitRate;
    int objectTypeIndication;
    List<ProfileLevelIndicationDescriptor> profileLevelIndicationDescriptors = new ArrayList();
    int streamType;
    int upStream;

    public DecoderConfigDescriptor() {
        this.tag = 4;
    }

    public AudioSpecificConfig getAudioSpecificInfo() {
        return this.audioSpecificInfo;
    }

    public long getAvgBitRate() {
        return this.avgBitRate;
    }

    public int getBufferSizeDB() {
        return this.bufferSizeDB;
    }

    @Override // org.mp4parser.boxes.iso14496.part1.objectdescriptors.BaseDescriptor
    public int getContentSize() {
        AudioSpecificConfig audioSpecificConfig = this.audioSpecificInfo;
        int size = (audioSpecificConfig == null ? 0 : audioSpecificConfig.getSize()) + 13;
        DecoderSpecificInfo decoderSpecificInfo = this.decoderSpecificInfo;
        int size2 = size + (decoderSpecificInfo != null ? decoderSpecificInfo.getSize() : 0);
        Iterator<ProfileLevelIndicationDescriptor> it = this.profileLevelIndicationDescriptors.iterator();
        while (it.hasNext()) {
            size2 += it.next().getSize();
        }
        return size2;
    }

    public DecoderSpecificInfo getDecoderSpecificInfo() {
        return this.decoderSpecificInfo;
    }

    public long getMaxBitRate() {
        return this.maxBitRate;
    }

    public int getObjectTypeIndication() {
        return this.objectTypeIndication;
    }

    public List<ProfileLevelIndicationDescriptor> getProfileLevelIndicationDescriptors() {
        return this.profileLevelIndicationDescriptors;
    }

    public int getStreamType() {
        return this.streamType;
    }

    public int getUpStream() {
        return this.upStream;
    }

    @Override // org.mp4parser.boxes.iso14496.part1.objectdescriptors.BaseDescriptor
    public void parseDetail(ByteBuffer byteBuffer) throws IOException {
        int size;
        this.objectTypeIndication = a.z(byteBuffer);
        int a2 = a.a(byteBuffer.get());
        this.streamType = a2 >>> 2;
        this.upStream = (a2 >> 1) & 1;
        this.bufferSizeDB = a.w(byteBuffer);
        this.maxBitRate = a.x(byteBuffer);
        this.avgBitRate = a.x(byteBuffer);
        while (byteBuffer.remaining() > 2) {
            int position = byteBuffer.position();
            BaseDescriptor createFrom = ObjectDescriptorFactory.createFrom(this.objectTypeIndication, byteBuffer);
            int position2 = byteBuffer.position() - position;
            LOG.i("{} - DecoderConfigDescr1 read: {}, size: {}", createFrom, Integer.valueOf(position2), createFrom != null ? Integer.valueOf(createFrom.getSize()) : null);
            if (createFrom != null && position2 < (size = createFrom.getSize())) {
                byte[] bArr = new byte[size - position2];
                this.configDescriptorDeadBytes = bArr;
                byteBuffer.get(bArr);
            }
            if (createFrom instanceof DecoderSpecificInfo) {
                this.decoderSpecificInfo = (DecoderSpecificInfo) createFrom;
            } else if (createFrom instanceof AudioSpecificConfig) {
                this.audioSpecificInfo = (AudioSpecificConfig) createFrom;
            } else if (createFrom instanceof ProfileLevelIndicationDescriptor) {
                this.profileLevelIndicationDescriptors.add((ProfileLevelIndicationDescriptor) createFrom);
            }
        }
    }

    @Override // org.mp4parser.boxes.iso14496.part1.objectdescriptors.BaseDescriptor
    public ByteBuffer serialize() {
        ByteBuffer allocate = ByteBuffer.allocate(getSize());
        a.J(this.tag, allocate);
        writeSize(allocate, getContentSize());
        allocate.put((byte) (this.objectTypeIndication & 255));
        allocate.put((byte) (((this.streamType << 2) | (this.upStream << 1) | 1) & 255));
        a.I(this.bufferSizeDB, allocate);
        allocate.putInt((int) this.maxBitRate);
        allocate.putInt((int) this.avgBitRate);
        DecoderSpecificInfo decoderSpecificInfo = this.decoderSpecificInfo;
        if (decoderSpecificInfo != null) {
            allocate.put(decoderSpecificInfo.serialize());
        }
        AudioSpecificConfig audioSpecificConfig = this.audioSpecificInfo;
        if (audioSpecificConfig != null) {
            allocate.put(audioSpecificConfig.serialize());
        }
        Iterator<ProfileLevelIndicationDescriptor> it = this.profileLevelIndicationDescriptors.iterator();
        while (it.hasNext()) {
            allocate.put(it.next().serialize());
        }
        return (ByteBuffer) allocate.rewind();
    }

    public void setAudioSpecificInfo(AudioSpecificConfig audioSpecificConfig) {
        this.audioSpecificInfo = audioSpecificConfig;
    }

    public void setAvgBitRate(long j10) {
        this.avgBitRate = j10;
    }

    public void setBufferSizeDB(int i10) {
        this.bufferSizeDB = i10;
    }

    public void setDecoderSpecificInfo(DecoderSpecificInfo decoderSpecificInfo) {
        this.decoderSpecificInfo = decoderSpecificInfo;
    }

    public void setMaxBitRate(long j10) {
        this.maxBitRate = j10;
    }

    public void setObjectTypeIndication(int i10) {
        this.objectTypeIndication = i10;
    }

    public void setStreamType(int i10) {
        this.streamType = i10;
    }

    public void setUpStream(int i10) {
        this.upStream = i10;
    }

    @Override // org.mp4parser.boxes.iso14496.part1.objectdescriptors.BaseDescriptor
    public String toString() {
        StringBuilder sb2 = new StringBuilder("DecoderConfigDescriptor{objectTypeIndication=");
        sb2.append(this.objectTypeIndication);
        sb2.append(", streamType=");
        sb2.append(this.streamType);
        sb2.append(", upStream=");
        sb2.append(this.upStream);
        sb2.append(", bufferSizeDB=");
        sb2.append(this.bufferSizeDB);
        sb2.append(", maxBitRate=");
        sb2.append(this.maxBitRate);
        sb2.append(", avgBitRate=");
        sb2.append(this.avgBitRate);
        sb2.append(", decoderSpecificInfo=");
        sb2.append(this.decoderSpecificInfo);
        sb2.append(", audioSpecificInfo=");
        sb2.append(this.audioSpecificInfo);
        sb2.append(", configDescriptorDeadBytes=");
        byte[] bArr = this.configDescriptorDeadBytes;
        if (bArr == null) {
            bArr = new byte[0];
        }
        sb2.append(a.i(0, bArr));
        sb2.append(", profileLevelIndicationDescriptors=");
        Object obj = this.profileLevelIndicationDescriptors;
        if (obj == null) {
            obj = "null";
        }
        sb2.append(obj);
        sb2.append('}');
        return sb2.toString();
    }
}
