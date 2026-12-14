package org.mp4parser.boxes.iso14496.part12;

import A.B;
import java.nio.ByteBuffer;
import mi.AbstractC4307q;
import org.mp4parser.support.c;
import sm.a;

/* loaded from: classes4.dex */
public class XmlBox extends c {
    public static final String TYPE = "xml ";
    private static /* synthetic */ a ajc$tjp_0;
    private static /* synthetic */ a ajc$tjp_1;
    private static /* synthetic */ a ajc$tjp_2;
    String xml;

    static {
        ajc$preClinit();
    }

    public XmlBox() {
        super(TYPE);
        this.xml = "";
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("XmlBox.java", XmlBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("getXml", "org.mp4parser.boxes.iso14496.part12.XmlBox", "", "", "", "java.lang.String"));
        ajc$tjp_1 = aVar.e(aVar.d("setXml", "org.mp4parser.boxes.iso14496.part12.XmlBox", "java.lang.String", "xml", "", "void"));
        ajc$tjp_2 = aVar.e(aVar.d("toString", "org.mp4parser.boxes.iso14496.part12.XmlBox", "", "", "", "java.lang.String"));
    }

    @Override // org.mp4parser.support.a
    public void _parseDetails(ByteBuffer byteBuffer) {
        parseVersionAndFlags(byteBuffer);
        this.xml = zm.a.s(byteBuffer.remaining(), byteBuffer);
    }

    @Override // org.mp4parser.support.a
    public void getContent(ByteBuffer byteBuffer) {
        writeVersionAndFlags(byteBuffer);
        byteBuffer.put(zm.a.e(this.xml));
    }

    @Override // org.mp4parser.support.a
    public long getContentSize() {
        return zm.a.A(this.xml) + 4;
    }

    public String getXml() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_0, this, this));
        return this.xml;
    }

    public void setXml(String str) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_1, this, this, str));
        this.xml = str;
    }

    public String toString() {
        return B.q(AbstractC4307q.h(tm.a.b(ajc$tjp_2, this, this), "XmlBox{xml='"), this.xml, "'}");
    }
}
