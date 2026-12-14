package org.mp4parser.boxes;

import Rh.C;
import java.nio.ByteBuffer;
import mi.AbstractC4307q;
import org.mp4parser.support.a;

/* loaded from: classes4.dex */
public class UnknownBox extends a {
    private static /* synthetic */ sm.a ajc$tjp_0;
    private static /* synthetic */ sm.a ajc$tjp_1;
    private static /* synthetic */ sm.a ajc$tjp_2;
    ByteBuffer data;

    static {
        ajc$preClinit();
    }

    public UnknownBox(String str) {
        super(str);
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("UnknownBox.java", UnknownBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("getData", "org.mp4parser.boxes.UnknownBox", "", "", "", "java.nio.ByteBuffer"));
        ajc$tjp_1 = aVar.e(aVar.d("setData", "org.mp4parser.boxes.UnknownBox", "java.nio.ByteBuffer", "data", "", "void"));
        ajc$tjp_2 = aVar.e(aVar.d("toString", "org.mp4parser.boxes.UnknownBox", "", "", "", "java.lang.String"));
    }

    @Override // org.mp4parser.support.a
    public void _parseDetails(ByteBuffer byteBuffer) {
        this.data = byteBuffer;
        byteBuffer.position(byteBuffer.remaining() + byteBuffer.position());
    }

    @Override // org.mp4parser.support.a
    public void getContent(ByteBuffer byteBuffer) {
        this.data.rewind();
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

    public String toString() {
        return C.s(AbstractC4307q.h(tm.a.b(ajc$tjp_2, this, this), "UnknownBox{type="), this.type, '}');
    }
}
