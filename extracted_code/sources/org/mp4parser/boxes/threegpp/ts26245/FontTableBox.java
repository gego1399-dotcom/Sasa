package org.mp4parser.boxes.threegpp.ts26245;

import A.B;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import mi.AbstractC4307q;
import org.mp4parser.support.a;

/* loaded from: classes4.dex */
public class FontTableBox extends a {
    public static final String TYPE = "ftab";
    private static /* synthetic */ sm.a ajc$tjp_0;
    private static /* synthetic */ sm.a ajc$tjp_1;
    List<FontRecord> entries;

    public static class FontRecord {
        int fontId;
        String fontname;

        public FontRecord() {
        }

        public void getContent(ByteBuffer byteBuffer) {
            zm.a.G(this.fontId, byteBuffer);
            byteBuffer.put((byte) (this.fontname.length() & 255));
            byteBuffer.put(zm.a.e(this.fontname));
        }

        public int getSize() {
            return zm.a.A(this.fontname) + 3;
        }

        public void parse(ByteBuffer byteBuffer) {
            this.fontId = zm.a.u(byteBuffer);
            this.fontname = zm.a.s(zm.a.a(byteBuffer.get()), byteBuffer);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("FontRecord{fontId=");
            sb2.append(this.fontId);
            sb2.append(", fontname='");
            return B.q(sb2, this.fontname, "'}");
        }

        public FontRecord(int i10, String str) {
            this.fontId = i10;
            this.fontname = str;
        }
    }

    static {
        ajc$preClinit();
    }

    public FontTableBox() {
        super(TYPE);
        this.entries = new LinkedList();
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("FontTableBox.java", FontTableBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("getEntries", "org.mp4parser.boxes.threegpp.ts26245.FontTableBox", "", "", "", "java.util.List"));
        ajc$tjp_1 = aVar.e(aVar.d("setEntries", "org.mp4parser.boxes.threegpp.ts26245.FontTableBox", "java.util.List", "entries", "", "void"));
    }

    @Override // org.mp4parser.support.a
    public void _parseDetails(ByteBuffer byteBuffer) {
        int u = zm.a.u(byteBuffer);
        for (int i10 = 0; i10 < u; i10++) {
            FontRecord fontRecord = new FontRecord();
            fontRecord.parse(byteBuffer);
            this.entries.add(fontRecord);
        }
    }

    @Override // org.mp4parser.support.a
    public void getContent(ByteBuffer byteBuffer) {
        zm.a.G(this.entries.size(), byteBuffer);
        Iterator<FontRecord> it = this.entries.iterator();
        while (it.hasNext()) {
            it.next().getContent(byteBuffer);
        }
    }

    @Override // org.mp4parser.support.a
    public long getContentSize() {
        Iterator<FontRecord> it = this.entries.iterator();
        int i10 = 2;
        while (it.hasNext()) {
            i10 += it.next().getSize();
        }
        return i10;
    }

    public List<FontRecord> getEntries() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_0, this, this));
        return this.entries;
    }

    public void setEntries(List<FontRecord> list) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_1, this, this, list));
        this.entries = list;
    }
}
