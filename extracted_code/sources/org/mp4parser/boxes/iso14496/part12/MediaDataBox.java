package org.mp4parser.boxes.iso14496.part12;

import Am.b;
import Am.d;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.WritableByteChannel;
import rm.g;

/* loaded from: classes4.dex */
public final class MediaDataBox implements g {
    private static b LOG = d.b(MediaDataBox.class);
    public static final String TYPE = "mdat";
    File dataFile;
    ByteBuffer header;

    @Override // rm.c, org.mp4parser.boxes.sampleentry.SampleEntry
    public void getBox(WritableByteChannel writableByteChannel) throws IOException {
        writableByteChannel.write((ByteBuffer) this.header.rewind());
        FileChannel channel = new FileInputStream(this.dataFile).getChannel();
        channel.transferTo(0L, this.dataFile.lastModified(), writableByteChannel);
        channel.close();
    }

    @Override // rm.c, org.mp4parser.boxes.sampleentry.SampleEntry
    public long getSize() {
        return this.dataFile.length() + this.header.limit();
    }

    @Override // rm.c
    public String getType() {
        return TYPE;
    }

    @Override // rm.g, org.mp4parser.boxes.sampleentry.SampleEntry
    public void parse(ReadableByteChannel readableByteChannel, ByteBuffer byteBuffer, long j10, rm.d dVar) throws IOException {
        File createTempFile = File.createTempFile("MediaDataBox", toString());
        this.dataFile = createTempFile;
        createTempFile.deleteOnExit();
        ByteBuffer allocate = ByteBuffer.allocate(byteBuffer.limit());
        this.header = allocate;
        allocate.put(byteBuffer);
        RandomAccessFile randomAccessFile = new RandomAccessFile(this.dataFile, "rw");
        try {
            randomAccessFile.getChannel().transferFrom(readableByteChannel, 0L, j10);
        } finally {
            randomAccessFile.close();
        }
    }
}
