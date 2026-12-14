package M2;

import java.util.Objects;

/* loaded from: classes3.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final String f10098a;

    /* renamed from: b, reason: collision with root package name */
    public final String f10099b;

    /* renamed from: c, reason: collision with root package name */
    public final String f10100c;

    /* renamed from: d, reason: collision with root package name */
    public final String f10101d;

    /* renamed from: e, reason: collision with root package name */
    public final String f10102e;

    public i(String str, String str2, String str3, String str4, String str5) {
        this.f10098a = str;
        this.f10099b = str2;
        this.f10100c = str3;
        this.f10101d = str4;
        this.f10102e = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Objects.equals(this.f10098a, iVar.f10098a) && Objects.equals(this.f10099b, iVar.f10099b) && Objects.equals(this.f10100c, iVar.f10100c) && Objects.equals(this.f10101d, iVar.f10101d) && Objects.equals(this.f10102e, iVar.f10102e);
    }

    public final int hashCode() {
        String str = this.f10098a;
        int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f10099b;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f10100c;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f10101d;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f10102e;
        return hashCode4 + (str5 != null ? str5.hashCode() : 0);
    }
}
