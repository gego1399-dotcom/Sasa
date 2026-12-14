package org.mp4parser.boxes.iso14496.part12;

import com.adjust.sdk.Constants;
import j0.f;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import mi.AbstractC4307q;
import org.mp4parser.boxes.iso14496.part1.objectdescriptors.BitReaderBuffer;
import org.mp4parser.boxes.iso14496.part1.objectdescriptors.BitWriterBuffer;
import org.mp4parser.support.c;
import sm.a;

/* loaded from: classes4.dex */
public class SegmentIndexBox extends c {
    public static final String TYPE = "sidx";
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
    long earliestPresentationTime;
    List<Entry> entries;
    long firstOffset;
    long referenceId;
    int reserved;
    long timeScale;

    public static class Entry {
        byte referenceType;
        int referencedSize;
        int sapDeltaTime;
        byte sapType;
        byte startsWithSap;
        long subsegmentDuration;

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
            return this.referenceType == entry.referenceType && this.referencedSize == entry.referencedSize && this.sapDeltaTime == entry.sapDeltaTime && this.sapType == entry.sapType && this.startsWithSap == entry.startsWithSap && this.subsegmentDuration == entry.subsegmentDuration;
        }

        public byte getReferenceType() {
            return this.referenceType;
        }

        public int getReferencedSize() {
            return this.referencedSize;
        }

        public int getSapDeltaTime() {
            return this.sapDeltaTime;
        }

        public byte getSapType() {
            return this.sapType;
        }

        public byte getStartsWithSap() {
            return this.startsWithSap;
        }

        public long getSubsegmentDuration() {
            return this.subsegmentDuration;
        }

        public int hashCode() {
            int i10 = ((this.referenceType * 31) + this.referencedSize) * 31;
            long j10 = this.subsegmentDuration;
            return ((((((i10 + ((int) (j10 ^ (j10 >>> 32)))) * 31) + this.startsWithSap) * 31) + this.sapType) * 31) + this.sapDeltaTime;
        }

        public void setReferenceType(byte b7) {
            this.referenceType = b7;
        }

        public void setReferencedSize(int i10) {
            this.referencedSize = i10;
        }

        public void setSapDeltaTime(int i10) {
            this.sapDeltaTime = i10;
        }

        public void setSapType(byte b7) {
            this.sapType = b7;
        }

        public void setStartsWithSap(byte b7) {
            this.startsWithSap = b7;
        }

        public void setSubsegmentDuration(long j10) {
            this.subsegmentDuration = j10;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("Entry{referenceType=");
            sb2.append((int) this.referenceType);
            sb2.append(", referencedSize=");
            sb2.append(this.referencedSize);
            sb2.append(", subsegmentDuration=");
            sb2.append(this.subsegmentDuration);
            sb2.append(", startsWithSap=");
            sb2.append((int) this.startsWithSap);
            sb2.append(", sapType=");
            sb2.append((int) this.sapType);
            sb2.append(", sapDeltaTime=");
            return f.j(sb2, this.sapDeltaTime, '}');
        }

        public Entry(int i10, int i11, long j10, boolean z5, int i12, int i13) {
            this.referenceType = (byte) i10;
            this.referencedSize = i11;
            this.subsegmentDuration = j10;
            this.startsWithSap = z5 ? (byte) 1 : (byte) 0;
            this.sapType = (byte) i12;
            this.sapDeltaTime = i13;
        }
    }

    static {
        ajc$preClinit();
    }

    public SegmentIndexBox() {
        super(TYPE);
        this.entries = new ArrayList();
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("SegmentIndexBox.java", SegmentIndexBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("getEntries", "org.mp4parser.boxes.iso14496.part12.SegmentIndexBox", "", "", "", "java.util.List"));
        ajc$tjp_1 = aVar.e(aVar.d("setEntries", "org.mp4parser.boxes.iso14496.part12.SegmentIndexBox", "java.util.List", "entries", "", "void"));
        ajc$tjp_10 = aVar.e(aVar.d("getReserved", "org.mp4parser.boxes.iso14496.part12.SegmentIndexBox", "", "", "", "int"));
        ajc$tjp_11 = aVar.e(aVar.d("setReserved", "org.mp4parser.boxes.iso14496.part12.SegmentIndexBox", "int", "reserved", "", "void"));
        ajc$tjp_12 = aVar.e(aVar.d("toString", "org.mp4parser.boxes.iso14496.part12.SegmentIndexBox", "", "", "", "java.lang.String"));
        ajc$tjp_2 = aVar.e(aVar.d("getReferenceId", "org.mp4parser.boxes.iso14496.part12.SegmentIndexBox", "", "", "", Constants.LONG));
        ajc$tjp_3 = aVar.e(aVar.d("setReferenceId", "org.mp4parser.boxes.iso14496.part12.SegmentIndexBox", Constants.LONG, "referenceId", "", "void"));
        ajc$tjp_4 = aVar.e(aVar.d("getTimeScale", "org.mp4parser.boxes.iso14496.part12.SegmentIndexBox", "", "", "", Constants.LONG));
        ajc$tjp_5 = aVar.e(aVar.d("setTimeScale", "org.mp4parser.boxes.iso14496.part12.SegmentIndexBox", Constants.LONG, "timeScale", "", "void"));
        ajc$tjp_6 = aVar.e(aVar.d("getEarliestPresentationTime", "org.mp4parser.boxes.iso14496.part12.SegmentIndexBox", "", "", "", Constants.LONG));
        ajc$tjp_7 = aVar.e(aVar.d("setEarliestPresentationTime", "org.mp4parser.boxes.iso14496.part12.SegmentIndexBox", Constants.LONG, "earliestPresentationTime", "", "void"));
        ajc$tjp_8 = aVar.e(aVar.d("getFirstOffset", "org.mp4parser.boxes.iso14496.part12.SegmentIndexBox", "", "", "", Constants.LONG));
        ajc$tjp_9 = aVar.e(aVar.d("setFirstOffset", "org.mp4parser.boxes.iso14496.part12.SegmentIndexBox", Constants.LONG, "firstOffset", "", "void"));
    }

    @Override // org.mp4parser.support.a
    public void _parseDetails(ByteBuffer byteBuffer) {
        parseVersionAndFlags(byteBuffer);
        this.referenceId = zm.a.x(byteBuffer);
        this.timeScale = zm.a.x(byteBuffer);
        if (getVersion() == 0) {
            this.earliestPresentationTime = zm.a.x(byteBuffer);
            this.firstOffset = zm.a.x(byteBuffer);
        } else {
            this.earliestPresentationTime = zm.a.y(byteBuffer);
            this.firstOffset = zm.a.y(byteBuffer);
        }
        this.reserved = zm.a.u(byteBuffer);
        int u = zm.a.u(byteBuffer);
        for (int i10 = 0; i10 < u; i10++) {
            BitReaderBuffer bitReaderBuffer = new BitReaderBuffer(byteBuffer);
            Entry entry = new Entry();
            entry.setReferenceType((byte) bitReaderBuffer.readBits(1));
            entry.setReferencedSize(bitReaderBuffer.readBits(31));
            entry.setSubsegmentDuration(zm.a.x(byteBuffer));
            BitReaderBuffer bitReaderBuffer2 = new BitReaderBuffer(byteBuffer);
            entry.setStartsWithSap((byte) bitReaderBuffer2.readBits(1));
            entry.setSapType((byte) bitReaderBuffer2.readBits(3));
            entry.setSapDeltaTime(bitReaderBuffer2.readBits(28));
            this.entries.add(entry);
        }
    }

    @Override // org.mp4parser.support.a
    public void getContent(ByteBuffer byteBuffer) {
        writeVersionAndFlags(byteBuffer);
        byteBuffer.putInt((int) this.referenceId);
        byteBuffer.putInt((int) this.timeScale);
        if (getVersion() == 0) {
            byteBuffer.putInt((int) this.earliestPresentationTime);
            byteBuffer.putInt((int) this.firstOffset);
        } else {
            byteBuffer.putLong(this.earliestPresentationTime);
            byteBuffer.putLong(this.firstOffset);
        }
        zm.a.G(this.reserved, byteBuffer);
        zm.a.G(this.entries.size(), byteBuffer);
        for (Entry entry : this.entries) {
            BitWriterBuffer bitWriterBuffer = new BitWriterBuffer(byteBuffer);
            bitWriterBuffer.writeBits(entry.getReferenceType(), 1);
            bitWriterBuffer.writeBits(entry.getReferencedSize(), 31);
            byteBuffer.putInt((int) entry.getSubsegmentDuration());
            BitWriterBuffer bitWriterBuffer2 = new BitWriterBuffer(byteBuffer);
            bitWriterBuffer2.writeBits(entry.getStartsWithSap(), 1);
            bitWriterBuffer2.writeBits(entry.getSapType(), 3);
            bitWriterBuffer2.writeBits(entry.getSapDeltaTime(), 28);
        }
    }

    @Override // org.mp4parser.support.a
    public long getContentSize() {
        return (getVersion() == 0 ? 8 : 16) + 16 + (this.entries.size() * 12);
    }

    public long getEarliestPresentationTime() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_6, this, this));
        return this.earliestPresentationTime;
    }

    public List<Entry> getEntries() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_0, this, this));
        return this.entries;
    }

    public long getFirstOffset() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_8, this, this));
        return this.firstOffset;
    }

    public long getReferenceId() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_2, this, this));
        return this.referenceId;
    }

    public int getReserved() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_10, this, this));
        return this.reserved;
    }

    public long getTimeScale() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_4, this, this));
        return this.timeScale;
    }

    public void setEarliestPresentationTime(long j10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_7, this, this, new Long(j10)));
        this.earliestPresentationTime = j10;
    }

    public void setEntries(List<Entry> list) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_1, this, this, list));
        this.entries = list;
    }

    public void setFirstOffset(long j10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_9, this, this, new Long(j10)));
        this.firstOffset = j10;
    }

    public void setReferenceId(long j10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_3, this, this, new Long(j10)));
        this.referenceId = j10;
    }

    public void setReserved(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_11, this, this, new Integer(i10)));
        this.reserved = i10;
    }

    public void setTimeScale(long j10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_5, this, this, new Long(j10)));
        this.timeScale = j10;
    }

    public String toString() {
        StringBuilder h6 = AbstractC4307q.h(tm.a.b(ajc$tjp_12, this, this), "SegmentIndexBox{entries=");
        h6.append(this.entries);
        h6.append(", referenceId=");
        h6.append(this.referenceId);
        h6.append(", timeScale=");
        h6.append(this.timeScale);
        h6.append(", earliestPresentationTime=");
        h6.append(this.earliestPresentationTime);
        h6.append(", firstOffset=");
        h6.append(this.firstOffset);
        h6.append(", reserved=");
        return f.j(h6, this.reserved, '}');
    }
}
