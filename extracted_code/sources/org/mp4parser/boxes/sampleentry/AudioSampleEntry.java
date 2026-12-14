package org.mp4parser.boxes.sampleentry;

import Am.b;
import Am.d;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.WritableByteChannel;
import java.util.Arrays;

/* loaded from: classes4.dex */
public final class AudioSampleEntry extends AbstractSampleEntry {
    private static b LOG = d.b(AudioSampleEntry.class);
    public static final String TYPE1 = "samr";
    public static final String TYPE10 = "mlpa";
    public static final String TYPE11 = "dtsl";
    public static final String TYPE12 = "dtsh";
    public static final String TYPE13 = "dtse";
    public static final String TYPE2 = "sawb";
    public static final String TYPE3 = "mp4a";
    public static final String TYPE4 = "drms";
    public static final String TYPE5 = "alac";
    public static final String TYPE7 = "owma";
    public static final String TYPE8 = "ac-3";
    public static final String TYPE9 = "ec-3";
    public static final String TYPE_ENCRYPTED = "enca";
    private long bytesPerFrame;
    private long bytesPerPacket;
    private long bytesPerSample;
    private int channelCount;
    private int compressionId;
    private int packetSize;
    private int reserved1;
    private long reserved2;
    private long sampleRate;
    private int sampleSize;
    private long samplesPerPacket;
    private int soundVersion;
    private byte[] soundVersion2Data;

    public AudioSampleEntry(String str) {
        super(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || AudioSampleEntry.class != obj.getClass()) {
            return false;
        }
        AudioSampleEntry audioSampleEntry = (AudioSampleEntry) obj;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        try {
            getBox(Channels.newChannel(byteArrayOutputStream));
            try {
                audioSampleEntry.getBox(Channels.newChannel(byteArrayOutputStream2));
                return Arrays.equals(byteArrayOutputStream.toByteArray(), byteArrayOutputStream2.toByteArray());
            } catch (IOException e10) {
                throw new RuntimeException(e10);
            }
        } catch (IOException e11) {
            throw new RuntimeException(e11);
        }
    }

    @Override // org.mp4parser.boxes.sampleentry.AbstractSampleEntry, org.mp4parser.support.b, rm.c, org.mp4parser.boxes.sampleentry.SampleEntry
    public void getBox(WritableByteChannel writableByteChannel) throws IOException {
        writableByteChannel.write(getHeader());
        int i10 = this.soundVersion;
        ByteBuffer allocate = ByteBuffer.allocate((i10 == 1 ? 16 : 0) + 28 + (i10 == 2 ? 36 : 0));
        allocate.position(6);
        zm.a.G(this.dataReferenceIndex, allocate);
        zm.a.G(this.soundVersion, allocate);
        zm.a.G(this.reserved1, allocate);
        allocate.putInt((int) this.reserved2);
        zm.a.G(this.channelCount, allocate);
        zm.a.G(this.sampleSize, allocate);
        zm.a.G(this.compressionId, allocate);
        zm.a.G(this.packetSize, allocate);
        if (this.type.equals(TYPE10)) {
            allocate.putInt((int) getSampleRate());
        } else {
            allocate.putInt((int) (getSampleRate() << 16));
        }
        if (this.soundVersion == 1) {
            allocate.putInt((int) this.samplesPerPacket);
            allocate.putInt((int) this.bytesPerPacket);
            allocate.putInt((int) this.bytesPerFrame);
            allocate.putInt((int) this.bytesPerSample);
        }
        if (this.soundVersion == 2) {
            allocate.putInt((int) this.samplesPerPacket);
            allocate.putInt((int) this.bytesPerPacket);
            allocate.putInt((int) this.bytesPerFrame);
            allocate.putInt((int) this.bytesPerSample);
            allocate.put(this.soundVersion2Data);
        }
        writableByteChannel.write((ByteBuffer) allocate.rewind());
        writeContainer(writableByteChannel);
    }

    public long getBytesPerFrame() {
        return this.bytesPerFrame;
    }

    public long getBytesPerPacket() {
        return this.bytesPerPacket;
    }

    public long getBytesPerSample() {
        return this.bytesPerSample;
    }

    public int getChannelCount() {
        return this.channelCount;
    }

    public int getCompressionId() {
        return this.compressionId;
    }

    public int getPacketSize() {
        return this.packetSize;
    }

    public int getReserved1() {
        return this.reserved1;
    }

    public long getReserved2() {
        return this.reserved2;
    }

    public long getSampleRate() {
        return this.sampleRate;
    }

    public int getSampleSize() {
        return this.sampleSize;
    }

    public long getSamplesPerPacket() {
        return this.samplesPerPacket;
    }

    @Override // org.mp4parser.support.b, rm.c, org.mp4parser.boxes.sampleentry.SampleEntry
    public long getSize() {
        int i10 = this.soundVersion;
        int i11 = 16;
        long containerSize = getContainerSize() + (i10 == 1 ? 16 : 0) + 28 + (i10 == 2 ? 36 : 0);
        if (!this.largeBox && 8 + containerSize < 4294967296L) {
            i11 = 8;
        }
        return containerSize + i11;
    }

    public int getSoundVersion() {
        return this.soundVersion;
    }

    public byte[] getSoundVersion2Data() {
        return this.soundVersion2Data;
    }

    public int hashCode() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            getBox(Channels.newChannel(byteArrayOutputStream));
            return Arrays.hashCode(byteArrayOutputStream.toByteArray());
        } catch (IOException e10) {
            throw new RuntimeException(e10);
        }
    }

    @Override // org.mp4parser.boxes.sampleentry.AbstractSampleEntry, org.mp4parser.support.b, rm.g, org.mp4parser.boxes.sampleentry.SampleEntry
    public void parse(ReadableByteChannel readableByteChannel, ByteBuffer byteBuffer, long j10, rm.d dVar) throws IOException {
        ByteBuffer allocate = ByteBuffer.allocate(28);
        readableByteChannel.read(allocate);
        allocate.position(6);
        this.dataReferenceIndex = zm.a.u(allocate);
        this.soundVersion = zm.a.u(allocate);
        this.reserved1 = zm.a.u(allocate);
        this.reserved2 = zm.a.x(allocate);
        this.channelCount = zm.a.u(allocate);
        this.sampleSize = zm.a.u(allocate);
        this.compressionId = zm.a.u(allocate);
        this.packetSize = zm.a.u(allocate);
        this.sampleRate = zm.a.x(allocate);
        if (!this.type.equals(TYPE10)) {
            this.sampleRate >>>= 16;
        }
        if (this.soundVersion == 1) {
            ByteBuffer allocate2 = ByteBuffer.allocate(16);
            readableByteChannel.read(allocate2);
            allocate2.rewind();
            this.samplesPerPacket = zm.a.x(allocate2);
            this.bytesPerPacket = zm.a.x(allocate2);
            this.bytesPerFrame = zm.a.x(allocate2);
            this.bytesPerSample = zm.a.x(allocate2);
        }
        if (this.soundVersion == 2) {
            ByteBuffer allocate3 = ByteBuffer.allocate(36);
            readableByteChannel.read(allocate3);
            allocate3.rewind();
            this.samplesPerPacket = zm.a.x(allocate3);
            this.bytesPerPacket = zm.a.x(allocate3);
            this.bytesPerFrame = zm.a.x(allocate3);
            this.bytesPerSample = zm.a.x(allocate3);
            byte[] bArr = new byte[20];
            this.soundVersion2Data = bArr;
            allocate3.get(bArr);
        }
        if (!TYPE7.equals(this.type)) {
            long j11 = j10 - 28;
            int i10 = this.soundVersion;
            initContainer(readableByteChannel, (j11 - (i10 != 1 ? 0 : 16)) - (i10 != 2 ? 0 : 36), dVar);
            return;
        }
        LOG.m();
        long j12 = j10 - 28;
        int i11 = this.soundVersion;
        long j13 = (j12 - (i11 != 1 ? 0 : 16)) - (i11 != 2 ? 0 : 36);
        ByteBuffer allocate4 = ByteBuffer.allocate(zm.a.l(j13));
        readableByteChannel.read(allocate4);
        addBox(new a(allocate4, j13));
    }

    public void setBytesPerFrame(long j10) {
        this.bytesPerFrame = j10;
    }

    public void setBytesPerPacket(long j10) {
        this.bytesPerPacket = j10;
    }

    public void setBytesPerSample(long j10) {
        this.bytesPerSample = j10;
    }

    public void setChannelCount(int i10) {
        this.channelCount = i10;
    }

    public void setCompressionId(int i10) {
        this.compressionId = i10;
    }

    public void setPacketSize(int i10) {
        this.packetSize = i10;
    }

    public void setReserved1(int i10) {
        this.reserved1 = i10;
    }

    public void setReserved2(long j10) {
        this.reserved2 = j10;
    }

    public void setSampleRate(long j10) {
        this.sampleRate = j10;
    }

    public void setSampleSize(int i10) {
        this.sampleSize = i10;
    }

    public void setSamplesPerPacket(long j10) {
        this.samplesPerPacket = j10;
    }

    public void setSoundVersion(int i10) {
        this.soundVersion = i10;
    }

    public void setSoundVersion2Data(byte[] bArr) {
        this.soundVersion2Data = bArr;
    }

    public void setType(String str) {
        this.type = str;
    }

    @Override // rm.b
    public String toString() {
        return "AudioSampleEntry{bytesPerSample=" + this.bytesPerSample + ", bytesPerFrame=" + this.bytesPerFrame + ", bytesPerPacket=" + this.bytesPerPacket + ", samplesPerPacket=" + this.samplesPerPacket + ", packetSize=" + this.packetSize + ", compressionId=" + this.compressionId + ", soundVersion=" + this.soundVersion + ", sampleRate=" + this.sampleRate + ", sampleSize=" + this.sampleSize + ", channelCount=" + this.channelCount + ", boxes=" + getBoxes() + '}';
    }
}
