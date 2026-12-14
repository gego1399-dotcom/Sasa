package org.mp4parser.boxes.iso14496.part12;

import Rh.C;
import de.C2959j;
import org.mp4parser.support.c;
import org.mp4parser.support.e;
import sm.a;

/* loaded from: classes4.dex */
public abstract class ChunkOffsetBox extends c {
    private static /* synthetic */ a ajc$tjp_0;

    static {
        ajc$preClinit();
    }

    public ChunkOffsetBox(String str) {
        super(str);
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("ChunkOffsetBox.java", ChunkOffsetBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("toString", "org.mp4parser.boxes.iso14496.part12.ChunkOffsetBox", "", "", "", "java.lang.String"));
    }

    public abstract long[] getChunkOffsets();

    public abstract void setChunkOffsets(long[] jArr);

    public String toString() {
        C2959j b7 = tm.a.b(ajc$tjp_0, this, this);
        e.a().getClass();
        e.b(b7);
        StringBuilder sb2 = new StringBuilder(getClass().getSimpleName());
        sb2.append("[entryCount=");
        return C.k(getChunkOffsets().length, "]", sb2);
    }
}
