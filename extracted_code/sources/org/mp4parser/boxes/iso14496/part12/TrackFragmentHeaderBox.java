package org.mp4parser.boxes.iso14496.part12;

import A.AbstractC0032a;
import com.adjust.sdk.Constants;
import de.C2959j;
import java.nio.ByteBuffer;
import mi.AbstractC4307q;
import org.mp4parser.support.c;
import org.mp4parser.support.e;
import sm.a;

/* loaded from: classes4.dex */
public class TrackFragmentHeaderBox extends c {
    public static final String TYPE = "tfhd";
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
    private static /* synthetic */ a ajc$tjp_20;
    private static /* synthetic */ a ajc$tjp_21;
    private static /* synthetic */ a ajc$tjp_3;
    private static /* synthetic */ a ajc$tjp_4;
    private static /* synthetic */ a ajc$tjp_5;
    private static /* synthetic */ a ajc$tjp_6;
    private static /* synthetic */ a ajc$tjp_7;
    private static /* synthetic */ a ajc$tjp_8;
    private static /* synthetic */ a ajc$tjp_9;
    private long baseDataOffset;
    private boolean defaultBaseIsMoof;
    private long defaultSampleDuration;
    private SampleFlags defaultSampleFlags;
    private long defaultSampleSize;
    private boolean durationIsEmpty;
    private long sampleDescriptionIndex;
    private long trackId;

    static {
        ajc$preClinit();
    }

    public TrackFragmentHeaderBox() {
        super(TYPE);
        this.baseDataOffset = -1L;
        this.defaultSampleDuration = -1L;
        this.defaultSampleSize = -1L;
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("TrackFragmentHeaderBox.java", TrackFragmentHeaderBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("hasBaseDataOffset", "org.mp4parser.boxes.iso14496.part12.TrackFragmentHeaderBox", "", "", "", "boolean"));
        ajc$tjp_1 = aVar.e(aVar.d("hasSampleDescriptionIndex", "org.mp4parser.boxes.iso14496.part12.TrackFragmentHeaderBox", "", "", "", "boolean"));
        ajc$tjp_10 = aVar.e(aVar.d("setSampleDescriptionIndex", "org.mp4parser.boxes.iso14496.part12.TrackFragmentHeaderBox", Constants.LONG, "sampleDescriptionIndex", "", "void"));
        ajc$tjp_11 = aVar.e(aVar.d("getDefaultSampleDuration", "org.mp4parser.boxes.iso14496.part12.TrackFragmentHeaderBox", "", "", "", Constants.LONG));
        ajc$tjp_12 = aVar.e(aVar.d("setDefaultSampleDuration", "org.mp4parser.boxes.iso14496.part12.TrackFragmentHeaderBox", Constants.LONG, "defaultSampleDuration", "", "void"));
        ajc$tjp_13 = aVar.e(aVar.d("getDefaultSampleSize", "org.mp4parser.boxes.iso14496.part12.TrackFragmentHeaderBox", "", "", "", Constants.LONG));
        ajc$tjp_14 = aVar.e(aVar.d("setDefaultSampleSize", "org.mp4parser.boxes.iso14496.part12.TrackFragmentHeaderBox", Constants.LONG, "defaultSampleSize", "", "void"));
        ajc$tjp_15 = aVar.e(aVar.d("getDefaultSampleFlags", "org.mp4parser.boxes.iso14496.part12.TrackFragmentHeaderBox", "", "", "", "org.mp4parser.boxes.iso14496.part12.SampleFlags"));
        ajc$tjp_16 = aVar.e(aVar.d("setDefaultSampleFlags", "org.mp4parser.boxes.iso14496.part12.TrackFragmentHeaderBox", "org.mp4parser.boxes.iso14496.part12.SampleFlags", "defaultSampleFlags", "", "void"));
        ajc$tjp_17 = aVar.e(aVar.d("isDurationIsEmpty", "org.mp4parser.boxes.iso14496.part12.TrackFragmentHeaderBox", "", "", "", "boolean"));
        ajc$tjp_18 = aVar.e(aVar.d("setDurationIsEmpty", "org.mp4parser.boxes.iso14496.part12.TrackFragmentHeaderBox", "boolean", "durationIsEmpty", "", "void"));
        ajc$tjp_19 = aVar.e(aVar.d("isDefaultBaseIsMoof", "org.mp4parser.boxes.iso14496.part12.TrackFragmentHeaderBox", "", "", "", "boolean"));
        ajc$tjp_2 = aVar.e(aVar.d("hasDefaultSampleDuration", "org.mp4parser.boxes.iso14496.part12.TrackFragmentHeaderBox", "", "", "", "boolean"));
        ajc$tjp_20 = aVar.e(aVar.d("setDefaultBaseIsMoof", "org.mp4parser.boxes.iso14496.part12.TrackFragmentHeaderBox", "boolean", "defaultBaseIsMoof", "", "void"));
        ajc$tjp_21 = aVar.e(aVar.d("toString", "org.mp4parser.boxes.iso14496.part12.TrackFragmentHeaderBox", "", "", "", "java.lang.String"));
        ajc$tjp_3 = aVar.e(aVar.d("hasDefaultSampleSize", "org.mp4parser.boxes.iso14496.part12.TrackFragmentHeaderBox", "", "", "", "boolean"));
        ajc$tjp_4 = aVar.e(aVar.d("hasDefaultSampleFlags", "org.mp4parser.boxes.iso14496.part12.TrackFragmentHeaderBox", "", "", "", "boolean"));
        ajc$tjp_5 = aVar.e(aVar.d("getTrackId", "org.mp4parser.boxes.iso14496.part12.TrackFragmentHeaderBox", "", "", "", Constants.LONG));
        ajc$tjp_6 = aVar.e(aVar.d("setTrackId", "org.mp4parser.boxes.iso14496.part12.TrackFragmentHeaderBox", Constants.LONG, "trackId", "", "void"));
        ajc$tjp_7 = aVar.e(aVar.d("getBaseDataOffset", "org.mp4parser.boxes.iso14496.part12.TrackFragmentHeaderBox", "", "", "", Constants.LONG));
        ajc$tjp_8 = aVar.e(aVar.d("setBaseDataOffset", "org.mp4parser.boxes.iso14496.part12.TrackFragmentHeaderBox", Constants.LONG, "baseDataOffset", "", "void"));
        ajc$tjp_9 = aVar.e(aVar.d("getSampleDescriptionIndex", "org.mp4parser.boxes.iso14496.part12.TrackFragmentHeaderBox", "", "", "", Constants.LONG));
    }

    @Override // org.mp4parser.support.a
    public void _parseDetails(ByteBuffer byteBuffer) {
        parseVersionAndFlags(byteBuffer);
        this.trackId = zm.a.x(byteBuffer);
        if ((getFlags() & 1) == 1) {
            this.baseDataOffset = zm.a.y(byteBuffer);
        }
        if ((getFlags() & 2) == 2) {
            this.sampleDescriptionIndex = zm.a.x(byteBuffer);
        }
        if ((getFlags() & 8) == 8) {
            this.defaultSampleDuration = zm.a.x(byteBuffer);
        }
        if ((getFlags() & 16) == 16) {
            this.defaultSampleSize = zm.a.x(byteBuffer);
        }
        if ((getFlags() & 32) == 32) {
            this.defaultSampleFlags = new SampleFlags(byteBuffer);
        }
        if ((getFlags() & 65536) == 65536) {
            this.durationIsEmpty = true;
        }
        if ((getFlags() & 131072) == 131072) {
            this.defaultBaseIsMoof = true;
        }
    }

    public long getBaseDataOffset() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_7, this, this));
        return this.baseDataOffset;
    }

    @Override // org.mp4parser.support.a
    public void getContent(ByteBuffer byteBuffer) {
        writeVersionAndFlags(byteBuffer);
        byteBuffer.putInt((int) this.trackId);
        if ((getFlags() & 1) == 1) {
            byteBuffer.putLong(getBaseDataOffset());
        }
        if ((getFlags() & 2) == 2) {
            byteBuffer.putInt((int) getSampleDescriptionIndex());
        }
        if ((getFlags() & 8) == 8) {
            byteBuffer.putInt((int) getDefaultSampleDuration());
        }
        if ((getFlags() & 16) == 16) {
            byteBuffer.putInt((int) getDefaultSampleSize());
        }
        if ((getFlags() & 32) == 32) {
            this.defaultSampleFlags.getContent(byteBuffer);
        }
    }

    @Override // org.mp4parser.support.a
    public long getContentSize() {
        int flags = getFlags();
        long j10 = (flags & 1) == 1 ? 16L : 8L;
        if ((flags & 2) == 2) {
            j10 += 4;
        }
        if ((flags & 8) == 8) {
            j10 += 4;
        }
        if ((flags & 16) == 16) {
            j10 += 4;
        }
        return (flags & 32) == 32 ? j10 + 4 : j10;
    }

    public long getDefaultSampleDuration() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_11, this, this));
        return this.defaultSampleDuration;
    }

    public SampleFlags getDefaultSampleFlags() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_15, this, this));
        return this.defaultSampleFlags;
    }

    public long getDefaultSampleSize() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_13, this, this));
        return this.defaultSampleSize;
    }

    public long getSampleDescriptionIndex() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_9, this, this));
        return this.sampleDescriptionIndex;
    }

    public long getTrackId() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_5, this, this));
        return this.trackId;
    }

    public boolean hasBaseDataOffset() {
        C2959j b7 = tm.a.b(ajc$tjp_0, this, this);
        e.a().getClass();
        e.b(b7);
        return (getFlags() & 1) != 0;
    }

    public boolean hasDefaultSampleDuration() {
        C2959j b7 = tm.a.b(ajc$tjp_2, this, this);
        e.a().getClass();
        e.b(b7);
        return (getFlags() & 8) != 0;
    }

    public boolean hasDefaultSampleFlags() {
        C2959j b7 = tm.a.b(ajc$tjp_4, this, this);
        e.a().getClass();
        e.b(b7);
        return (getFlags() & 32) != 0;
    }

    public boolean hasDefaultSampleSize() {
        C2959j b7 = tm.a.b(ajc$tjp_3, this, this);
        e.a().getClass();
        e.b(b7);
        return (getFlags() & 16) != 0;
    }

    public boolean hasSampleDescriptionIndex() {
        C2959j b7 = tm.a.b(ajc$tjp_1, this, this);
        e.a().getClass();
        e.b(b7);
        return (getFlags() & 2) != 0;
    }

    public boolean isDefaultBaseIsMoof() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_19, this, this));
        return this.defaultBaseIsMoof;
    }

    public boolean isDurationIsEmpty() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_17, this, this));
        return this.durationIsEmpty;
    }

    public void setBaseDataOffset(long j10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_8, this, this, new Long(j10)));
        if (j10 == -1) {
            setFlags(getFlags() & 2147483646);
        } else {
            setFlags(getFlags() | 1);
        }
        this.baseDataOffset = j10;
    }

    public void setDefaultBaseIsMoof(boolean z5) {
        C2959j c2 = tm.a.c(ajc$tjp_20, this, this, new Boolean(z5));
        e.a().getClass();
        e.b(c2);
        setFlags(getFlags() | 131072);
        this.defaultBaseIsMoof = z5;
    }

    public void setDefaultSampleDuration(long j10) {
        C2959j c2 = tm.a.c(ajc$tjp_12, this, this, new Long(j10));
        e.a().getClass();
        e.b(c2);
        setFlags(getFlags() | 8);
        this.defaultSampleDuration = j10;
    }

    public void setDefaultSampleFlags(SampleFlags sampleFlags) {
        C2959j c2 = tm.a.c(ajc$tjp_16, this, this, sampleFlags);
        e.a().getClass();
        e.b(c2);
        setFlags(getFlags() | 32);
        this.defaultSampleFlags = sampleFlags;
    }

    public void setDefaultSampleSize(long j10) {
        C2959j c2 = tm.a.c(ajc$tjp_14, this, this, new Long(j10));
        e.a().getClass();
        e.b(c2);
        setFlags(getFlags() | 16);
        this.defaultSampleSize = j10;
    }

    public void setDurationIsEmpty(boolean z5) {
        C2959j c2 = tm.a.c(ajc$tjp_18, this, this, new Boolean(z5));
        e.a().getClass();
        e.b(c2);
        setFlags(getFlags() | 65536);
        this.durationIsEmpty = z5;
    }

    public void setSampleDescriptionIndex(long j10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_10, this, this, new Long(j10)));
        if (j10 == -1) {
            setFlags(getFlags() & 2147483645);
        } else {
            setFlags(getFlags() | 2);
        }
        this.sampleDescriptionIndex = j10;
    }

    public void setTrackId(long j10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_6, this, this, new Long(j10)));
        this.trackId = j10;
    }

    public String toString() {
        StringBuilder h6 = AbstractC4307q.h(tm.a.b(ajc$tjp_21, this, this), "TrackFragmentHeaderBox{trackId=");
        h6.append(this.trackId);
        h6.append(", baseDataOffset=");
        h6.append(this.baseDataOffset);
        h6.append(", sampleDescriptionIndex=");
        h6.append(this.sampleDescriptionIndex);
        h6.append(", defaultSampleDuration=");
        h6.append(this.defaultSampleDuration);
        h6.append(", defaultSampleSize=");
        h6.append(this.defaultSampleSize);
        h6.append(", defaultSampleFlags=");
        h6.append(this.defaultSampleFlags);
        h6.append(", durationIsEmpty=");
        h6.append(this.durationIsEmpty);
        h6.append(", defaultBaseIsMoof=");
        return AbstractC0032a.h(h6, this.defaultBaseIsMoof, '}');
    }
}
