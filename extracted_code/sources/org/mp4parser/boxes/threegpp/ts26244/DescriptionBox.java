package org.mp4parser.boxes.threegpp.ts26244;

import java.nio.ByteBuffer;
import mi.AbstractC4307q;
import org.mp4parser.support.c;
import sm.a;

/* loaded from: classes4.dex */
public class DescriptionBox extends c {
    public static final String TYPE = "dscp";
    private static /* synthetic */ a ajc$tjp_0;
    private static /* synthetic */ a ajc$tjp_1;
    private static /* synthetic */ a ajc$tjp_2;
    private static /* synthetic */ a ajc$tjp_3;
    private static /* synthetic */ a ajc$tjp_4;
    private String description;
    private String language;

    static {
        ajc$preClinit();
    }

    public DescriptionBox() {
        super(TYPE);
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("DescriptionBox.java", DescriptionBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("getLanguage", "org.mp4parser.boxes.threegpp.ts26244.DescriptionBox", "", "", "", "java.lang.String"));
        ajc$tjp_1 = aVar.e(aVar.d("setLanguage", "org.mp4parser.boxes.threegpp.ts26244.DescriptionBox", "java.lang.String", "language", "", "void"));
        ajc$tjp_2 = aVar.e(aVar.d("getDescription", "org.mp4parser.boxes.threegpp.ts26244.DescriptionBox", "", "", "", "java.lang.String"));
        ajc$tjp_3 = aVar.e(aVar.d("setDescription", "org.mp4parser.boxes.threegpp.ts26244.DescriptionBox", "java.lang.String", "description", "", "void"));
        ajc$tjp_4 = aVar.e(aVar.d("toString", "org.mp4parser.boxes.threegpp.ts26244.DescriptionBox", "", "", "", "java.lang.String"));
    }

    @Override // org.mp4parser.support.a
    public void _parseDetails(ByteBuffer byteBuffer) {
        parseVersionAndFlags(byteBuffer);
        this.language = zm.a.r(byteBuffer);
        this.description = zm.a.t(byteBuffer);
    }

    @Override // org.mp4parser.support.a
    public void getContent(ByteBuffer byteBuffer) {
        writeVersionAndFlags(byteBuffer);
        zm.a.F(byteBuffer, this.language);
        byteBuffer.put(zm.a.e(this.description));
        byteBuffer.put((byte) 0);
    }

    @Override // org.mp4parser.support.a
    public long getContentSize() {
        return zm.a.A(this.description) + 7;
    }

    public String getDescription() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_2, this, this));
        return this.description;
    }

    public String getLanguage() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_0, this, this));
        return this.language;
    }

    public void setDescription(String str) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_3, this, this, str));
        this.description = str;
    }

    public void setLanguage(String str) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_1, this, this, str));
        this.language = str;
    }

    public String toString() {
        StringBuilder h6 = AbstractC4307q.h(tm.a.b(ajc$tjp_4, this, this), "DescriptionBox[language=");
        h6.append(getLanguage());
        h6.append(";description=");
        h6.append(getDescription());
        h6.append("]");
        return h6.toString();
    }
}
