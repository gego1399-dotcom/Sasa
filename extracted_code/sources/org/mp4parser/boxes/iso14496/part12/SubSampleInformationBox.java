package org.mp4parser.boxes.iso14496.part12;

import Rh.C;
import h1.AbstractC3533l;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import mi.AbstractC4307q;
import org.mp4parser.support.c;
import sm.a;

/* loaded from: classes4.dex */
public class SubSampleInformationBox extends c {
    public static final String TYPE = "subs";
    private static /* synthetic */ a ajc$tjp_0;
    private static /* synthetic */ a ajc$tjp_1;
    private static /* synthetic */ a ajc$tjp_2;
    private List<SubSampleEntry> entries;

    public static class SubSampleEntry {
        private long sampleDelta;
        private List<SubsampleEntry> subsampleEntries = new ArrayList();

        public static class SubsampleEntry {
            private int discardable;
            private long reserved;
            private int subsamplePriority;
            private long subsampleSize;

            public int getDiscardable() {
                return this.discardable;
            }

            public long getReserved() {
                return this.reserved;
            }

            public int getSubsamplePriority() {
                return this.subsamplePriority;
            }

            public long getSubsampleSize() {
                return this.subsampleSize;
            }

            public void setDiscardable(int i10) {
                this.discardable = i10;
            }

            public void setReserved(long j10) {
                this.reserved = j10;
            }

            public void setSubsamplePriority(int i10) {
                this.subsamplePriority = i10;
            }

            public void setSubsampleSize(long j10) {
                this.subsampleSize = j10;
            }

            public String toString() {
                StringBuilder sb2 = new StringBuilder("SubsampleEntry{subsampleSize=");
                sb2.append(this.subsampleSize);
                sb2.append(", subsamplePriority=");
                sb2.append(this.subsamplePriority);
                sb2.append(", discardable=");
                sb2.append(this.discardable);
                sb2.append(", reserved=");
                return C.r(sb2, this.reserved, '}');
            }
        }

        public long getSampleDelta() {
            return this.sampleDelta;
        }

        public int getSubsampleCount() {
            return this.subsampleEntries.size();
        }

        public List<SubsampleEntry> getSubsampleEntries() {
            return this.subsampleEntries;
        }

        public void setSampleDelta(long j10) {
            this.sampleDelta = j10;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("SampleEntry{sampleDelta=");
            sb2.append(this.sampleDelta);
            sb2.append(", subsampleCount=");
            sb2.append(this.subsampleEntries.size());
            sb2.append(", subsampleEntries=");
            return AbstractC3533l.k(sb2, this.subsampleEntries, '}');
        }
    }

    static {
        ajc$preClinit();
    }

    public SubSampleInformationBox() {
        super(TYPE);
        this.entries = new ArrayList();
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("SubSampleInformationBox.java", SubSampleInformationBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("getEntries", "org.mp4parser.boxes.iso14496.part12.SubSampleInformationBox", "", "", "", "java.util.List"));
        ajc$tjp_1 = aVar.e(aVar.d("setEntries", "org.mp4parser.boxes.iso14496.part12.SubSampleInformationBox", "java.util.List", "entries", "", "void"));
        ajc$tjp_2 = aVar.e(aVar.d("toString", "org.mp4parser.boxes.iso14496.part12.SubSampleInformationBox", "", "", "", "java.lang.String"));
    }

    @Override // org.mp4parser.support.a
    public void _parseDetails(ByteBuffer byteBuffer) {
        parseVersionAndFlags(byteBuffer);
        long x10 = zm.a.x(byteBuffer);
        for (int i10 = 0; i10 < x10; i10++) {
            SubSampleEntry subSampleEntry = new SubSampleEntry();
            subSampleEntry.setSampleDelta(zm.a.x(byteBuffer));
            int u = zm.a.u(byteBuffer);
            for (int i11 = 0; i11 < u; i11++) {
                SubSampleEntry.SubsampleEntry subsampleEntry = new SubSampleEntry.SubsampleEntry();
                subsampleEntry.setSubsampleSize(getVersion() == 1 ? zm.a.x(byteBuffer) : zm.a.u(byteBuffer));
                subsampleEntry.setSubsamplePriority(zm.a.a(byteBuffer.get()));
                subsampleEntry.setDiscardable(zm.a.a(byteBuffer.get()));
                subsampleEntry.setReserved(zm.a.x(byteBuffer));
                subSampleEntry.getSubsampleEntries().add(subsampleEntry);
            }
            this.entries.add(subSampleEntry);
        }
    }

    @Override // org.mp4parser.support.a
    public void getContent(ByteBuffer byteBuffer) {
        writeVersionAndFlags(byteBuffer);
        byteBuffer.putInt(this.entries.size());
        for (SubSampleEntry subSampleEntry : this.entries) {
            byteBuffer.putInt((int) subSampleEntry.getSampleDelta());
            zm.a.G(subSampleEntry.getSubsampleCount(), byteBuffer);
            for (SubSampleEntry.SubsampleEntry subsampleEntry : subSampleEntry.getSubsampleEntries()) {
                if (getVersion() == 1) {
                    byteBuffer.putInt((int) subsampleEntry.getSubsampleSize());
                } else {
                    zm.a.G(zm.a.l(subsampleEntry.getSubsampleSize()), byteBuffer);
                }
                byteBuffer.put((byte) (subsampleEntry.getSubsamplePriority() & 255));
                byteBuffer.put((byte) (subsampleEntry.getDiscardable() & 255));
                byteBuffer.putInt((int) subsampleEntry.getReserved());
            }
        }
    }

    @Override // org.mp4parser.support.a
    public long getContentSize() {
        long j10 = 8;
        for (SubSampleEntry subSampleEntry : this.entries) {
            j10 += 6;
            for (int i10 = 0; i10 < subSampleEntry.getSubsampleEntries().size(); i10++) {
                j10 = j10 + (getVersion() == 1 ? 4L : 2L) + 6;
            }
        }
        return j10;
    }

    public List<SubSampleEntry> getEntries() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_0, this, this));
        return this.entries;
    }

    public void setEntries(List<SubSampleEntry> list) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_1, this, this, list));
        this.entries = list;
    }

    public String toString() {
        StringBuilder h6 = AbstractC4307q.h(tm.a.b(ajc$tjp_2, this, this), "SubSampleInformationBox{entryCount=");
        h6.append(this.entries.size());
        h6.append(", entries=");
        return AbstractC3533l.k(h6, this.entries, '}');
    }
}
