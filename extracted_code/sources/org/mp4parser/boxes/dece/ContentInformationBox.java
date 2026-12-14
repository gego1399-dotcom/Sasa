package org.mp4parser.boxes.dece;

import java.nio.ByteBuffer;
import java.util.LinkedHashMap;
import java.util.Map;
import mi.AbstractC4307q;
import org.mp4parser.support.c;
import sm.a;

/* loaded from: classes4.dex */
public class ContentInformationBox extends c {
    public static final String TYPE = "cinf";
    private static /* synthetic */ a ajc$tjp_0;
    private static /* synthetic */ a ajc$tjp_1;
    private static /* synthetic */ a ajc$tjp_10;
    private static /* synthetic */ a ajc$tjp_11;
    private static /* synthetic */ a ajc$tjp_12;
    private static /* synthetic */ a ajc$tjp_13;
    private static /* synthetic */ a ajc$tjp_2;
    private static /* synthetic */ a ajc$tjp_3;
    private static /* synthetic */ a ajc$tjp_4;
    private static /* synthetic */ a ajc$tjp_5;
    private static /* synthetic */ a ajc$tjp_6;
    private static /* synthetic */ a ajc$tjp_7;
    private static /* synthetic */ a ajc$tjp_8;
    private static /* synthetic */ a ajc$tjp_9;
    Map<String, String> brandEntries;
    String codecs;
    Map<String, String> idEntries;
    String languages;
    String mimeSubtypeName;
    String profileLevelIdc;
    String protection;

    public static class BrandEntry {
        String iso_brand;
        String version;

        public BrandEntry(String str, String str2) {
            this.iso_brand = str;
            this.version = str2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            BrandEntry brandEntry = (BrandEntry) obj;
            String str = this.iso_brand;
            if (str == null ? brandEntry.iso_brand != null : !str.equals(brandEntry.iso_brand)) {
                return false;
            }
            String str2 = this.version;
            String str3 = brandEntry.version;
            return str2 == null ? str3 == null : str2.equals(str3);
        }

        public int hashCode() {
            String str = this.iso_brand;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.version;
            return hashCode + (str2 != null ? str2.hashCode() : 0);
        }
    }

    static {
        ajc$preClinit();
    }

    public ContentInformationBox() {
        super(TYPE);
        this.brandEntries = new LinkedHashMap();
        this.idEntries = new LinkedHashMap();
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("ContentInformationBox.java", ContentInformationBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("getMimeSubtypeName", "org.mp4parser.boxes.dece.ContentInformationBox", "", "", "", "java.lang.String"));
        ajc$tjp_1 = aVar.e(aVar.d("setMimeSubtypeName", "org.mp4parser.boxes.dece.ContentInformationBox", "java.lang.String", "mimeSubtypeName", "", "void"));
        ajc$tjp_10 = aVar.e(aVar.d("getBrandEntries", "org.mp4parser.boxes.dece.ContentInformationBox", "", "", "", "java.util.Map"));
        ajc$tjp_11 = aVar.e(aVar.d("setBrandEntries", "org.mp4parser.boxes.dece.ContentInformationBox", "java.util.Map", "brandEntries", "", "void"));
        ajc$tjp_12 = aVar.e(aVar.d("getIdEntries", "org.mp4parser.boxes.dece.ContentInformationBox", "", "", "", "java.util.Map"));
        ajc$tjp_13 = aVar.e(aVar.d("setIdEntries", "org.mp4parser.boxes.dece.ContentInformationBox", "java.util.Map", "idEntries", "", "void"));
        ajc$tjp_2 = aVar.e(aVar.d("getProfileLevelIdc", "org.mp4parser.boxes.dece.ContentInformationBox", "", "", "", "java.lang.String"));
        ajc$tjp_3 = aVar.e(aVar.d("setProfileLevelIdc", "org.mp4parser.boxes.dece.ContentInformationBox", "java.lang.String", "profileLevelIdc", "", "void"));
        ajc$tjp_4 = aVar.e(aVar.d("getCodecs", "org.mp4parser.boxes.dece.ContentInformationBox", "", "", "", "java.lang.String"));
        ajc$tjp_5 = aVar.e(aVar.d("setCodecs", "org.mp4parser.boxes.dece.ContentInformationBox", "java.lang.String", "codecs", "", "void"));
        ajc$tjp_6 = aVar.e(aVar.d("getProtection", "org.mp4parser.boxes.dece.ContentInformationBox", "", "", "", "java.lang.String"));
        ajc$tjp_7 = aVar.e(aVar.d("setProtection", "org.mp4parser.boxes.dece.ContentInformationBox", "java.lang.String", "protection", "", "void"));
        ajc$tjp_8 = aVar.e(aVar.d("getLanguages", "org.mp4parser.boxes.dece.ContentInformationBox", "", "", "", "java.lang.String"));
        ajc$tjp_9 = aVar.e(aVar.d("setLanguages", "org.mp4parser.boxes.dece.ContentInformationBox", "java.lang.String", "languages", "", "void"));
    }

    @Override // org.mp4parser.support.a
    public void _parseDetails(ByteBuffer byteBuffer) {
        parseVersionAndFlags(byteBuffer);
        this.mimeSubtypeName = zm.a.t(byteBuffer);
        this.profileLevelIdc = zm.a.t(byteBuffer);
        this.codecs = zm.a.t(byteBuffer);
        this.protection = zm.a.t(byteBuffer);
        this.languages = zm.a.t(byteBuffer);
        int a2 = zm.a.a(byteBuffer.get());
        while (true) {
            int i10 = a2 - 1;
            if (a2 <= 0) {
                break;
            }
            this.brandEntries.put(zm.a.t(byteBuffer), zm.a.t(byteBuffer));
            a2 = i10;
        }
        int a10 = zm.a.a(byteBuffer.get());
        while (true) {
            int i11 = a10 - 1;
            if (a10 <= 0) {
                return;
            }
            this.idEntries.put(zm.a.t(byteBuffer), zm.a.t(byteBuffer));
            a10 = i11;
        }
    }

    public Map<String, String> getBrandEntries() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_10, this, this));
        return this.brandEntries;
    }

    public String getCodecs() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_4, this, this));
        return this.codecs;
    }

    @Override // org.mp4parser.support.a
    public void getContent(ByteBuffer byteBuffer) {
        writeVersionAndFlags(byteBuffer);
        zm.a.K(byteBuffer, this.mimeSubtypeName);
        zm.a.K(byteBuffer, this.profileLevelIdc);
        zm.a.K(byteBuffer, this.codecs);
        zm.a.K(byteBuffer, this.protection);
        zm.a.K(byteBuffer, this.languages);
        byteBuffer.put((byte) (this.brandEntries.size() & 255));
        for (Map.Entry<String, String> entry : this.brandEntries.entrySet()) {
            zm.a.K(byteBuffer, entry.getKey());
            zm.a.K(byteBuffer, entry.getValue());
        }
        byteBuffer.put((byte) (this.idEntries.size() & 255));
        for (Map.Entry<String, String> entry2 : this.idEntries.entrySet()) {
            zm.a.K(byteBuffer, entry2.getKey());
            zm.a.K(byteBuffer, entry2.getValue());
        }
    }

    @Override // org.mp4parser.support.a
    public long getContentSize() {
        long A9 = zm.a.A(this.mimeSubtypeName) + 1 + 4 + zm.a.A(this.profileLevelIdc) + 1 + zm.a.A(this.codecs) + 1 + zm.a.A(this.protection) + 1 + zm.a.A(this.languages) + 1 + 1;
        for (Map.Entry<String, String> entry : this.brandEntries.entrySet()) {
            A9 = A9 + zm.a.A(entry.getKey()) + 1 + zm.a.A(entry.getValue()) + 1;
        }
        long j10 = A9 + 1;
        for (Map.Entry<String, String> entry2 : this.idEntries.entrySet()) {
            j10 = j10 + zm.a.A(entry2.getKey()) + 1 + zm.a.A(entry2.getValue()) + 1;
        }
        return j10;
    }

    public Map<String, String> getIdEntries() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_12, this, this));
        return this.idEntries;
    }

    public String getLanguages() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_8, this, this));
        return this.languages;
    }

    public String getMimeSubtypeName() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_0, this, this));
        return this.mimeSubtypeName;
    }

    public String getProfileLevelIdc() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_2, this, this));
        return this.profileLevelIdc;
    }

    public String getProtection() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_6, this, this));
        return this.protection;
    }

    public void setBrandEntries(Map<String, String> map) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_11, this, this, map));
        this.brandEntries = map;
    }

    public void setCodecs(String str) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_5, this, this, str));
        this.codecs = str;
    }

    public void setIdEntries(Map<String, String> map) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_13, this, this, map));
        this.idEntries = map;
    }

    public void setLanguages(String str) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_9, this, this, str));
        this.languages = str;
    }

    public void setMimeSubtypeName(String str) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_1, this, this, str));
        this.mimeSubtypeName = str;
    }

    public void setProfileLevelIdc(String str) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_3, this, this, str));
        this.profileLevelIdc = str;
    }

    public void setProtection(String str) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_7, this, this, str));
        this.protection = str;
    }
}
