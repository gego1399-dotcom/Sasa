package org.mp4parser.boxes.threegpp.ts26244;

import java.nio.ByteBuffer;
import mi.AbstractC4307q;
import org.mp4parser.support.c;
import rm.f;
import sm.a;

/* loaded from: classes4.dex */
public class ClassificationBox extends c {
    public static final String TYPE = "clsf";
    private static /* synthetic */ a ajc$tjp_0;
    private static /* synthetic */ a ajc$tjp_1;
    private static /* synthetic */ a ajc$tjp_2;
    private static /* synthetic */ a ajc$tjp_3;
    private static /* synthetic */ a ajc$tjp_4;
    private static /* synthetic */ a ajc$tjp_5;
    private static /* synthetic */ a ajc$tjp_6;
    private static /* synthetic */ a ajc$tjp_7;
    private static /* synthetic */ a ajc$tjp_8;
    private String classificationEntity;
    private String classificationInfo;
    private int classificationTableIndex;
    private String language;

    static {
        ajc$preClinit();
    }

    public ClassificationBox() {
        super(TYPE);
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("ClassificationBox.java", ClassificationBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("getLanguage", "org.mp4parser.boxes.threegpp.ts26244.ClassificationBox", "", "", "", "java.lang.String"));
        ajc$tjp_1 = aVar.e(aVar.d("setLanguage", "org.mp4parser.boxes.threegpp.ts26244.ClassificationBox", "java.lang.String", "language", "", "void"));
        ajc$tjp_2 = aVar.e(aVar.d("getClassificationEntity", "org.mp4parser.boxes.threegpp.ts26244.ClassificationBox", "", "", "", "java.lang.String"));
        ajc$tjp_3 = aVar.e(aVar.d("setClassificationEntity", "org.mp4parser.boxes.threegpp.ts26244.ClassificationBox", "java.lang.String", "classificationEntity", "", "void"));
        ajc$tjp_4 = aVar.e(aVar.d("getClassificationTableIndex", "org.mp4parser.boxes.threegpp.ts26244.ClassificationBox", "", "", "", "int"));
        ajc$tjp_5 = aVar.e(aVar.d("setClassificationTableIndex", "org.mp4parser.boxes.threegpp.ts26244.ClassificationBox", "int", "classificationTableIndex", "", "void"));
        ajc$tjp_6 = aVar.e(aVar.d("getClassificationInfo", "org.mp4parser.boxes.threegpp.ts26244.ClassificationBox", "", "", "", "java.lang.String"));
        ajc$tjp_7 = aVar.e(aVar.d("setClassificationInfo", "org.mp4parser.boxes.threegpp.ts26244.ClassificationBox", "java.lang.String", "classificationInfo", "", "void"));
        ajc$tjp_8 = aVar.e(aVar.d("toString", "org.mp4parser.boxes.threegpp.ts26244.ClassificationBox", "", "", "", "java.lang.String"));
    }

    @Override // org.mp4parser.support.a
    public void _parseDetails(ByteBuffer byteBuffer) {
        parseVersionAndFlags(byteBuffer);
        byte[] bArr = new byte[4];
        byteBuffer.get(bArr);
        this.classificationEntity = f.a(bArr);
        this.classificationTableIndex = zm.a.u(byteBuffer);
        this.language = zm.a.r(byteBuffer);
        this.classificationInfo = zm.a.t(byteBuffer);
    }

    public String getClassificationEntity() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_2, this, this));
        return this.classificationEntity;
    }

    public String getClassificationInfo() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_6, this, this));
        return this.classificationInfo;
    }

    public int getClassificationTableIndex() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_4, this, this));
        return this.classificationTableIndex;
    }

    @Override // org.mp4parser.support.a
    public void getContent(ByteBuffer byteBuffer) {
        byteBuffer.put(f.b(this.classificationEntity));
        zm.a.G(this.classificationTableIndex, byteBuffer);
        zm.a.F(byteBuffer, this.language);
        byteBuffer.put(zm.a.e(this.classificationInfo));
        byteBuffer.put((byte) 0);
    }

    @Override // org.mp4parser.support.a
    public long getContentSize() {
        return zm.a.A(this.classificationInfo) + 9;
    }

    public String getLanguage() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_0, this, this));
        return this.language;
    }

    public void setClassificationEntity(String str) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_3, this, this, str));
        this.classificationEntity = str;
    }

    public void setClassificationInfo(String str) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_7, this, this, str));
        this.classificationInfo = str;
    }

    public void setClassificationTableIndex(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_5, this, this, new Integer(i10)));
        this.classificationTableIndex = i10;
    }

    public void setLanguage(String str) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_1, this, this, str));
        this.language = str;
    }

    public String toString() {
        StringBuilder h6 = AbstractC4307q.h(tm.a.b(ajc$tjp_8, this, this), "ClassificationBox[language=");
        h6.append(getLanguage());
        h6.append("classificationEntity=");
        h6.append(getClassificationEntity());
        h6.append(";classificationTableIndex=");
        h6.append(getClassificationTableIndex());
        h6.append(";language=");
        h6.append(getLanguage());
        h6.append(";classificationInfo=");
        h6.append(getClassificationInfo());
        h6.append("]");
        return h6.toString();
    }
}
