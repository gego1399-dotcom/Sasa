package org.mp4parser.boxes.iso14496.part12;

import Rh.C;
import java.lang.ref.SoftReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import mi.AbstractC4307q;
import org.mp4parser.support.c;
import sm.a;

/* loaded from: classes4.dex */
public class TimeToSampleBox extends c {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final String TYPE = "stts";
    private static /* synthetic */ a ajc$tjp_0;
    private static /* synthetic */ a ajc$tjp_1;
    private static /* synthetic */ a ajc$tjp_2;
    static Map<List<Entry>, SoftReference<long[]>> cache;
    List<Entry> entries;

    public static class Entry {
        long count;
        long delta;

        public Entry(long j10, long j11) {
            this.count = j10;
            this.delta = j11;
        }

        public long getCount() {
            return this.count;
        }

        public long getDelta() {
            return this.delta;
        }

        public void setCount(long j10) {
            this.count = j10;
        }

        public void setDelta(long j10) {
            this.delta = j10;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("Entry{count=");
            sb2.append(this.count);
            sb2.append(", delta=");
            return C.r(sb2, this.delta, '}');
        }
    }

    static {
        ajc$preClinit();
        cache = new WeakHashMap();
    }

    public TimeToSampleBox() {
        super(TYPE);
        this.entries = Collections.EMPTY_LIST;
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("TimeToSampleBox.java", TimeToSampleBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("getEntries", "org.mp4parser.boxes.iso14496.part12.TimeToSampleBox", "", "", "", "java.util.List"));
        ajc$tjp_1 = aVar.e(aVar.d("setEntries", "org.mp4parser.boxes.iso14496.part12.TimeToSampleBox", "java.util.List", "entries", "", "void"));
        ajc$tjp_2 = aVar.e(aVar.d("toString", "org.mp4parser.boxes.iso14496.part12.TimeToSampleBox", "", "", "", "java.lang.String"));
    }

    public static synchronized long[] blowupTimeToSamples(List<Entry> list) {
        long[] jArr;
        synchronized (TimeToSampleBox.class) {
            SoftReference<long[]> softReference = cache.get(list);
            if (softReference != null && (jArr = softReference.get()) != null) {
                return jArr;
            }
            Iterator<Entry> it = list.iterator();
            long j10 = 0;
            while (it.hasNext()) {
                j10 += it.next().getCount();
            }
            long[] jArr2 = new long[(int) j10];
            int i10 = 0;
            for (Entry entry : list) {
                int i11 = 0;
                while (i11 < entry.getCount()) {
                    jArr2[i10] = entry.getDelta();
                    i11++;
                    i10++;
                }
            }
            cache.put(list, new SoftReference<>(jArr2));
            return jArr2;
        }
    }

    @Override // org.mp4parser.support.a
    public void _parseDetails(ByteBuffer byteBuffer) {
        parseVersionAndFlags(byteBuffer);
        int l10 = zm.a.l(zm.a.x(byteBuffer));
        this.entries = new ArrayList(l10);
        for (int i10 = 0; i10 < l10; i10++) {
            this.entries.add(new Entry(zm.a.x(byteBuffer), zm.a.x(byteBuffer)));
        }
    }

    @Override // org.mp4parser.support.a
    public void getContent(ByteBuffer byteBuffer) {
        writeVersionAndFlags(byteBuffer);
        byteBuffer.putInt(this.entries.size());
        for (Entry entry : this.entries) {
            byteBuffer.putInt((int) entry.getCount());
            byteBuffer.putInt((int) entry.getDelta());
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

    public String toString() {
        StringBuilder h6 = AbstractC4307q.h(tm.a.b(ajc$tjp_2, this, this), "TimeToSampleBox[entryCount=");
        h6.append(this.entries.size());
        h6.append("]");
        return h6.toString();
    }
}
