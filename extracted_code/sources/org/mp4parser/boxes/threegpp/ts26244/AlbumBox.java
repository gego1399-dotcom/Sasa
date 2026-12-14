package org.mp4parser.boxes.threegpp.ts26244;

import java.nio.ByteBuffer;
import mi.AbstractC4307q;
import org.mp4parser.support.c;
import sm.a;

/* loaded from: classes4.dex */
public class AlbumBox extends c {
    public static final String TYPE = "albm";
    private static /* synthetic */ a ajc$tjp_0;
    private static /* synthetic */ a ajc$tjp_1;
    private static /* synthetic */ a ajc$tjp_2;
    private static /* synthetic */ a ajc$tjp_3;
    private static /* synthetic */ a ajc$tjp_4;
    private static /* synthetic */ a ajc$tjp_5;
    private static /* synthetic */ a ajc$tjp_6;
    private String albumTitle;
    private String language;
    private int trackNumber;

    static {
        ajc$preClinit();
    }

    public AlbumBox() {
        super(TYPE);
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("AlbumBox.java", AlbumBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("getLanguage", "org.mp4parser.boxes.threegpp.ts26244.AlbumBox", "", "", "", "java.lang.String"));
        ajc$tjp_1 = aVar.e(aVar.d("setLanguage", "org.mp4parser.boxes.threegpp.ts26244.AlbumBox", "java.lang.String", "language", "", "void"));
        ajc$tjp_2 = aVar.e(aVar.d("getAlbumTitle", "org.mp4parser.boxes.threegpp.ts26244.AlbumBox", "", "", "", "java.lang.String"));
        ajc$tjp_3 = aVar.e(aVar.d("setAlbumTitle", "org.mp4parser.boxes.threegpp.ts26244.AlbumBox", "java.lang.String", "albumTitle", "", "void"));
        ajc$tjp_4 = aVar.e(aVar.d("getTrackNumber", "org.mp4parser.boxes.threegpp.ts26244.AlbumBox", "", "", "", "int"));
        ajc$tjp_5 = aVar.e(aVar.d("setTrackNumber", "org.mp4parser.boxes.threegpp.ts26244.AlbumBox", "int", "trackNumber", "", "void"));
        ajc$tjp_6 = aVar.e(aVar.d("toString", "org.mp4parser.boxes.threegpp.ts26244.AlbumBox", "", "", "", "java.lang.String"));
    }

    @Override // org.mp4parser.support.a
    public void _parseDetails(ByteBuffer byteBuffer) {
        parseVersionAndFlags(byteBuffer);
        this.language = zm.a.r(byteBuffer);
        this.albumTitle = zm.a.t(byteBuffer);
        if (byteBuffer.remaining() > 0) {
            this.trackNumber = zm.a.a(byteBuffer.get());
        } else {
            this.trackNumber = -1;
        }
    }

    public String getAlbumTitle() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_2, this, this));
        return this.albumTitle;
    }

    @Override // org.mp4parser.support.a
    public void getContent(ByteBuffer byteBuffer) {
        writeVersionAndFlags(byteBuffer);
        zm.a.F(byteBuffer, this.language);
        byteBuffer.put(zm.a.e(this.albumTitle));
        byteBuffer.put((byte) 0);
        int i10 = this.trackNumber;
        if (i10 != -1) {
            byteBuffer.put((byte) (i10 & 255));
        }
    }

    @Override // org.mp4parser.support.a
    public long getContentSize() {
        return zm.a.A(this.albumTitle) + 7 + (this.trackNumber == -1 ? 0 : 1);
    }

    public String getLanguage() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_0, this, this));
        return this.language;
    }

    public int getTrackNumber() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_4, this, this));
        return this.trackNumber;
    }

    public void setAlbumTitle(String str) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_3, this, this, str));
        this.albumTitle = str;
    }

    public void setLanguage(String str) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_1, this, this, str));
        this.language = str;
    }

    public void setTrackNumber(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_5, this, this, new Integer(i10)));
        this.trackNumber = i10;
    }

    public String toString() {
        StringBuilder h6 = AbstractC4307q.h(tm.a.b(ajc$tjp_6, this, this), "AlbumBox[language=");
        h6.append(getLanguage());
        h6.append(";albumTitle=");
        h6.append(getAlbumTitle());
        if (this.trackNumber >= 0) {
            h6.append(";trackNumber=");
            h6.append(getTrackNumber());
        }
        h6.append("]");
        return h6.toString();
    }
}
