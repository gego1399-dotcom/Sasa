package org.mp4parser.boxes.iso14496.part12;

import java.nio.ByteBuffer;
import mi.AbstractC4307q;
import sm.a;

/* loaded from: classes4.dex */
public class StaticChunkOffsetBox extends ChunkOffsetBox {
    public static final String TYPE = "stco";
    private static /* synthetic */ a ajc$tjp_0;
    private static /* synthetic */ a ajc$tjp_1;
    private long[] chunkOffsets;

    static {
        ajc$preClinit();
    }

    public StaticChunkOffsetBox() {
        super(TYPE);
        this.chunkOffsets = new long[0];
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("StaticChunkOffsetBox.java", StaticChunkOffsetBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("getChunkOffsets", "org.mp4parser.boxes.iso14496.part12.StaticChunkOffsetBox", "", "", "", "[J"));
        ajc$tjp_1 = aVar.e(aVar.d("setChunkOffsets", "org.mp4parser.boxes.iso14496.part12.StaticChunkOffsetBox", "[J", "chunkOffsets", "", "void"));
    }

    @Override // org.mp4parser.support.a
    public void _parseDetails(ByteBuffer byteBuffer) {
        parseVersionAndFlags(byteBuffer);
        int l10 = zm.a.l(zm.a.x(byteBuffer));
        this.chunkOffsets = new long[l10];
        for (int i10 = 0; i10 < l10; i10++) {
            this.chunkOffsets[i10] = zm.a.x(byteBuffer);
        }
    }

    @Override // org.mp4parser.boxes.iso14496.part12.ChunkOffsetBox
    public long[] getChunkOffsets() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_0, this, this));
        return this.chunkOffsets;
    }

    @Override // org.mp4parser.support.a
    public void getContent(ByteBuffer byteBuffer) {
        writeVersionAndFlags(byteBuffer);
        byteBuffer.putInt(this.chunkOffsets.length);
        for (long j10 : this.chunkOffsets) {
            byteBuffer.putInt((int) j10);
        }
    }

    @Override // org.mp4parser.support.a
    public long getContentSize() {
        return (this.chunkOffsets.length * 4) + 8;
    }

    @Override // org.mp4parser.boxes.iso14496.part12.ChunkOffsetBox
    public void setChunkOffsets(long[] jArr) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_1, this, this, jArr));
        this.chunkOffsets = jArr;
    }
}
