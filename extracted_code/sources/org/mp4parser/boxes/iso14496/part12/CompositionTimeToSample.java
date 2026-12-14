package org.mp4parser.boxes.iso14496.part12;

import j0.f;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import mi.AbstractC4307q;
import org.mp4parser.support.c;
import sm.a;

/* loaded from: classes4.dex */
public class CompositionTimeToSample extends c {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final String TYPE = "ctts";
    private static /* synthetic */ a ajc$tjp_0;
    private static /* synthetic */ a ajc$tjp_1;
    List<Entry> entries;

    public static class Entry {
        int count;
        int offset;

        public Entry(int i10, int i11) {
            this.count = i10;
            this.offset = i11;
        }

        public int getCount() {
            return this.count;
        }

        public int getOffset() {
            return this.offset;
        }

        public void setCount(int i10) {
            this.count = i10;
        }

        public void setOffset(int i10) {
            this.offset = i10;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("Entry{count=");
            sb2.append(this.count);
            sb2.append(", offset=");
            return f.j(sb2, this.offset, '}');
        }
    }

    static {
        ajc$preClinit();
    }

    public CompositionTimeToSample() {
        super(TYPE);
        this.entries = Collections.EMPTY_LIST;
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("CompositionTimeToSample.java", CompositionTimeToSample.class);
        ajc$tjp_0 = aVar.e(aVar.d("getEntries", "org.mp4parser.boxes.iso14496.part12.CompositionTimeToSample", "", "", "", "java.util.List"));
        ajc$tjp_1 = aVar.e(aVar.d("setEntries", "org.mp4parser.boxes.iso14496.part12.CompositionTimeToSample", "java.util.List", "entries", "", "void"));
    }

    public static int[] blowupCompositionTimes(List<Entry> list) {
        long j10 = 0;
        while (list.iterator().hasNext()) {
            j10 += r0.next().getCount();
        }
        int[] iArr = new int[(int) j10];
        int i10 = 0;
        for (Entry entry : list) {
            int i11 = 0;
            while (i11 < entry.getCount()) {
                iArr[i10] = entry.getOffset();
                i11++;
                i10++;
            }
        }
        return iArr;
    }

    @Override // org.mp4parser.support.a
    public void _parseDetails(ByteBuffer byteBuffer) {
        parseVersionAndFlags(byteBuffer);
        int l10 = zm.a.l(zm.a.x(byteBuffer));
        this.entries = new ArrayList(l10);
        for (int i10 = 0; i10 < l10; i10++) {
            this.entries.add(new Entry(zm.a.l(zm.a.x(byteBuffer)), byteBuffer.getInt()));
        }
    }

    @Override // org.mp4parser.support.a
    public void getContent(ByteBuffer byteBuffer) {
        writeVersionAndFlags(byteBuffer);
        byteBuffer.putInt(this.entries.size());
        for (Entry entry : this.entries) {
            byteBuffer.putInt(entry.getCount());
            byteBuffer.putInt(entry.getOffset());
        }
    }

    @Override // org.mp4parser.support.a
    public long getContentSize() {
        return (this.entries.size() * 8) + 8;
    }

    public List<Entry> getEntries() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_0, this, this));
        return this.entries;
    }

    public void setEntries(List<Entry> list) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_1, this, this, list));
        this.entries = list;
    }
}
