package org.mp4parser.boxes.dece;

import A.B;
import Rh.C;
import java.nio.ByteBuffer;
import mi.AbstractC4307q;
import org.mp4parser.support.c;
import sm.a;

/* loaded from: classes4.dex */
public class AssetInformationBox extends c {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final String TYPE = "ainf";
    private static /* synthetic */ a ajc$tjp_0;
    private static /* synthetic */ a ajc$tjp_1;
    private static /* synthetic */ a ajc$tjp_2;
    private static /* synthetic */ a ajc$tjp_3;
    String apid;
    String profileVersion;

    public static class Entry {
        public String assetId;
        public String namespace;
        public String profileLevelIdc;

        public Entry(String str, String str2, String str3) {
            this.namespace = str;
            this.profileLevelIdc = str2;
            this.assetId = str3;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Entry entry = (Entry) obj;
            return this.assetId.equals(entry.assetId) && this.namespace.equals(entry.namespace) && this.profileLevelIdc.equals(entry.profileLevelIdc);
        }

        public int getSize() {
            return zm.a.A(this.assetId) + zm.a.A(this.profileLevelIdc) + zm.a.A(this.namespace) + 3;
        }

        public int hashCode() {
            return this.assetId.hashCode() + C.e(this.namespace.hashCode() * 31, 31, this.profileLevelIdc);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("{namespace='");
            sb2.append(this.namespace);
            sb2.append("', profileLevelIdc='");
            sb2.append(this.profileLevelIdc);
            sb2.append("', assetId='");
            return B.q(sb2, this.assetId, "'}");
        }
    }

    static {
        ajc$preClinit();
    }

    public AssetInformationBox() {
        super(TYPE);
        this.apid = "";
        this.profileVersion = "0000";
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("AssetInformationBox.java", AssetInformationBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("getApid", "org.mp4parser.boxes.dece.AssetInformationBox", "", "", "", "java.lang.String"));
        ajc$tjp_1 = aVar.e(aVar.d("setApid", "org.mp4parser.boxes.dece.AssetInformationBox", "java.lang.String", "apid", "", "void"));
        ajc$tjp_2 = aVar.e(aVar.d("getProfileVersion", "org.mp4parser.boxes.dece.AssetInformationBox", "", "", "", "java.lang.String"));
        ajc$tjp_3 = aVar.e(aVar.d("setProfileVersion", "org.mp4parser.boxes.dece.AssetInformationBox", "java.lang.String", "profileVersion", "", "void"));
    }

    @Override // org.mp4parser.support.a
    public void _parseDetails(ByteBuffer byteBuffer) {
        parseVersionAndFlags(byteBuffer);
        this.profileVersion = zm.a.s(4, byteBuffer);
        this.apid = zm.a.t(byteBuffer);
    }

    public String getApid() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_0, this, this));
        return this.apid;
    }

    @Override // org.mp4parser.support.a
    public void getContent(ByteBuffer byteBuffer) {
        writeVersionAndFlags(byteBuffer);
        if (getVersion() != 0) {
            throw new RuntimeException("Unknown ainf version " + getVersion());
        }
        byteBuffer.put(zm.a.e(this.profileVersion), 0, 4);
        byteBuffer.put(zm.a.e(this.apid));
        byteBuffer.put((byte) 0);
    }

    @Override // org.mp4parser.support.a
    public long getContentSize() {
        return zm.a.A(this.apid) + 9;
    }

    public String getProfileVersion() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_2, this, this));
        return this.profileVersion;
    }

    public boolean isHidden() {
        return (getFlags() & 1) == 1;
    }

    public void setApid(String str) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_1, this, this, str));
        this.apid = str;
    }

    public void setHidden(boolean z5) {
        int flags = getFlags();
        if (isHidden() ^ z5) {
            if (z5) {
                setFlags(flags | 1);
            } else {
                setFlags(16777214 & flags);
            }
        }
    }

    public void setProfileVersion(String str) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_3, this, this, str));
        this.profileVersion = str;
    }
}
