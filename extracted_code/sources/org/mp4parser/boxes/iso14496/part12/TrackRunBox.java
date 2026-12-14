package org.mp4parser.boxes.iso14496.part12;

import Rh.C;
import com.adjust.sdk.Constants;
import de.C2959j;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import mi.AbstractC4307q;
import org.mp4parser.support.c;
import org.mp4parser.support.e;
import sm.a;

/* loaded from: classes4.dex */
public class TrackRunBox extends c {
    public static final String TYPE = "trun";
    private static /* synthetic */ a ajc$tjp_0;
    private static /* synthetic */ a ajc$tjp_1;
    private static /* synthetic */ a ajc$tjp_10;
    private static /* synthetic */ a ajc$tjp_11;
    private static /* synthetic */ a ajc$tjp_12;
    private static /* synthetic */ a ajc$tjp_13;
    private static /* synthetic */ a ajc$tjp_14;
    private static /* synthetic */ a ajc$tjp_15;
    private static /* synthetic */ a ajc$tjp_16;
    private static /* synthetic */ a ajc$tjp_17;
    private static /* synthetic */ a ajc$tjp_18;
    private static /* synthetic */ a ajc$tjp_19;
    private static /* synthetic */ a ajc$tjp_2;
    private static /* synthetic */ a ajc$tjp_3;
    private static /* synthetic */ a ajc$tjp_4;
    private static /* synthetic */ a ajc$tjp_5;
    private static /* synthetic */ a ajc$tjp_6;
    private static /* synthetic */ a ajc$tjp_7;
    private static /* synthetic */ a ajc$tjp_8;
    private static /* synthetic */ a ajc$tjp_9;
    private int dataOffset;
    private List<Entry> entries;
    private SampleFlags firstSampleFlags;

    public static class Entry {
        private long sampleCompositionTimeOffset;
        private long sampleDuration;
        private SampleFlags sampleFlags;
        private long sampleSize;

        public Entry() {
        }

        public long getSampleCompositionTimeOffset() {
            return this.sampleCompositionTimeOffset;
        }

        public long getSampleDuration() {
            return this.sampleDuration;
        }

        public SampleFlags getSampleFlags() {
            return this.sampleFlags;
        }

        public long getSampleSize() {
            return this.sampleSize;
        }

        public void setSampleCompositionTimeOffset(int i10) {
            this.sampleCompositionTimeOffset = i10;
        }

        public void setSampleDuration(long j10) {
            this.sampleDuration = j10;
        }

        public void setSampleFlags(SampleFlags sampleFlags) {
            this.sampleFlags = sampleFlags;
        }

        public void setSampleSize(long j10) {
            this.sampleSize = j10;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("Entry{duration=");
            sb2.append(this.sampleDuration);
            sb2.append(", size=");
            sb2.append(this.sampleSize);
            sb2.append(", dlags=");
            sb2.append(this.sampleFlags);
            sb2.append(", compTimeOffset=");
            return C.r(sb2, this.sampleCompositionTimeOffset, '}');
        }

        public Entry(long j10, long j11, SampleFlags sampleFlags, int i10) {
            this.sampleDuration = j10;
            this.sampleSize = j11;
            this.sampleFlags = sampleFlags;
            this.sampleCompositionTimeOffset = i10;
        }
    }

    static {
        ajc$preClinit();
    }

    public TrackRunBox() {
        super(TYPE);
        this.entries = new ArrayList();
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("TrackRunBox.java", TrackRunBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("getEntries", "org.mp4parser.boxes.iso14496.part12.TrackRunBox", "", "", "", "java.util.List"));
        ajc$tjp_1 = aVar.e(aVar.d("setEntries", "org.mp4parser.boxes.iso14496.part12.TrackRunBox", "java.util.List", "entries", "", "void"));
        ajc$tjp_10 = aVar.e(aVar.d("setSampleDurationPresent", "org.mp4parser.boxes.iso14496.part12.TrackRunBox", "boolean", "v", "", "void"));
        ajc$tjp_11 = aVar.e(aVar.d("isSampleFlagsPresent", "org.mp4parser.boxes.iso14496.part12.TrackRunBox", "", "", "", "boolean"));
        ajc$tjp_12 = aVar.e(aVar.d("setSampleFlagsPresent", "org.mp4parser.boxes.iso14496.part12.TrackRunBox", "boolean", "v", "", "void"));
        ajc$tjp_13 = aVar.e(aVar.d("isSampleCompositionTimeOffsetPresent", "org.mp4parser.boxes.iso14496.part12.TrackRunBox", "", "", "", "boolean"));
        ajc$tjp_14 = aVar.e(aVar.d("setSampleCompositionTimeOffsetPresent", "org.mp4parser.boxes.iso14496.part12.TrackRunBox", "boolean", "v", "", "void"));
        ajc$tjp_15 = aVar.e(aVar.d("getDataOffset", "org.mp4parser.boxes.iso14496.part12.TrackRunBox", "", "", "", "int"));
        ajc$tjp_16 = aVar.e(aVar.d("setDataOffset", "org.mp4parser.boxes.iso14496.part12.TrackRunBox", "int", "dataOffset", "", "void"));
        ajc$tjp_17 = aVar.e(aVar.d("getFirstSampleFlags", "org.mp4parser.boxes.iso14496.part12.TrackRunBox", "", "", "", "org.mp4parser.boxes.iso14496.part12.SampleFlags"));
        ajc$tjp_18 = aVar.e(aVar.d("setFirstSampleFlags", "org.mp4parser.boxes.iso14496.part12.TrackRunBox", "org.mp4parser.boxes.iso14496.part12.SampleFlags", "firstSampleFlags", "", "void"));
        ajc$tjp_19 = aVar.e(aVar.d("toString", "org.mp4parser.boxes.iso14496.part12.TrackRunBox", "", "", "", "java.lang.String"));
        ajc$tjp_2 = aVar.e(aVar.d("getSampleCompositionTimeOffsets", "org.mp4parser.boxes.iso14496.part12.TrackRunBox", "", "", "", "[J"));
        ajc$tjp_3 = aVar.e(aVar.d("getSampleCount", "org.mp4parser.boxes.iso14496.part12.TrackRunBox", "", "", "", Constants.LONG));
        ajc$tjp_4 = aVar.e(aVar.d("isDataOffsetPresent", "org.mp4parser.boxes.iso14496.part12.TrackRunBox", "", "", "", "boolean"));
        ajc$tjp_5 = aVar.e(aVar.d("setDataOffsetPresent", "org.mp4parser.boxes.iso14496.part12.TrackRunBox", "boolean", "v", "", "void"));
        ajc$tjp_6 = aVar.e(aVar.d("isFirstSampleFlagsPresent", "org.mp4parser.boxes.iso14496.part12.TrackRunBox", "", "", "", "boolean"));
        ajc$tjp_7 = aVar.e(aVar.d("isSampleSizePresent", "org.mp4parser.boxes.iso14496.part12.TrackRunBox", "", "", "", "boolean"));
        ajc$tjp_8 = aVar.e(aVar.d("setSampleSizePresent", "org.mp4parser.boxes.iso14496.part12.TrackRunBox", "boolean", "v", "", "void"));
        ajc$tjp_9 = aVar.e(aVar.d("isSampleDurationPresent", "org.mp4parser.boxes.iso14496.part12.TrackRunBox", "", "", "", "boolean"));
    }

    @Override // org.mp4parser.support.a
    public void _parseDetails(ByteBuffer byteBuffer) {
        parseVersionAndFlags(byteBuffer);
        long x10 = zm.a.x(byteBuffer);
        if ((getFlags() & 1) == 1) {
            this.dataOffset = zm.a.l(zm.a.x(byteBuffer));
        } else {
            this.dataOffset = -1;
        }
        if ((getFlags() & 4) == 4) {
            this.firstSampleFlags = new SampleFlags(byteBuffer);
        }
        for (int i10 = 0; i10 < x10; i10++) {
            Entry entry = new Entry();
            if ((getFlags() & 256) == 256) {
                entry.sampleDuration = zm.a.x(byteBuffer);
            }
            if ((getFlags() & 512) == 512) {
                entry.sampleSize = zm.a.x(byteBuffer);
            }
            if ((getFlags() & 1024) == 1024) {
                entry.sampleFlags = new SampleFlags(byteBuffer);
            }
            if ((getFlags() & 2048) == 2048) {
                entry.sampleCompositionTimeOffset = byteBuffer.getInt();
            }
            this.entries.add(entry);
        }
    }

    @Override // org.mp4parser.support.a
    public void getContent(ByteBuffer byteBuffer) {
        writeVersionAndFlags(byteBuffer);
        byteBuffer.putInt(this.entries.size());
        int flags = getFlags();
        if ((flags & 1) == 1) {
            byteBuffer.putInt(this.dataOffset);
        }
        if ((flags & 4) == 4) {
            this.firstSampleFlags.getContent(byteBuffer);
        }
        for (Entry entry : this.entries) {
            if ((flags & 256) == 256) {
                byteBuffer.putInt((int) entry.sampleDuration);
            }
            if ((flags & 512) == 512) {
                byteBuffer.putInt((int) entry.sampleSize);
            }
            if ((flags & 1024) == 1024) {
                entry.sampleFlags.getContent(byteBuffer);
            }
            if ((flags & 2048) == 2048) {
                if (getVersion() == 0) {
                    byteBuffer.putInt((int) entry.sampleCompositionTimeOffset);
                } else {
                    byteBuffer.putInt((int) entry.sampleCompositionTimeOffset);
                }
            }
        }
    }

    @Override // org.mp4parser.support.a
    public long getContentSize() {
        int flags = getFlags();
        long j10 = (flags & 1) == 1 ? 12L : 8L;
        if ((flags & 4) == 4) {
            j10 += 4;
        }
        long j11 = (flags & 256) == 256 ? 4L : 0L;
        if ((flags & 512) == 512) {
            j11 += 4;
        }
        if ((flags & 1024) == 1024) {
            j11 += 4;
        }
        if ((flags & 2048) == 2048) {
            j11 += 4;
        }
        return (j11 * this.entries.size()) + j10;
    }

    public int getDataOffset() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_15, this, this));
        return this.dataOffset;
    }

    public List<Entry> getEntries() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_0, this, this));
        return this.entries;
    }

    public SampleFlags getFirstSampleFlags() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_17, this, this));
        return this.firstSampleFlags;
    }

    public long[] getSampleCompositionTimeOffsets() {
        C2959j b7 = tm.a.b(ajc$tjp_2, this, this);
        e.a().getClass();
        e.b(b7);
        if (!isSampleCompositionTimeOffsetPresent()) {
            return null;
        }
        int size = this.entries.size();
        long[] jArr = new long[size];
        for (int i10 = 0; i10 < size; i10++) {
            jArr[i10] = this.entries.get(i10).getSampleCompositionTimeOffset();
        }
        return jArr;
    }

    public long getSampleCount() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_3, this, this));
        return this.entries.size();
    }

    public boolean isDataOffsetPresent() {
        C2959j b7 = tm.a.b(ajc$tjp_4, this, this);
        e.a().getClass();
        e.b(b7);
        return (getFlags() & 1) == 1;
    }

    public boolean isFirstSampleFlagsPresent() {
        C2959j b7 = tm.a.b(ajc$tjp_6, this, this);
        e.a().getClass();
        e.b(b7);
        return (getFlags() & 4) == 4;
    }

    public boolean isSampleCompositionTimeOffsetPresent() {
        C2959j b7 = tm.a.b(ajc$tjp_13, this, this);
        e.a().getClass();
        e.b(b7);
        return (getFlags() & 2048) == 2048;
    }

    public boolean isSampleDurationPresent() {
        C2959j b7 = tm.a.b(ajc$tjp_9, this, this);
        e.a().getClass();
        e.b(b7);
        return (getFlags() & 256) == 256;
    }

    public boolean isSampleFlagsPresent() {
        C2959j b7 = tm.a.b(ajc$tjp_11, this, this);
        e.a().getClass();
        e.b(b7);
        return (getFlags() & 1024) == 1024;
    }

    public boolean isSampleSizePresent() {
        C2959j b7 = tm.a.b(ajc$tjp_7, this, this);
        e.a().getClass();
        e.b(b7);
        return (getFlags() & 512) == 512;
    }

    public void setDataOffset(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_16, this, this, new Integer(i10)));
        if (i10 == -1) {
            setFlags(getFlags() & 16777214);
        } else {
            setFlags(getFlags() | 1);
        }
        this.dataOffset = i10;
    }

    public void setDataOffsetPresent(boolean z5) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_5, this, this, new Boolean(z5)));
        if (z5) {
            setFlags(getFlags() | 1);
        } else {
            setFlags(getFlags() & 16777214);
        }
    }

    public void setEntries(List<Entry> list) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_1, this, this, list));
        this.entries = list;
    }

    public void setFirstSampleFlags(SampleFlags sampleFlags) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_18, this, this, sampleFlags));
        if (sampleFlags == null) {
            setFlags(getFlags() & 16777211);
        } else {
            setFlags(getFlags() | 4);
        }
        this.firstSampleFlags = sampleFlags;
    }

    public void setSampleCompositionTimeOffsetPresent(boolean z5) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_14, this, this, new Boolean(z5)));
        if (z5) {
            setFlags(getFlags() | 2048);
        } else {
            setFlags(getFlags() & 16775167);
        }
    }

    public void setSampleDurationPresent(boolean z5) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_10, this, this, new Boolean(z5)));
        if (z5) {
            setFlags(getFlags() | 256);
        } else {
            setFlags(getFlags() & 16776959);
        }
    }

    public void setSampleFlagsPresent(boolean z5) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_12, this, this, new Boolean(z5)));
        if (z5) {
            setFlags(getFlags() | 1024);
        } else {
            setFlags(getFlags() & 16776191);
        }
    }

    public void setSampleSizePresent(boolean z5) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_8, this, this, new Boolean(z5)));
        if (z5) {
            setFlags(getFlags() | 512);
        } else {
            setFlags(getFlags() & 16776703);
        }
    }

    public String toString() {
        StringBuilder h6 = AbstractC4307q.h(tm.a.b(ajc$tjp_19, this, this), "TrackRunBox{sampleCount=");
        h6.append(this.entries.size());
        h6.append(", dataOffset=");
        h6.append(this.dataOffset);
        h6.append(", dataOffsetPresent=");
        h6.append(isDataOffsetPresent());
        h6.append(", sampleSizePresent=");
        h6.append(isSampleSizePresent());
        h6.append(", sampleDurationPresent=");
        h6.append(isSampleDurationPresent());
        h6.append(", sampleFlagsPresentPresent=");
        h6.append(isSampleFlagsPresent());
        h6.append(", sampleCompositionTimeOffsetPresent=");
        h6.append(isSampleCompositionTimeOffsetPresent());
        h6.append(", firstSampleFlags=");
        h6.append(this.firstSampleFlags);
        h6.append('}');
        return h6.toString();
    }
}
