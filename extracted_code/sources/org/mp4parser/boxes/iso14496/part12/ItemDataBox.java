package org.mp4parser.boxes.iso14496.part12;

import java.nio.ByteBuffer;
import mi.AbstractC4307q;
import org.mp4parser.support.a;

/* loaded from: classes4.dex */
public class ItemDataBox extends a {
    public static final String TYPE = "idat";
    private static /* synthetic */ sm.a ajc$tjp_0;
    private static /* synthetic */ sm.a ajc$tjp_1;
    ByteBuffer data;

    static {
        ajc$preClinit();
    }

    public ItemDataBox() {
        super(TYPE);
        this.data = ByteBuffer.allocate(0);
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("ItemDataBox.java", ItemDataBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("getData", "org.mp4parser.boxes.iso14496.part12.ItemDataBox", "", "", "", "java.nio.ByteBuffer"));
        ajc$tjp_1 = aVar.e(aVar.d("setData", "org.mp4parser.boxes.iso14496.part12.ItemDataBox", "java.nio.ByteBuffer", "data", "", "void"));
    }

    @Override // org.mp4parser.support.a
    public void _parseDetails(ByteBuffer byteBuffer) {
        this.data = byteBuffer.slice();
        byteBuffer.position(byteBuffer.remaining() + byteBuffer.position());
    }

    @Override // org.mp4parser.support.a
    public void getContent(ByteBuffer byteBuffer) {
        byteBuffer.put(this.data);
    }

    @Override // org.mp4parser.support.a
    public long getContentSize() {
        return this.data.limit();
    }

    public ByteBuffer getData() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_0, this, this));
        return this.data;
    }

    public void setData(ByteBuffer byteBuffer) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_1, this, this, byteBuffer));
        this.data = byteBuffer;
    }
}
