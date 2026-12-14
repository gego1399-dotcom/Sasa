package org.mp4parser.boxes.dece;

import A.B;
import java.nio.ByteBuffer;
import mi.AbstractC4307q;
import org.mp4parser.support.c;
import sm.a;

/* loaded from: classes4.dex */
public class BaseLocationBox extends c {
    public static final String TYPE = "bloc";
    private static /* synthetic */ a ajc$tjp_0;
    private static /* synthetic */ a ajc$tjp_1;
    private static /* synthetic */ a ajc$tjp_2;
    private static /* synthetic */ a ajc$tjp_3;
    private static /* synthetic */ a ajc$tjp_4;
    private static /* synthetic */ a ajc$tjp_5;
    private static /* synthetic */ a ajc$tjp_6;
    String baseLocation;
    String purchaseLocation;

    static {
        ajc$preClinit();
    }

    public BaseLocationBox() {
        super(TYPE);
        this.baseLocation = "";
        this.purchaseLocation = "";
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("BaseLocationBox.java", BaseLocationBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("getBaseLocation", "org.mp4parser.boxes.dece.BaseLocationBox", "", "", "", "java.lang.String"));
        ajc$tjp_1 = aVar.e(aVar.d("setBaseLocation", "org.mp4parser.boxes.dece.BaseLocationBox", "java.lang.String", "baseLocation", "", "void"));
        ajc$tjp_2 = aVar.e(aVar.d("getPurchaseLocation", "org.mp4parser.boxes.dece.BaseLocationBox", "", "", "", "java.lang.String"));
        ajc$tjp_3 = aVar.e(aVar.d("setPurchaseLocation", "org.mp4parser.boxes.dece.BaseLocationBox", "java.lang.String", "purchaseLocation", "", "void"));
        ajc$tjp_4 = aVar.e(aVar.d("equals", "org.mp4parser.boxes.dece.BaseLocationBox", "java.lang.Object", "o", "", "boolean"));
        ajc$tjp_5 = aVar.e(aVar.d("hashCode", "org.mp4parser.boxes.dece.BaseLocationBox", "", "", "", "int"));
        ajc$tjp_6 = aVar.e(aVar.d("toString", "org.mp4parser.boxes.dece.BaseLocationBox", "", "", "", "java.lang.String"));
    }

    @Override // org.mp4parser.support.a
    public void _parseDetails(ByteBuffer byteBuffer) {
        parseVersionAndFlags(byteBuffer);
        String t9 = zm.a.t(byteBuffer);
        this.baseLocation = t9;
        byteBuffer.get(new byte[255 - zm.a.A(t9)]);
        String t10 = zm.a.t(byteBuffer);
        this.purchaseLocation = t10;
        byteBuffer.get(new byte[255 - zm.a.A(t10)]);
        byteBuffer.get(new byte[512]);
    }

    public boolean equals(Object obj) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_4, this, this, obj));
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BaseLocationBox baseLocationBox = (BaseLocationBox) obj;
        String str = this.baseLocation;
        if (str != null) {
            if (!str.equals(baseLocationBox.baseLocation)) {
                return false;
            }
        } else if (baseLocationBox.baseLocation != null) {
            return false;
        }
        String str2 = this.purchaseLocation;
        String str3 = baseLocationBox.purchaseLocation;
        return str2 != null ? str2.equals(str3) : str3 == null;
    }

    public String getBaseLocation() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_0, this, this));
        return this.baseLocation;
    }

    @Override // org.mp4parser.support.a
    public void getContent(ByteBuffer byteBuffer) {
        writeVersionAndFlags(byteBuffer);
        byteBuffer.put(zm.a.e(this.baseLocation));
        byteBuffer.put(new byte[256 - zm.a.A(this.baseLocation)]);
        byteBuffer.put(zm.a.e(this.purchaseLocation));
        byteBuffer.put(new byte[256 - zm.a.A(this.purchaseLocation)]);
        byteBuffer.put(new byte[512]);
    }

    @Override // org.mp4parser.support.a
    public long getContentSize() {
        return 1028L;
    }

    public String getPurchaseLocation() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_2, this, this));
        return this.purchaseLocation;
    }

    public int hashCode() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_5, this, this));
        String str = this.baseLocation;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.purchaseLocation;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public void setBaseLocation(String str) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_1, this, this, str));
        this.baseLocation = str;
    }

    public void setPurchaseLocation(String str) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_3, this, this, str));
        this.purchaseLocation = str;
    }

    public String toString() {
        StringBuilder h6 = AbstractC4307q.h(tm.a.b(ajc$tjp_6, this, this), "BaseLocationBox{baseLocation='");
        h6.append(this.baseLocation);
        h6.append("', purchaseLocation='");
        return B.q(h6, this.purchaseLocation, "'}");
    }

    public BaseLocationBox(String str, String str2) {
        super(TYPE);
        this.baseLocation = str;
        this.purchaseLocation = str2;
    }
}
