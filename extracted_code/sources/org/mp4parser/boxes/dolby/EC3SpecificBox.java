package org.mp4parser.boxes.dolby;

import com.adjust.sdk.Constants;
import de.C2959j;
import j0.f;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import mi.AbstractC4307q;
import org.mp4parser.boxes.iso14496.part1.objectdescriptors.BitReaderBuffer;
import org.mp4parser.boxes.iso14496.part1.objectdescriptors.BitWriterBuffer;
import org.mp4parser.support.a;
import org.mp4parser.support.e;

/* loaded from: classes4.dex */
public class EC3SpecificBox extends a {
    public static final String TYPE = "dec3";
    private static /* synthetic */ sm.a ajc$tjp_0;
    private static /* synthetic */ sm.a ajc$tjp_1;
    private static /* synthetic */ sm.a ajc$tjp_2;
    private static /* synthetic */ sm.a ajc$tjp_3;
    private static /* synthetic */ sm.a ajc$tjp_4;
    private static /* synthetic */ sm.a ajc$tjp_5;
    private static /* synthetic */ sm.a ajc$tjp_6;
    private static /* synthetic */ sm.a ajc$tjp_7;
    private static /* synthetic */ sm.a ajc$tjp_8;
    int dataRate;
    List<Entry> entries;
    int numIndSub;

    public static class Entry {
        public int acmod;
        public int bsid;
        public int bsmod;
        public int chan_loc;
        public int fscod;
        public int lfeon;
        public int num_dep_sub;
        public int reserved;
        public int reserved2;

        public String toString() {
            StringBuilder sb2 = new StringBuilder("Entry{fscod=");
            sb2.append(this.fscod);
            sb2.append(", bsid=");
            sb2.append(this.bsid);
            sb2.append(", bsmod=");
            sb2.append(this.bsmod);
            sb2.append(", acmod=");
            sb2.append(this.acmod);
            sb2.append(", lfeon=");
            sb2.append(this.lfeon);
            sb2.append(", reserved=");
            sb2.append(this.reserved);
            sb2.append(", num_dep_sub=");
            sb2.append(this.num_dep_sub);
            sb2.append(", chan_loc=");
            sb2.append(this.chan_loc);
            sb2.append(", reserved2=");
            return f.j(sb2, this.reserved2, '}');
        }
    }

    static {
        ajc$preClinit();
    }

    public EC3SpecificBox() {
        super(TYPE);
        this.entries = new LinkedList();
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("EC3SpecificBox.java", EC3SpecificBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("getContentSize", "org.mp4parser.boxes.dolby.EC3SpecificBox", "", "", "", Constants.LONG));
        ajc$tjp_1 = aVar.e(aVar.d("getContent", "org.mp4parser.boxes.dolby.EC3SpecificBox", "java.nio.ByteBuffer", "byteBuffer", "", "void"));
        ajc$tjp_2 = aVar.e(aVar.d("getEntries", "org.mp4parser.boxes.dolby.EC3SpecificBox", "", "", "", "java.util.List"));
        ajc$tjp_3 = aVar.e(aVar.d("setEntries", "org.mp4parser.boxes.dolby.EC3SpecificBox", "java.util.List", "entries", "", "void"));
        ajc$tjp_4 = aVar.e(aVar.d("addEntry", "org.mp4parser.boxes.dolby.EC3SpecificBox", "org.mp4parser.boxes.dolby.EC3SpecificBox$Entry", "entry", "", "void"));
        ajc$tjp_5 = aVar.e(aVar.d("getDataRate", "org.mp4parser.boxes.dolby.EC3SpecificBox", "", "", "", "int"));
        ajc$tjp_6 = aVar.e(aVar.d("setDataRate", "org.mp4parser.boxes.dolby.EC3SpecificBox", "int", "dataRate", "", "void"));
        ajc$tjp_7 = aVar.e(aVar.d("getNumIndSub", "org.mp4parser.boxes.dolby.EC3SpecificBox", "", "", "", "int"));
        ajc$tjp_8 = aVar.e(aVar.d("setNumIndSub", "org.mp4parser.boxes.dolby.EC3SpecificBox", "int", "numIndSub", "", "void"));
    }

    @Override // org.mp4parser.support.a
    public void _parseDetails(ByteBuffer byteBuffer) {
        BitReaderBuffer bitReaderBuffer = new BitReaderBuffer(byteBuffer);
        this.dataRate = bitReaderBuffer.readBits(13);
        this.numIndSub = bitReaderBuffer.readBits(3) + 1;
        for (int i10 = 0; i10 < this.numIndSub; i10++) {
            Entry entry = new Entry();
            entry.fscod = bitReaderBuffer.readBits(2);
            entry.bsid = bitReaderBuffer.readBits(5);
            entry.bsmod = bitReaderBuffer.readBits(5);
            entry.acmod = bitReaderBuffer.readBits(3);
            entry.lfeon = bitReaderBuffer.readBits(1);
            entry.reserved = bitReaderBuffer.readBits(3);
            int readBits = bitReaderBuffer.readBits(4);
            entry.num_dep_sub = readBits;
            if (readBits > 0) {
                entry.chan_loc = bitReaderBuffer.readBits(9);
            } else {
                entry.reserved2 = bitReaderBuffer.readBits(1);
            }
            this.entries.add(entry);
        }
    }

    public void addEntry(Entry entry) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_4, this, this, entry));
        this.entries.add(entry);
    }

    @Override // org.mp4parser.support.a
    public void getContent(ByteBuffer byteBuffer) {
        C2959j c2 = tm.a.c(ajc$tjp_1, this, this, byteBuffer);
        e.a().getClass();
        e.b(c2);
        BitWriterBuffer bitWriterBuffer = new BitWriterBuffer(byteBuffer);
        bitWriterBuffer.writeBits(this.dataRate, 13);
        bitWriterBuffer.writeBits(this.entries.size() - 1, 3);
        for (Entry entry : this.entries) {
            bitWriterBuffer.writeBits(entry.fscod, 2);
            bitWriterBuffer.writeBits(entry.bsid, 5);
            bitWriterBuffer.writeBits(entry.bsmod, 5);
            bitWriterBuffer.writeBits(entry.acmod, 3);
            bitWriterBuffer.writeBits(entry.lfeon, 1);
            bitWriterBuffer.writeBits(entry.reserved, 3);
            bitWriterBuffer.writeBits(entry.num_dep_sub, 4);
            if (entry.num_dep_sub > 0) {
                bitWriterBuffer.writeBits(entry.chan_loc, 9);
            } else {
                bitWriterBuffer.writeBits(entry.reserved2, 1);
            }
        }
    }

    @Override // org.mp4parser.support.a
    public long getContentSize() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_0, this, this));
        Iterator<Entry> it = this.entries.iterator();
        long j10 = 2;
        while (it.hasNext()) {
            j10 += it.next().num_dep_sub > 0 ? 4L : 3L;
        }
        return j10;
    }

    public int getDataRate() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_5, this, this));
        return this.dataRate;
    }

    public List<Entry> getEntries() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_2, this, this));
        return this.entries;
    }

    public int getNumIndSub() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_7, this, this));
        return this.numIndSub;
    }

    public void setDataRate(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_6, this, this, new Integer(i10)));
        this.dataRate = i10;
    }

    public void setEntries(List<Entry> list) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_3, this, this, list));
        this.entries = list;
    }

    public void setNumIndSub(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_8, this, this, new Integer(i10)));
        this.numIndSub = i10;
    }
}
