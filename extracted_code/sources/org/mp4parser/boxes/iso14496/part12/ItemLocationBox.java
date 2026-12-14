package org.mp4parser.boxes.iso14496.part12;

import Rh.C;
import h1.AbstractC3533l;
import java.nio.ByteBuffer;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import mi.AbstractC4307q;
import org.mp4parser.support.c;
import org.mp4parser.support.e;
import sm.a;

/* loaded from: classes4.dex */
public class ItemLocationBox extends c {
    public static final String TYPE = "iloc";
    private static /* synthetic */ a ajc$tjp_0;
    private static /* synthetic */ a ajc$tjp_1;
    private static /* synthetic */ a ajc$tjp_10;
    private static /* synthetic */ a ajc$tjp_11;
    private static /* synthetic */ a ajc$tjp_2;
    private static /* synthetic */ a ajc$tjp_3;
    private static /* synthetic */ a ajc$tjp_4;
    private static /* synthetic */ a ajc$tjp_5;
    private static /* synthetic */ a ajc$tjp_6;
    private static /* synthetic */ a ajc$tjp_7;
    private static /* synthetic */ a ajc$tjp_8;
    private static /* synthetic */ a ajc$tjp_9;
    public int baseOffsetSize;
    public int indexSize;
    public List<Item> items;
    public int lengthSize;
    public int offsetSize;

    static {
        ajc$preClinit();
    }

    public ItemLocationBox() {
        super(TYPE);
        this.offsetSize = 8;
        this.lengthSize = 8;
        this.baseOffsetSize = 8;
        this.indexSize = 0;
        this.items = new LinkedList();
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("ItemLocationBox.java", ItemLocationBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("getOffsetSize", "org.mp4parser.boxes.iso14496.part12.ItemLocationBox", "", "", "", "int"));
        ajc$tjp_1 = aVar.e(aVar.d("setOffsetSize", "org.mp4parser.boxes.iso14496.part12.ItemLocationBox", "int", "offsetSize", "", "void"));
        ajc$tjp_10 = aVar.e(aVar.d("createItem", "org.mp4parser.boxes.iso14496.part12.ItemLocationBox", "int:int:int:long:java.util.List", "itemId:constructionMethod:dataReferenceIndex:baseOffset:extents", "", "org.mp4parser.boxes.iso14496.part12.ItemLocationBox$Item"));
        ajc$tjp_11 = aVar.e(aVar.d("createExtent", "org.mp4parser.boxes.iso14496.part12.ItemLocationBox", "long:long:long", "extentOffset:extentLength:extentIndex", "", "org.mp4parser.boxes.iso14496.part12.ItemLocationBox$Extent"));
        ajc$tjp_2 = aVar.e(aVar.d("getLengthSize", "org.mp4parser.boxes.iso14496.part12.ItemLocationBox", "", "", "", "int"));
        ajc$tjp_3 = aVar.e(aVar.d("setLengthSize", "org.mp4parser.boxes.iso14496.part12.ItemLocationBox", "int", "lengthSize", "", "void"));
        ajc$tjp_4 = aVar.e(aVar.d("getBaseOffsetSize", "org.mp4parser.boxes.iso14496.part12.ItemLocationBox", "", "", "", "int"));
        ajc$tjp_5 = aVar.e(aVar.d("setBaseOffsetSize", "org.mp4parser.boxes.iso14496.part12.ItemLocationBox", "int", "baseOffsetSize", "", "void"));
        ajc$tjp_6 = aVar.e(aVar.d("getIndexSize", "org.mp4parser.boxes.iso14496.part12.ItemLocationBox", "", "", "", "int"));
        ajc$tjp_7 = aVar.e(aVar.d("setIndexSize", "org.mp4parser.boxes.iso14496.part12.ItemLocationBox", "int", "indexSize", "", "void"));
        ajc$tjp_8 = aVar.e(aVar.d("getItems", "org.mp4parser.boxes.iso14496.part12.ItemLocationBox", "", "", "", "java.util.List"));
        ajc$tjp_9 = aVar.e(aVar.d("setItems", "org.mp4parser.boxes.iso14496.part12.ItemLocationBox", "java.util.List", "items", "", "void"));
    }

    @Override // org.mp4parser.support.a
    public void _parseDetails(ByteBuffer byteBuffer) {
        parseVersionAndFlags(byteBuffer);
        int z5 = zm.a.z(byteBuffer);
        this.offsetSize = z5 >>> 4;
        this.lengthSize = z5 & 15;
        int a2 = zm.a.a(byteBuffer.get());
        this.baseOffsetSize = a2 >>> 4;
        if (getVersion() == 1) {
            this.indexSize = a2 & 15;
        }
        int u = zm.a.u(byteBuffer);
        for (int i10 = 0; i10 < u; i10++) {
            this.items.add(new Item(byteBuffer));
        }
    }

    public Extent createExtent(long j10, long j11, long j12) {
        new Long(j10);
        new Long(j11);
        new Long(j12);
        Hashtable hashtable = tm.a.f55272b;
        e.a().getClass();
        if (!isParsed()) {
            parseDetails();
        }
        return new Extent(j10, j11, j12);
    }

    public Item createItem(int i10, int i11, int i12, long j10, List<Extent> list) {
        new Integer(i10);
        new Integer(i11);
        new Integer(i12);
        new Long(j10);
        Hashtable hashtable = tm.a.f55272b;
        e.a().getClass();
        if (!isParsed()) {
            parseDetails();
        }
        return new Item(i10, i11, i12, j10, list);
    }

    public int getBaseOffsetSize() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_4, this, this));
        return this.baseOffsetSize;
    }

    @Override // org.mp4parser.support.a
    public void getContent(ByteBuffer byteBuffer) {
        writeVersionAndFlags(byteBuffer);
        zm.a.J((this.offsetSize << 4) | this.lengthSize, byteBuffer);
        if (getVersion() == 1) {
            byteBuffer.put((byte) (((this.baseOffsetSize << 4) | this.indexSize) & 255));
        } else {
            byteBuffer.put((byte) ((this.baseOffsetSize << 4) & 255));
        }
        zm.a.G(this.items.size(), byteBuffer);
        Iterator<Item> it = this.items.iterator();
        while (it.hasNext()) {
            it.next().getContent(byteBuffer);
        }
    }

    @Override // org.mp4parser.support.a
    public long getContentSize() {
        long j10 = 8;
        while (this.items.iterator().hasNext()) {
            j10 += r0.next().getSize();
        }
        return j10;
    }

    public int getIndexSize() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_6, this, this));
        return this.indexSize;
    }

    public List<Item> getItems() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_8, this, this));
        return this.items;
    }

    public int getLengthSize() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_2, this, this));
        return this.lengthSize;
    }

    public int getOffsetSize() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_0, this, this));
        return this.offsetSize;
    }

    public void setBaseOffsetSize(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_5, this, this, new Integer(i10)));
        this.baseOffsetSize = i10;
    }

    public void setIndexSize(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_7, this, this, new Integer(i10)));
        this.indexSize = i10;
    }

    public void setItems(List<Item> list) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_9, this, this, list));
        this.items = list;
    }

    public void setLengthSize(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_3, this, this, new Integer(i10)));
        this.lengthSize = i10;
    }

    public void setOffsetSize(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_1, this, this, new Integer(i10)));
        this.offsetSize = i10;
    }

    public class Extent {
        public long extentIndex;
        public long extentLength;
        public long extentOffset;

        public Extent(long j10, long j11, long j12) {
            this.extentOffset = j10;
            this.extentLength = j11;
            this.extentIndex = j12;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Extent extent = (Extent) obj;
            return this.extentIndex == extent.extentIndex && this.extentLength == extent.extentLength && this.extentOffset == extent.extentOffset;
        }

        public void getContent(ByteBuffer byteBuffer) {
            int i10;
            if (ItemLocationBox.this.getVersion() == 1 && (i10 = ItemLocationBox.this.indexSize) > 0) {
                zm.a.B(this.extentIndex, byteBuffer, i10);
            }
            zm.a.B(this.extentOffset, byteBuffer, ItemLocationBox.this.offsetSize);
            zm.a.B(this.extentLength, byteBuffer, ItemLocationBox.this.lengthSize);
        }

        public int getSize() {
            ItemLocationBox itemLocationBox = ItemLocationBox.this;
            int i10 = itemLocationBox.indexSize;
            if (i10 <= 0) {
                i10 = 0;
            }
            return i10 + itemLocationBox.offsetSize + itemLocationBox.lengthSize;
        }

        public int hashCode() {
            long j10 = this.extentOffset;
            long j11 = this.extentLength;
            int i10 = ((((int) (j10 ^ (j10 >>> 32))) * 31) + ((int) (j11 ^ (j11 >>> 32)))) * 31;
            long j12 = this.extentIndex;
            return i10 + ((int) ((j12 >>> 32) ^ j12));
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("Extent{extentOffset=");
            sb2.append(this.extentOffset);
            sb2.append(", extentLength=");
            sb2.append(this.extentLength);
            sb2.append(", extentIndex=");
            return C.r(sb2, this.extentIndex, '}');
        }

        public Extent(ByteBuffer byteBuffer) {
            int i10;
            if (ItemLocationBox.this.getVersion() == 1 && (i10 = ItemLocationBox.this.indexSize) > 0) {
                this.extentIndex = zm.a.m(i10, byteBuffer);
            }
            this.extentOffset = zm.a.m(ItemLocationBox.this.offsetSize, byteBuffer);
            this.extentLength = zm.a.m(ItemLocationBox.this.lengthSize, byteBuffer);
        }
    }

    public Extent createExtent(ByteBuffer byteBuffer) {
        return new Extent(byteBuffer);
    }

    public Item createItem(ByteBuffer byteBuffer) {
        return new Item(byteBuffer);
    }

    public class Item {
        public long baseOffset;
        public int constructionMethod;
        public int dataReferenceIndex;
        public List<Extent> extents;
        public int itemId;

        public Item(ByteBuffer byteBuffer) {
            this.extents = new LinkedList();
            this.itemId = zm.a.u(byteBuffer);
            if (ItemLocationBox.this.getVersion() == 1) {
                this.constructionMethod = zm.a.u(byteBuffer) & 15;
            }
            this.dataReferenceIndex = zm.a.u(byteBuffer);
            int i10 = ItemLocationBox.this.baseOffsetSize;
            if (i10 > 0) {
                this.baseOffset = zm.a.m(i10, byteBuffer);
            } else {
                this.baseOffset = 0L;
            }
            int u = zm.a.u(byteBuffer);
            for (int i11 = 0; i11 < u; i11++) {
                this.extents.add(ItemLocationBox.this.new Extent(byteBuffer));
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Item item = (Item) obj;
            if (this.baseOffset != item.baseOffset || this.constructionMethod != item.constructionMethod || this.dataReferenceIndex != item.dataReferenceIndex || this.itemId != item.itemId) {
                return false;
            }
            List<Extent> list = this.extents;
            List<Extent> list2 = item.extents;
            return list == null ? list2 == null : list.equals(list2);
        }

        public void getContent(ByteBuffer byteBuffer) {
            zm.a.G(this.itemId, byteBuffer);
            if (ItemLocationBox.this.getVersion() == 1) {
                zm.a.G(this.constructionMethod, byteBuffer);
            }
            zm.a.G(this.dataReferenceIndex, byteBuffer);
            int i10 = ItemLocationBox.this.baseOffsetSize;
            if (i10 > 0) {
                zm.a.B(this.baseOffset, byteBuffer, i10);
            }
            zm.a.G(this.extents.size(), byteBuffer);
            Iterator<Extent> it = this.extents.iterator();
            while (it.hasNext()) {
                it.next().getContent(byteBuffer);
            }
        }

        public int getSize() {
            int i10 = (ItemLocationBox.this.getVersion() == 1 ? 4 : 2) + 2 + ItemLocationBox.this.baseOffsetSize + 2;
            Iterator<Extent> it = this.extents.iterator();
            while (it.hasNext()) {
                i10 += it.next().getSize();
            }
            return i10;
        }

        public int hashCode() {
            int i10 = ((((this.itemId * 31) + this.constructionMethod) * 31) + this.dataReferenceIndex) * 31;
            long j10 = this.baseOffset;
            int i11 = (i10 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
            List<Extent> list = this.extents;
            return i11 + (list != null ? list.hashCode() : 0);
        }

        public void setBaseOffset(long j10) {
            this.baseOffset = j10;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("Item{baseOffset=");
            sb2.append(this.baseOffset);
            sb2.append(", itemId=");
            sb2.append(this.itemId);
            sb2.append(", constructionMethod=");
            sb2.append(this.constructionMethod);
            sb2.append(", dataReferenceIndex=");
            sb2.append(this.dataReferenceIndex);
            sb2.append(", extents=");
            return AbstractC3533l.k(sb2, this.extents, '}');
        }

        public Item(int i10, int i11, int i12, long j10, List<Extent> list) {
            new LinkedList();
            this.itemId = i10;
            this.constructionMethod = i11;
            this.dataReferenceIndex = i12;
            this.baseOffset = j10;
            this.extents = list;
        }
    }
}
