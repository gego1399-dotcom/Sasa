package org.mp4parser.boxes.threegpp.ts26244;

import com.huawei.hms.framework.common.ContainerUtils;
import de.C2959j;
import java.nio.ByteBuffer;
import mi.AbstractC4307q;
import org.mp4parser.support.c;
import org.mp4parser.support.e;
import sm.a;

/* loaded from: classes4.dex */
public class KeywordsBox extends c {
    public static final String TYPE = "kywd";
    private static /* synthetic */ a ajc$tjp_0;
    private static /* synthetic */ a ajc$tjp_1;
    private static /* synthetic */ a ajc$tjp_2;
    private static /* synthetic */ a ajc$tjp_3;
    private static /* synthetic */ a ajc$tjp_4;
    private String[] keywords;
    private String language;

    static {
        ajc$preClinit();
    }

    public KeywordsBox() {
        super(TYPE);
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("KeywordsBox.java", KeywordsBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("getLanguage", "org.mp4parser.boxes.threegpp.ts26244.KeywordsBox", "", "", "", "java.lang.String"));
        ajc$tjp_1 = aVar.e(aVar.d("setLanguage", "org.mp4parser.boxes.threegpp.ts26244.KeywordsBox", "java.lang.String", "language", "", "void"));
        ajc$tjp_2 = aVar.e(aVar.d("getKeywords", "org.mp4parser.boxes.threegpp.ts26244.KeywordsBox", "", "", "", "[Ljava.lang.String;"));
        ajc$tjp_3 = aVar.e(aVar.d("setKeywords", "org.mp4parser.boxes.threegpp.ts26244.KeywordsBox", "[Ljava.lang.String;", "keywords", "", "void"));
        ajc$tjp_4 = aVar.e(aVar.d("toString", "org.mp4parser.boxes.threegpp.ts26244.KeywordsBox", "", "", "", "java.lang.String"));
    }

    @Override // org.mp4parser.support.a
    public void _parseDetails(ByteBuffer byteBuffer) {
        parseVersionAndFlags(byteBuffer);
        this.language = zm.a.r(byteBuffer);
        int a2 = zm.a.a(byteBuffer.get());
        this.keywords = new String[a2];
        for (int i10 = 0; i10 < a2; i10++) {
            byteBuffer.get();
            this.keywords[i10] = zm.a.t(byteBuffer);
        }
    }

    @Override // org.mp4parser.support.a
    public void getContent(ByteBuffer byteBuffer) {
        writeVersionAndFlags(byteBuffer);
        zm.a.F(byteBuffer, this.language);
        byteBuffer.put((byte) (this.keywords.length & 255));
        for (String str : this.keywords) {
            byteBuffer.put((byte) ((zm.a.A(str) + 1) & 255));
            byteBuffer.put(zm.a.e(str));
        }
    }

    @Override // org.mp4parser.support.a
    public long getContentSize() {
        long j10 = 7;
        for (int i10 = 0; i10 < this.keywords.length; i10++) {
            j10 += zm.a.A(r0[i10]) + 2;
        }
        return j10;
    }

    public String[] getKeywords() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_2, this, this));
        return this.keywords;
    }

    public String getLanguage() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_0, this, this));
        return this.language;
    }

    public void setKeywords(String[] strArr) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_3, this, this, strArr));
        this.keywords = strArr;
    }

    public void setLanguage(String str) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_1, this, this, str));
        this.language = str;
    }

    public String toString() {
        C2959j b7 = tm.a.b(ajc$tjp_4, this, this);
        e.a().getClass();
        e.b(b7);
        StringBuffer stringBuffer = new StringBuffer("KeywordsBox[language=");
        stringBuffer.append(getLanguage());
        for (int i10 = 0; i10 < this.keywords.length; i10++) {
            stringBuffer.append(";keyword");
            stringBuffer.append(i10);
            stringBuffer.append(ContainerUtils.KEY_VALUE_DELIMITER);
            stringBuffer.append(this.keywords[i10]);
        }
        stringBuffer.append("]");
        return stringBuffer.toString();
    }
}
