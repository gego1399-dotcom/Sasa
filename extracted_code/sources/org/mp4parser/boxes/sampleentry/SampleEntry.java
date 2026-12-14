package org.mp4parser.boxes.sampleentry;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.WritableByteChannel;
import java.util.List;
import rm.d;
import rm.e;
import rm.g;

/* loaded from: classes4.dex */
public interface SampleEntry extends g, e {
    /* synthetic */ void getBox(WritableByteChannel writableByteChannel) throws IOException;

    @Override // rm.e
    /* synthetic */ List getBoxes();

    @Override // rm.e
    /* synthetic */ List getBoxes(Class cls);

    @Override // rm.e
    /* synthetic */ List getBoxes(Class cls, boolean z5);

    int getDataReferenceIndex();

    /* synthetic */ long getSize();

    @Override // rm.c
    /* synthetic */ String getType();

    /* synthetic */ void parse(ReadableByteChannel readableByteChannel, ByteBuffer byteBuffer, long j10, d dVar) throws IOException;

    /* synthetic */ void setBoxes(List list);

    void setDataReferenceIndex(int i10);

    @Override // rm.e
    /* synthetic */ void writeContainer(WritableByteChannel writableByteChannel) throws IOException;
}
