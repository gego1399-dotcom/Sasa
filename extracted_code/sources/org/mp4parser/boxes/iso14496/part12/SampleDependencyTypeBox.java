package org.mp4parser.boxes.iso14496.part12;

import h1.AbstractC3533l;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import mi.AbstractC4307q;
import org.mp4parser.support.c;
import sm.a;

/* loaded from: classes4.dex */
public class SampleDependencyTypeBox extends c {
    public static final String TYPE = "sdtp";
    private static /* synthetic */ a ajc$tjp_0;
    private static /* synthetic */ a ajc$tjp_1;
    private static /* synthetic */ a ajc$tjp_2;
    private List<Entry> entries;

    public static class Entry {
        private int value;

        public Entry(int i10) {
            this.value = i10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && getClass() == obj.getClass() && this.value == ((Entry) obj).value;
        }

        public byte getIsLeading() {
            return (byte) ((this.value >> 6) & 3);
        }

        public byte getSampleDependsOn() {
            return (byte) ((this.value >> 4) & 3);
        }

        public byte getSampleHasRedundancy() {
            return (byte) (this.value & 3);
        }

        public byte getSampleIsDependedOn() {
            return (byte) ((this.value >> 2) & 3);
        }

        public int hashCode() {
            return this.value;
        }

        public void setIsLeading(int i10) {
            this.value = ((i10 & 3) << 6) | (this.value & 63);
        }

        public void setSampleDependsOn(int i10) {
            this.value = ((i10 & 3) << 4) | (this.value & 207);
        }

        public void setSampleHasRedundancy(int i10) {
            this.value = (i10 & 3) | (this.value & 252);
        }

        public void setSampleIsDependedOn(int i10) {
            this.value = ((i10 & 3) << 2) | (this.value & 243);
        }

        public String toString() {
            return "Entry{isLeading=" + ((int) getIsLeading()) + ", sampleDependsOn=" + ((int) getSampleDependsOn()) + ", sampleIsDependentOn=" + ((int) getSampleIsDependedOn()) + ", sampleHasRedundancy=" + ((int) getSampleHasRedundancy()) + '}';
        }
    }

    static {
        ajc$preClinit();
    }

    public SampleDependencyTypeBox() {
        super(TYPE);
        this.entries = new ArrayList();
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("SampleDependencyTypeBox.java", SampleDependencyTypeBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("getEntries", "org.mp4parser.boxes.iso14496.part12.SampleDependencyTypeBox", "", "", "", "java.util.List"));
        ajc$tjp_1 = aVar.e(aVar.d("setEntries", "org.mp4parser.boxes.iso14496.part12.SampleDependencyTypeBox", "java.util.List", "entries", "", "void"));
        ajc$tjp_2 = aVar.e(aVar.d("toString", "org.mp4parser.boxes.iso14496.part12.SampleDependencyTypeBox", "", "", "", "java.lang.String"));
    }

    @Override // org.mp4parser.support.a
    public void _parseDetails(ByteBuffer byteBuffer) {
        parseVersionAndFlags(byteBuffer);
        while (byteBuffer.remaining() > 0) {
            this.entries.add(new Entry(zm.a.a(byteBuffer.get())));
        }
    }

    @Override // org.mp4parser.support.a
    public void getContent(ByteBuffer byteBuffer) {
        writeVersionAndFlags(byteBuffer);
        Iterator<Entry> it = this.entries.iterator();
        while (it.hasNext()) {
            zm.a.J(it.next().value, byteBuffer);
        }
    }

    @Override // org.mp4parser.support.a
    public long getContentSize() {
        return this.entries.size() + 4;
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
        return AbstractC3533l.k(AbstractC4307q.h(tm.a.b(ajc$tjp_2, this, this), "SampleDependencyTypeBox{entries="), this.entries, '}');
    }
}
