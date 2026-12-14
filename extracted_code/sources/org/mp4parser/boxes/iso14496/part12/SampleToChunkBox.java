package org.mp4parser.boxes.iso14496.part12;

import Rh.C;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import mi.AbstractC4307q;
import org.mp4parser.support.c;
import sm.a;

/* loaded from: classes4.dex */
public class SampleToChunkBox extends c {
    public static final String TYPE = "stsc";
    private static /* synthetic */ a ajc$tjp_0;
    private static /* synthetic */ a ajc$tjp_1;
    private static /* synthetic */ a ajc$tjp_2;
    private static /* synthetic */ a ajc$tjp_3;
    List<Entry> entries;

    public static class Entry {
        long firstChunk;
        long sampleDescriptionIndex;
        long samplesPerChunk;

        public Entry(long j10, long j11, long j12) {
            this.firstChunk = j10;
            this.samplesPerChunk = j11;
            this.sampleDescriptionIndex = j12;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Entry entry = (Entry) obj;
            return this.firstChunk == entry.firstChunk && this.sampleDescriptionIndex == entry.sampleDescriptionIndex && this.samplesPerChunk == entry.samplesPerChunk;
        }

        public long getFirstChunk() {
            return this.firstChunk;
        }

        public long getSampleDescriptionIndex() {
            return this.sampleDescriptionIndex;
        }

        public long getSamplesPerChunk() {
            return this.samplesPerChunk;
        }

        public int hashCode() {
            long j10 = this.firstChunk;
            long j11 = this.samplesPerChunk;
            int i10 = ((((int) (j10 ^ (j10 >>> 32))) * 31) + ((int) (j11 ^ (j11 >>> 32)))) * 31;
            long j12 = this.sampleDescriptionIndex;
            return i10 + ((int) ((j12 >>> 32) ^ j12));
        }

        public void setFirstChunk(long j10) {
            this.firstChunk = j10;
        }

        public void setSampleDescriptionIndex(long j10) {
            this.sampleDescriptionIndex = j10;
        }

        public void setSamplesPerChunk(long j10) {
            this.samplesPerChunk = j10;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("Entry{firstChunk=");
            sb2.append(this.firstChunk);
            sb2.append(", samplesPerChunk=");
            sb2.append(this.samplesPerChunk);
            sb2.append(", sampleDescriptionIndex=");
            return C.r(sb2, this.sampleDescriptionIndex, '}');
        }
    }

    static {
        ajc$preClinit();
    }

    public SampleToChunkBox() {
        super(TYPE);
        this.entries = Collections.EMPTY_LIST;
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("SampleToChunkBox.java", SampleToChunkBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("getEntries", "org.mp4parser.boxes.iso14496.part12.SampleToChunkBox", "", "", "", "java.util.List"));
        ajc$tjp_1 = aVar.e(aVar.d("setEntries", "org.mp4parser.boxes.iso14496.part12.SampleToChunkBox", "java.util.List", "entries", "", "void"));
        ajc$tjp_2 = aVar.e(aVar.d("toString", "org.mp4parser.boxes.iso14496.part12.SampleToChunkBox", "", "", "", "java.lang.String"));
        ajc$tjp_3 = aVar.e(aVar.d("blowup", "org.mp4parser.boxes.iso14496.part12.SampleToChunkBox", "int", "chunkCount", "", "[J"));
    }

    @Override // org.mp4parser.support.a
    public void _parseDetails(ByteBuffer byteBuffer) {
        parseVersionAndFlags(byteBuffer);
        int l10 = zm.a.l(zm.a.x(byteBuffer));
        this.entries = new ArrayList(l10);
        for (int i10 = 0; i10 < l10; i10++) {
            this.entries.add(new Entry(zm.a.x(byteBuffer), zm.a.x(byteBuffer), zm.a.x(byteBuffer)));
        }
    }

    public long[] blowup(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_3, this, this, new Integer(i10)));
        long[] jArr = new long[i10];
        LinkedList linkedList = new LinkedList(this.entries);
        Collections.reverse(linkedList);
        Iterator it = linkedList.iterator();
        Entry entry = (Entry) it.next();
        while (i10 > 1) {
            jArr[i10 - 1] = entry.getSamplesPerChunk();
            if (i10 == entry.getFirstChunk()) {
                entry = (Entry) it.next();
            }
            i10--;
        }
        jArr[0] = entry.getSamplesPerChunk();
        return jArr;
    }

    @Override // org.mp4parser.support.a
    public void getContent(ByteBuffer byteBuffer) {
        writeVersionAndFlags(byteBuffer);
        byteBuffer.putInt(this.entries.size());
        for (Entry entry : this.entries) {
            byteBuffer.putInt((int) entry.getFirstChunk());
            byteBuffer.putInt((int) entry.getSamplesPerChunk());
            byteBuffer.putInt((int) entry.getSampleDescriptionIndex());
        }
    }

    @Override // org.mp4parser.support.a
    public long getContentSize() {
        return (this.entries.size() * 12) + 8;
    }

    public List<Entry> getEntries() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_0, this, this));
        return this.entries;
    }

    public void setEntries(List<Entry> list) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_1, this, this, list));
        this.entries = list;
    }

    public String toString() {
        StringBuilder h6 = AbstractC4307q.h(tm.a.b(ajc$tjp_2, this, this), "SampleToChunkBox[entryCount=");
        h6.append(this.entries.size());
        h6.append("]");
        return h6.toString();
    }
}
