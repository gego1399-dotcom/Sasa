package org.mp4parser.boxes.threegpp.ts26244;

import java.nio.ByteBuffer;
import mi.AbstractC4307q;
import org.mp4parser.support.c;
import rm.f;
import sm.a;

/* loaded from: classes4.dex */
public class RatingBox extends c {
    public static final String TYPE = "rtng";
    private static /* synthetic */ a ajc$tjp_0;
    private static /* synthetic */ a ajc$tjp_1;
    private static /* synthetic */ a ajc$tjp_2;
    private static /* synthetic */ a ajc$tjp_3;
    private static /* synthetic */ a ajc$tjp_4;
    private static /* synthetic */ a ajc$tjp_5;
    private static /* synthetic */ a ajc$tjp_6;
    private static /* synthetic */ a ajc$tjp_7;
    private static /* synthetic */ a ajc$tjp_8;
    private String language;
    private String ratingCriteria;
    private String ratingEntity;
    private String ratingInfo;

    static {
        ajc$preClinit();
    }

    public RatingBox() {
        super(TYPE);
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("RatingBox.java", RatingBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("getLanguage", "org.mp4parser.boxes.threegpp.ts26244.RatingBox", "", "", "", "java.lang.String"));
        ajc$tjp_1 = aVar.e(aVar.d("setLanguage", "org.mp4parser.boxes.threegpp.ts26244.RatingBox", "java.lang.String", "language", "", "void"));
        ajc$tjp_2 = aVar.e(aVar.d("getRatingEntity", "org.mp4parser.boxes.threegpp.ts26244.RatingBox", "", "", "", "java.lang.String"));
        ajc$tjp_3 = aVar.e(aVar.d("setRatingEntity", "org.mp4parser.boxes.threegpp.ts26244.RatingBox", "java.lang.String", "ratingEntity", "", "void"));
        ajc$tjp_4 = aVar.e(aVar.d("getRatingCriteria", "org.mp4parser.boxes.threegpp.ts26244.RatingBox", "", "", "", "java.lang.String"));
        ajc$tjp_5 = aVar.e(aVar.d("setRatingCriteria", "org.mp4parser.boxes.threegpp.ts26244.RatingBox", "java.lang.String", "ratingCriteria", "", "void"));
        ajc$tjp_6 = aVar.e(aVar.d("getRatingInfo", "org.mp4parser.boxes.threegpp.ts26244.RatingBox", "", "", "", "java.lang.String"));
        ajc$tjp_7 = aVar.e(aVar.d("setRatingInfo", "org.mp4parser.boxes.threegpp.ts26244.RatingBox", "java.lang.String", "ratingInfo", "", "void"));
        ajc$tjp_8 = aVar.e(aVar.d("toString", "org.mp4parser.boxes.threegpp.ts26244.RatingBox", "", "", "", "java.lang.String"));
    }

    @Override // org.mp4parser.support.a
    public void _parseDetails(ByteBuffer byteBuffer) {
        parseVersionAndFlags(byteBuffer);
        this.ratingEntity = zm.a.n(byteBuffer);
        this.ratingCriteria = zm.a.n(byteBuffer);
        this.language = zm.a.r(byteBuffer);
        this.ratingInfo = zm.a.t(byteBuffer);
    }

    @Override // org.mp4parser.support.a
    public void getContent(ByteBuffer byteBuffer) {
        writeVersionAndFlags(byteBuffer);
        byteBuffer.put(f.b(this.ratingEntity));
        byteBuffer.put(f.b(this.ratingCriteria));
        zm.a.F(byteBuffer, this.language);
        byteBuffer.put(zm.a.e(this.ratingInfo));
        byteBuffer.put((byte) 0);
    }

    @Override // org.mp4parser.support.a
    public long getContentSize() {
        return zm.a.A(this.ratingInfo) + 15;
    }

    public String getLanguage() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_0, this, this));
        return this.language;
    }

    public String getRatingCriteria() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_4, this, this));
        return this.ratingCriteria;
    }

    public String getRatingEntity() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_2, this, this));
        return this.ratingEntity;
    }

    public String getRatingInfo() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_6, this, this));
        return this.ratingInfo;
    }

    public void setLanguage(String str) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_1, this, this, str));
        this.language = str;
    }

    public void setRatingCriteria(String str) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_5, this, this, str));
        this.ratingCriteria = str;
    }

    public void setRatingEntity(String str) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_3, this, this, str));
        this.ratingEntity = str;
    }

    public void setRatingInfo(String str) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_7, this, this, str));
        this.ratingInfo = str;
    }

    public String toString() {
        StringBuilder h6 = AbstractC4307q.h(tm.a.b(ajc$tjp_8, this, this), "RatingBox[language=");
        h6.append(getLanguage());
        h6.append("ratingEntity=");
        h6.append(getRatingEntity());
        h6.append(";ratingCriteria=");
        h6.append(getRatingCriteria());
        h6.append(";language=");
        h6.append(getLanguage());
        h6.append(";ratingInfo=");
        h6.append(getRatingInfo());
        h6.append("]");
        return h6.toString();
    }
}
