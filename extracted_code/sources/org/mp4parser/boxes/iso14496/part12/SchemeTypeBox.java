package org.mp4parser.boxes.iso14496.part12;

import Rh.C;
import com.adjust.sdk.Constants;
import java.nio.ByteBuffer;
import mi.AbstractC4307q;
import org.mp4parser.support.c;
import rm.f;
import sm.a;

/* loaded from: classes4.dex */
public class SchemeTypeBox extends c {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final String TYPE = "schm";
    private static /* synthetic */ a ajc$tjp_0;
    private static /* synthetic */ a ajc$tjp_1;
    private static /* synthetic */ a ajc$tjp_2;
    private static /* synthetic */ a ajc$tjp_3;
    private static /* synthetic */ a ajc$tjp_4;
    private static /* synthetic */ a ajc$tjp_5;
    private static /* synthetic */ a ajc$tjp_6;
    String schemeType;
    String schemeUri;
    long schemeVersion;

    static {
        ajc$preClinit();
    }

    public SchemeTypeBox() {
        super(TYPE);
        this.schemeType = "    ";
        this.schemeUri = null;
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("SchemeTypeBox.java", SchemeTypeBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("getSchemeType", "org.mp4parser.boxes.iso14496.part12.SchemeTypeBox", "", "", "", "java.lang.String"));
        ajc$tjp_1 = aVar.e(aVar.d("setSchemeType", "org.mp4parser.boxes.iso14496.part12.SchemeTypeBox", "java.lang.String", "schemeType", "", "void"));
        ajc$tjp_2 = aVar.e(aVar.d("getSchemeVersion", "org.mp4parser.boxes.iso14496.part12.SchemeTypeBox", "", "", "", Constants.LONG));
        ajc$tjp_3 = aVar.e(aVar.d("setSchemeVersion", "org.mp4parser.boxes.iso14496.part12.SchemeTypeBox", "int", "schemeVersion", "", "void"));
        ajc$tjp_4 = aVar.e(aVar.d("getSchemeUri", "org.mp4parser.boxes.iso14496.part12.SchemeTypeBox", "", "", "", "java.lang.String"));
        ajc$tjp_5 = aVar.e(aVar.d("setSchemeUri", "org.mp4parser.boxes.iso14496.part12.SchemeTypeBox", "java.lang.String", "schemeUri", "", "void"));
        ajc$tjp_6 = aVar.e(aVar.d("toString", "org.mp4parser.boxes.iso14496.part12.SchemeTypeBox", "", "", "", "java.lang.String"));
    }

    @Override // org.mp4parser.support.a
    public void _parseDetails(ByteBuffer byteBuffer) {
        parseVersionAndFlags(byteBuffer);
        this.schemeType = zm.a.n(byteBuffer);
        this.schemeVersion = zm.a.x(byteBuffer);
        if ((getFlags() & 1) == 1) {
            this.schemeUri = zm.a.t(byteBuffer);
        }
    }

    @Override // org.mp4parser.support.a
    public void getContent(ByteBuffer byteBuffer) {
        writeVersionAndFlags(byteBuffer);
        byteBuffer.put(f.b(this.schemeType));
        byteBuffer.putInt((int) this.schemeVersion);
        if ((getFlags() & 1) == 1) {
            byteBuffer.put(zm.a.e(this.schemeUri));
        }
    }

    @Override // org.mp4parser.support.a
    public long getContentSize() {
        return ((getFlags() & 1) == 1 ? zm.a.A(this.schemeUri) + 1 : 0) + 12;
    }

    public String getSchemeType() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_0, this, this));
        return this.schemeType;
    }

    public String getSchemeUri() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_4, this, this));
        return this.schemeUri;
    }

    public long getSchemeVersion() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_2, this, this));
        return this.schemeVersion;
    }

    public void setSchemeType(String str) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_1, this, this, str));
        this.schemeType = str;
    }

    public void setSchemeUri(String str) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_5, this, this, str));
        this.schemeUri = str;
    }

    public void setSchemeVersion(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_3, this, this, new Integer(i10)));
        this.schemeVersion = i10;
    }

    public String toString() {
        StringBuilder h6 = AbstractC4307q.h(tm.a.b(ajc$tjp_6, this, this), "Schema Type Box[schemeUri=");
        h6.append(this.schemeUri);
        h6.append("; schemeType=");
        h6.append(this.schemeType);
        h6.append("; schemeVersion=");
        return C.l(this.schemeVersion, "; ]", h6);
    }
}
