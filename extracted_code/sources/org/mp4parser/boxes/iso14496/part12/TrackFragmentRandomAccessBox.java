package org.mp4parser.boxes.iso14496.part12;

import Rh.C;
import com.adjust.sdk.Constants;
import h1.AbstractC3533l;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import mi.AbstractC4307q;
import org.mp4parser.support.c;
import sm.a;

/* loaded from: classes4.dex */
public class TrackFragmentRandomAccessBox extends c {
    public static final String TYPE = "tfra";
    private static /* synthetic */ a ajc$tjp_0;
    private static /* synthetic */ a ajc$tjp_1;
    private static /* synthetic */ a ajc$tjp_10;
    private static /* synthetic */ a ajc$tjp_11;
    private static /* synthetic */ a ajc$tjp_12;
    private static /* synthetic */ a ajc$tjp_2;
    private static /* synthetic */ a ajc$tjp_3;
    private static /* synthetic */ a ajc$tjp_4;
    private static /* synthetic */ a ajc$tjp_5;
    private static /* synthetic */ a ajc$tjp_6;
    private static /* synthetic */ a ajc$tjp_7;
    private static /* synthetic */ a ajc$tjp_8;
    private static /* synthetic */ a ajc$tjp_9;
    private List<Entry> entries;
    private int lengthSizeOfSampleNum;
    private int lengthSizeOfTrafNum;
    private int lengthSizeOfTrunNum;
    private int reserved;
    private long trackId;

    public static class Entry {
        private long moofOffset;
        private long sampleNumber;
        private long time;
        private long trafNumber;
        private long trunNumber;

        public Entry() {
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Entry entry = (Entry) obj;
            return this.moofOffset == entry.moofOffset && this.sampleNumber == entry.sampleNumber && this.time == entry.time && this.trafNumber == entry.trafNumber && this.trunNumber == entry.trunNumber;
        }

        public long getMoofOffset() {
            return this.moofOffset;
        }

        public long getSampleNumber() {
            return this.sampleNumber;
        }

        public long getTime() {
            return this.time;
        }

        public long getTrafNumber() {
            return this.trafNumber;
        }

        public long getTrunNumber() {
            return this.trunNumber;
        }

        public int hashCode() {
            long j10 = this.time;
            long j11 = this.moofOffset;
            int i10 = ((((int) (j10 ^ (j10 >>> 32))) * 31) + ((int) (j11 ^ (j11 >>> 32)))) * 31;
            long j12 = this.trafNumber;
            int i11 = (i10 + ((int) (j12 ^ (j12 >>> 32)))) * 31;
            long j13 = this.trunNumber;
            int i12 = (i11 + ((int) (j13 ^ (j13 >>> 32)))) * 31;
            long j14 = this.sampleNumber;
            return i12 + ((int) ((j14 >>> 32) ^ j14));
        }

        public void setMoofOffset(long j10) {
            this.moofOffset = j10;
        }

        public void setSampleNumber(long j10) {
            this.sampleNumber = j10;
        }

        public void setTime(long j10) {
            this.time = j10;
        }

        public void setTrafNumber(long j10) {
            this.trafNumber = j10;
        }

        public void setTrunNumber(long j10) {
            this.trunNumber = j10;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("Entry{time=");
            sb2.append(this.time);
            sb2.append(", moofOffset=");
            sb2.append(this.moofOffset);
            sb2.append(", trafNumber=");
            sb2.append(this.trafNumber);
            sb2.append(", trunNumber=");
            sb2.append(this.trunNumber);
            sb2.append(", sampleNumber=");
            return C.r(sb2, this.sampleNumber, '}');
        }

        public Entry(long j10, long j11, long j12, long j13, long j14) {
            this.moofOffset = j11;
            this.sampleNumber = j14;
            this.time = j10;
            this.trafNumber = j12;
            this.trunNumber = j13;
        }
    }

    static {
        ajc$preClinit();
    }

    public TrackFragmentRandomAccessBox() {
        super(TYPE);
        this.lengthSizeOfTrafNum = 2;
        this.lengthSizeOfTrunNum = 2;
        this.lengthSizeOfSampleNum = 2;
        this.entries = Collections.EMPTY_LIST;
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("TrackFragmentRandomAccessBox.java", TrackFragmentRandomAccessBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("getTrackId", "org.mp4parser.boxes.iso14496.part12.TrackFragmentRandomAccessBox", "", "", "", Constants.LONG));
        ajc$tjp_1 = aVar.e(aVar.d("setTrackId", "org.mp4parser.boxes.iso14496.part12.TrackFragmentRandomAccessBox", Constants.LONG, "trackId", "", "void"));
        ajc$tjp_10 = aVar.e(aVar.d("getEntries", "org.mp4parser.boxes.iso14496.part12.TrackFragmentRandomAccessBox", "", "", "", "java.util.List"));
        ajc$tjp_11 = aVar.e(aVar.d("setEntries", "org.mp4parser.boxes.iso14496.part12.TrackFragmentRandomAccessBox", "java.util.List", "entries", "", "void"));
        ajc$tjp_12 = aVar.e(aVar.d("toString", "org.mp4parser.boxes.iso14496.part12.TrackFragmentRandomAccessBox", "", "", "", "java.lang.String"));
        ajc$tjp_2 = aVar.e(aVar.d("getReserved", "org.mp4parser.boxes.iso14496.part12.TrackFragmentRandomAccessBox", "", "", "", "int"));
        ajc$tjp_3 = aVar.e(aVar.d("getLengthSizeOfTrafNum", "org.mp4parser.boxes.iso14496.part12.TrackFragmentRandomAccessBox", "", "", "", "int"));
        ajc$tjp_4 = aVar.e(aVar.d("setLengthSizeOfTrafNum", "org.mp4parser.boxes.iso14496.part12.TrackFragmentRandomAccessBox", "int", "lengthSizeOfTrafNum", "", "void"));
        ajc$tjp_5 = aVar.e(aVar.d("getLengthSizeOfTrunNum", "org.mp4parser.boxes.iso14496.part12.TrackFragmentRandomAccessBox", "", "", "", "int"));
        ajc$tjp_6 = aVar.e(aVar.d("setLengthSizeOfTrunNum", "org.mp4parser.boxes.iso14496.part12.TrackFragmentRandomAccessBox", "int", "lengthSizeOfTrunNum", "", "void"));
        ajc$tjp_7 = aVar.e(aVar.d("getLengthSizeOfSampleNum", "org.mp4parser.boxes.iso14496.part12.TrackFragmentRandomAccessBox", "", "", "", "int"));
        ajc$tjp_8 = aVar.e(aVar.d("setLengthSizeOfSampleNum", "org.mp4parser.boxes.iso14496.part12.TrackFragmentRandomAccessBox", "int", "lengthSizeOfSampleNum", "", "void"));
        ajc$tjp_9 = aVar.e(aVar.d("getNumberOfEntries", "org.mp4parser.boxes.iso14496.part12.TrackFragmentRandomAccessBox", "", "", "", Constants.LONG));
    }

    @Override // org.mp4parser.support.a
    public void _parseDetails(ByteBuffer byteBuffer) {
        parseVersionAndFlags(byteBuffer);
        this.trackId = zm.a.x(byteBuffer);
        long x10 = zm.a.x(byteBuffer);
        this.reserved = (int) (x10 >> 6);
        this.lengthSizeOfTrafNum = (((int) (63 & x10)) >> 4) + 1;
        this.lengthSizeOfTrunNum = (((int) (12 & x10)) >> 2) + 1;
        this.lengthSizeOfSampleNum = ((int) (x10 & 3)) + 1;
        long x11 = zm.a.x(byteBuffer);
        this.entries = new ArrayList();
        for (int i10 = 0; i10 < x11; i10++) {
            Entry entry = new Entry();
            if (getVersion() == 1) {
                entry.time = zm.a.y(byteBuffer);
                entry.moofOffset = zm.a.y(byteBuffer);
            } else {
                entry.time = zm.a.x(byteBuffer);
                entry.moofOffset = zm.a.x(byteBuffer);
            }
            entry.trafNumber = zm.a.m(this.lengthSizeOfTrafNum, byteBuffer);
            entry.trunNumber = zm.a.m(this.lengthSizeOfTrunNum, byteBuffer);
            entry.sampleNumber = zm.a.m(this.lengthSizeOfSampleNum, byteBuffer);
            this.entries.add(entry);
        }
    }

    @Override // org.mp4parser.support.a
    public void getContent(ByteBuffer byteBuffer) {
        writeVersionAndFlags(byteBuffer);
        byteBuffer.putInt((int) this.trackId);
        byteBuffer.putInt((int) ((this.reserved << 6) | (((this.lengthSizeOfTrafNum - 1) & 3) << 4) | (((this.lengthSizeOfTrunNum - 1) & 3) << 2) | ((this.lengthSizeOfSampleNum - 1) & 3)));
        byteBuffer.putInt(this.entries.size());
        for (Entry entry : this.entries) {
            if (getVersion() == 1) {
                byteBuffer.putLong(entry.time);
                byteBuffer.putLong(entry.moofOffset);
            } else {
                byteBuffer.putInt((int) entry.time);
                byteBuffer.putInt((int) entry.moofOffset);
            }
            zm.a.B(entry.trafNumber, byteBuffer, this.lengthSizeOfTrafNum);
            zm.a.B(entry.trunNumber, byteBuffer, this.lengthSizeOfTrunNum);
            zm.a.B(entry.sampleNumber, byteBuffer, this.lengthSizeOfSampleNum);
        }
    }

    @Override // org.mp4parser.support.a
    public long getContentSize() {
        return 16 + (getVersion() == 1 ? this.entries.size() * 16 : this.entries.size() * 8) + (this.entries.size() * this.lengthSizeOfTrafNum) + (this.entries.size() * this.lengthSizeOfTrunNum) + (this.entries.size() * this.lengthSizeOfSampleNum);
    }

    public List<Entry> getEntries() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_10, this, this));
        return Collections.unmodifiableList(this.entries);
    }

    public int getLengthSizeOfSampleNum() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_7, this, this));
        return this.lengthSizeOfSampleNum;
    }

    public int getLengthSizeOfTrafNum() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_3, this, this));
        return this.lengthSizeOfTrafNum;
    }

    public int getLengthSizeOfTrunNum() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_5, this, this));
        return this.lengthSizeOfTrunNum;
    }

    public long getNumberOfEntries() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_9, this, this));
        return this.entries.size();
    }

    public int getReserved() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_2, this, this));
        return this.reserved;
    }

    public long getTrackId() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_0, this, this));
        return this.trackId;
    }

    public void setEntries(List<Entry> list) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_11, this, this, list));
        this.entries = list;
    }

    public void setLengthSizeOfSampleNum(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_8, this, this, new Integer(i10)));
        this.lengthSizeOfSampleNum = i10;
    }

    public void setLengthSizeOfTrafNum(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_4, this, this, new Integer(i10)));
        this.lengthSizeOfTrafNum = i10;
    }

    public void setLengthSizeOfTrunNum(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_6, this, this, new Integer(i10)));
        this.lengthSizeOfTrunNum = i10;
    }

    public void setTrackId(long j10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_1, this, this, new Long(j10)));
        this.trackId = j10;
    }

    public String toString() {
        StringBuilder h6 = AbstractC4307q.h(tm.a.b(ajc$tjp_12, this, this), "TrackFragmentRandomAccessBox{trackId=");
        h6.append(this.trackId);
        h6.append(", entries=");
        return AbstractC3533l.k(h6, this.entries, '}');
    }
}
