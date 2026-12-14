package org.mp4parser.boxes.sampleentry;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.WritableByteChannel;
import java.util.Arrays;
import rm.d;

/* loaded from: classes4.dex */
public final class VisualSampleEntry extends AbstractSampleEntry {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final String TYPE1 = "mp4v";
    public static final String TYPE2 = "s263";
    public static final String TYPE3 = "avc1";
    public static final String TYPE4 = "avc3";
    public static final String TYPE5 = "drmi";
    public static final String TYPE6 = "hvc1";
    public static final String TYPE7 = "hev1";
    public static final String TYPE_ENCRYPTED = "encv";
    private String compressorname;
    private int depth;
    private int frameCount;
    private int height;
    private double horizresolution;
    private long[] predefined;
    private double vertresolution;
    private int width;

    public VisualSampleEntry() {
        super(TYPE3);
        this.horizresolution = 72.0d;
        this.vertresolution = 72.0d;
        this.frameCount = 1;
        this.compressorname = "";
        this.depth = 24;
        this.predefined = new long[3];
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || VisualSampleEntry.class != obj.getClass()) {
            return false;
        }
        VisualSampleEntry visualSampleEntry = (VisualSampleEntry) obj;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        try {
            getBox(Channels.newChannel(byteArrayOutputStream));
            try {
                visualSampleEntry.getBox(Channels.newChannel(byteArrayOutputStream2));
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
        ByteBuffer allocate = ByteBuffer.allocate(78);
        allocate.position(6);
        zm.a.G(this.dataReferenceIndex, allocate);
        zm.a.G(0, allocate);
        zm.a.G(0, allocate);
        allocate.putInt((int) this.predefined[0]);
        allocate.putInt((int) this.predefined[1]);
        allocate.putInt((int) this.predefined[2]);
        zm.a.G(getWidth(), allocate);
        zm.a.G(getHeight(), allocate);
        zm.a.D(allocate, getHorizresolution());
        zm.a.D(allocate, getVertresolution());
        allocate.putInt((int) 0);
        zm.a.G(getFrameCount(), allocate);
        allocate.put((byte) (zm.a.A(getCompressorname()) & 255));
        allocate.put(zm.a.e(getCompressorname()));
        int A9 = zm.a.A(getCompressorname());
        while (A9 < 31) {
            A9++;
            allocate.put((byte) 0);
        }
        zm.a.G(getDepth(), allocate);
        zm.a.G(65535, allocate);
        writableByteChannel.write((ByteBuffer) allocate.rewind());
        writeContainer(writableByteChannel);
    }

    public String getCompressorname() {
        return this.compressorname;
    }

    public int getDepth() {
        return this.depth;
    }

    public int getFrameCount() {
        return this.frameCount;
    }

    public int getHeight() {
        return this.height;
    }

    public double getHorizresolution() {
        return this.horizresolution;
    }

    @Override // org.mp4parser.support.b, rm.c, org.mp4parser.boxes.sampleentry.SampleEntry
    public long getSize() {
        long containerSize = getContainerSize();
        return 78 + containerSize + ((this.largeBox || containerSize + 86 >= 4294967296L) ? 16 : 8);
    }

    public double getVertresolution() {
        return this.vertresolution;
    }

    public int getWidth() {
        return this.width;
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
    public void parse(ReadableByteChannel readableByteChannel, ByteBuffer byteBuffer, long j10, d dVar) throws IOException {
        ByteBuffer allocate = ByteBuffer.allocate(78);
        readableByteChannel.read(allocate);
        allocate.position(6);
        this.dataReferenceIndex = zm.a.u(allocate);
        zm.a.u(allocate);
        zm.a.u(allocate);
        this.predefined[0] = zm.a.x(allocate);
        this.predefined[1] = zm.a.x(allocate);
        this.predefined[2] = zm.a.x(allocate);
        this.width = zm.a.u(allocate);
        this.height = zm.a.u(allocate);
        this.horizresolution = zm.a.p(allocate);
        this.vertresolution = zm.a.p(allocate);
        zm.a.x(allocate);
        this.frameCount = zm.a.u(allocate);
        int a2 = zm.a.a(allocate.get());
        if (a2 > 31) {
            a2 = 31;
        }
        byte[] bArr = new byte[a2];
        allocate.get(bArr);
        this.compressorname = zm.a.c(bArr);
        if (a2 < 31) {
            allocate.get(new byte[31 - a2]);
        }
        this.depth = zm.a.u(allocate);
        zm.a.u(allocate);
        initContainer(readableByteChannel, j10 - 78, dVar);
    }

    public void setCompressorname(String str) {
        this.compressorname = str;
    }

    public void setDepth(int i10) {
        this.depth = i10;
    }

    public void setFrameCount(int i10) {
        this.frameCount = i10;
    }

    public void setHeight(int i10) {
        this.height = i10;
    }

    public void setHorizresolution(double d7) {
        this.horizresolution = d7;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setVertresolution(double d7) {
        this.vertresolution = d7;
    }

    public void setWidth(int i10) {
        this.width = i10;
    }

    public VisualSampleEntry(String str) {
        super(str);
        this.horizresolution = 72.0d;
        this.vertresolution = 72.0d;
        this.frameCount = 1;
        this.compressorname = "";
        this.depth = 24;
        this.predefined = new long[3];
    }
}
