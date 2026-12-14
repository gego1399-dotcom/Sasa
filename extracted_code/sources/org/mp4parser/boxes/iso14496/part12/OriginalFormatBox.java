package org.mp4parser.boxes.iso14496.part12;

import java.nio.ByteBuffer;
import mi.AbstractC4307q;
import org.mp4parser.support.a;
import rm.f;

/* loaded from: classes4.dex */
public class OriginalFormatBox extends a {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final String TYPE = "frma";
    private static /* synthetic */ sm.a ajc$tjp_0;
    private static /* synthetic */ sm.a ajc$tjp_1;
    private static /* synthetic */ sm.a ajc$tjp_2;
    private String dataFormat;

    static {
        ajc$preClinit();
    }

    public OriginalFormatBox() {
        super(TYPE);
        this.dataFormat = "    ";
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("OriginalFormatBox.java", OriginalFormatBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("getDataFormat", "org.mp4parser.boxes.iso14496.part12.OriginalFormatBox", "", "", "", "java.lang.String"));
        ajc$tjp_1 = aVar.e(aVar.d("setDataFormat", "org.mp4parser.boxes.iso14496.part12.OriginalFormatBox", "java.lang.String", "dataFormat", "", "void"));
        ajc$tjp_2 = aVar.e(aVar.d("toString", "org.mp4parser.boxes.iso14496.part12.OriginalFormatBox", "", "", "", "java.lang.String"));
    }

    @Override // org.mp4parser.support.a
    public void _parseDetails(ByteBuffer byteBuffer) {
        this.dataFormat = zm.a.n(byteBuffer);
    }

    @Override // org.mp4parser.support.a
    public void getContent(ByteBuffer byteBuffer) {
        byteBuffer.put(f.b(this.dataFormat));
    }

    @Override // org.mp4parser.support.a
    public long getContentSize() {
        return 4L;
    }

    public String getDataFormat() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_0, this, this));
        return this.dataFormat;
    }

    public void setDataFormat(String str) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_1, this, this, str));
        this.dataFormat = str;
    }

    public String toString() {
        StringBuilder h6 = AbstractC4307q.h(tm.a.b(ajc$tjp_2, this, this), "OriginalFormatBox[dataFormat=");
        h6.append(getDataFormat());
        h6.append("]");
        return h6.toString();
    }
}
