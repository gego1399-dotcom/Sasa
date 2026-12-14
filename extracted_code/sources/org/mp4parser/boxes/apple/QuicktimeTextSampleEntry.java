package org.mp4parser.boxes.apple;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.WritableByteChannel;
import java.util.List;
import org.mp4parser.boxes.sampleentry.AbstractSampleEntry;
import rm.c;
import rm.d;
import zm.a;

/* loaded from: classes4.dex */
public class QuicktimeTextSampleEntry extends AbstractSampleEntry {
    public static final String TYPE = "text";
    int backgroundB;
    int backgroundG;
    int backgroundR;
    int dataReferenceIndex;
    long defaultTextBox;
    int displayFlags;
    short fontFace;
    String fontName;
    short fontNumber;
    int foregroundB;
    int foregroundG;
    int foregroundR;
    long reserved1;
    byte reserved2;
    short reserved3;
    int textJustification;

    public QuicktimeTextSampleEntry() {
        super("text");
        this.foregroundR = 65535;
        this.foregroundG = 65535;
        this.foregroundB = 65535;
        this.fontName = "";
    }

    @Override // rm.b
    public void addBox(c cVar) {
        throw new RuntimeException("QuicktimeTextSampleEntries may not have child boxes");
    }

    public int getBackgroundB() {
        return this.backgroundB;
    }

    public int getBackgroundG() {
        return this.backgroundG;
    }

    public int getBackgroundR() {
        return this.backgroundR;
    }

    @Override // org.mp4parser.boxes.sampleentry.AbstractSampleEntry, org.mp4parser.support.b, rm.c, org.mp4parser.boxes.sampleentry.SampleEntry
    public void getBox(WritableByteChannel writableByteChannel) throws IOException {
        writableByteChannel.write(getHeader());
        String str = this.fontName;
        ByteBuffer allocate = ByteBuffer.allocate((str != null ? str.length() : 0) + 52);
        allocate.position(6);
        a.G(this.dataReferenceIndex, allocate);
        allocate.putInt(this.displayFlags);
        allocate.putInt(this.textJustification);
        a.G(this.backgroundR, allocate);
        a.G(this.backgroundG, allocate);
        a.G(this.backgroundB, allocate);
        allocate.putLong(this.defaultTextBox);
        allocate.putLong(this.reserved1);
        allocate.putShort(this.fontNumber);
        allocate.putShort(this.fontFace);
        allocate.put(this.reserved2);
        allocate.putShort(this.reserved3);
        a.G(this.foregroundR, allocate);
        a.G(this.foregroundG, allocate);
        a.G(this.foregroundB, allocate);
        String str2 = this.fontName;
        if (str2 != null) {
            allocate.put((byte) (str2.length() & 255));
            allocate.put(this.fontName.getBytes());
        }
        writableByteChannel.write((ByteBuffer) allocate.rewind());
    }

    public long getDefaultTextBox() {
        return this.defaultTextBox;
    }

    public int getDisplayFlags() {
        return this.displayFlags;
    }

    public short getFontFace() {
        return this.fontFace;
    }

    public String getFontName() {
        return this.fontName;
    }

    public short getFontNumber() {
        return this.fontNumber;
    }

    public int getForegroundB() {
        return this.foregroundB;
    }

    public int getForegroundG() {
        return this.foregroundG;
    }

    public int getForegroundR() {
        return this.foregroundR;
    }

    public long getReserved1() {
        return this.reserved1;
    }

    public byte getReserved2() {
        return this.reserved2;
    }

    public short getReserved3() {
        return this.reserved3;
    }

    @Override // org.mp4parser.support.b, rm.c, org.mp4parser.boxes.sampleentry.SampleEntry
    public long getSize() {
        long containerSize = getContainerSize() + 52 + (this.fontName != null ? r2.length() : 0);
        return containerSize + ((this.largeBox || 8 + containerSize >= 4294967296L) ? 16 : 8);
    }

    public int getTextJustification() {
        return this.textJustification;
    }

    @Override // org.mp4parser.boxes.sampleentry.AbstractSampleEntry, org.mp4parser.support.b, rm.g, org.mp4parser.boxes.sampleentry.SampleEntry
    public void parse(ReadableByteChannel readableByteChannel, ByteBuffer byteBuffer, long j10, d dVar) throws IOException {
        ByteBuffer allocate = ByteBuffer.allocate(a.l(j10));
        readableByteChannel.read(allocate);
        allocate.position(6);
        this.dataReferenceIndex = a.u(allocate);
        this.displayFlags = allocate.getInt();
        this.textJustification = allocate.getInt();
        this.backgroundR = a.u(allocate);
        this.backgroundG = a.u(allocate);
        this.backgroundB = a.u(allocate);
        this.defaultTextBox = a.y(allocate);
        this.reserved1 = a.y(allocate);
        this.fontNumber = allocate.getShort();
        this.fontFace = allocate.getShort();
        this.reserved2 = allocate.get();
        this.reserved3 = allocate.getShort();
        this.foregroundR = a.u(allocate);
        this.foregroundG = a.u(allocate);
        this.foregroundB = a.u(allocate);
        if (allocate.remaining() <= 0) {
            this.fontName = null;
            return;
        }
        byte[] bArr = new byte[a.a(allocate.get())];
        allocate.get(bArr);
        this.fontName = new String(bArr);
    }

    public void setBackgroundB(int i10) {
        this.backgroundB = i10;
    }

    public void setBackgroundG(int i10) {
        this.backgroundG = i10;
    }

    public void setBackgroundR(int i10) {
        this.backgroundR = i10;
    }

    @Override // rm.b, org.mp4parser.boxes.sampleentry.SampleEntry
    public void setBoxes(List<? extends c> list) {
        throw new RuntimeException("QuicktimeTextSampleEntries may not have child boxes");
    }

    public void setDefaultTextBox(long j10) {
        this.defaultTextBox = j10;
    }

    public void setDisplayFlags(int i10) {
        this.displayFlags = i10;
    }

    public void setFontFace(short s6) {
        this.fontFace = s6;
    }

    public void setFontName(String str) {
        this.fontName = str;
    }

    public void setFontNumber(short s6) {
        this.fontNumber = s6;
    }

    public void setForegroundB(int i10) {
        this.foregroundB = i10;
    }

    public void setForegroundG(int i10) {
        this.foregroundG = i10;
    }

    public void setForegroundR(int i10) {
        this.foregroundR = i10;
    }

    public void setReserved1(long j10) {
        this.reserved1 = j10;
    }

    public void setReserved2(byte b7) {
        this.reserved2 = b7;
    }

    public void setReserved3(short s6) {
        this.reserved3 = s6;
    }

    public void setTextJustification(int i10) {
        this.textJustification = i10;
    }
}
