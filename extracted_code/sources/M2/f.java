package M2;

import java.util.Objects;

/* loaded from: classes3.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final String f10087a;

    /* renamed from: b, reason: collision with root package name */
    public final String f10088b;

    /* renamed from: c, reason: collision with root package name */
    public final String f10089c;

    public f(String str, String str2, String str3) {
        this.f10087a = str;
        this.f10088b = str2;
        this.f10089c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && f.class == obj.getClass()) {
            f fVar = (f) obj;
            if (Objects.equals(this.f10087a, fVar.f10087a) && Objects.equals(this.f10088b, fVar.f10088b) && Objects.equals(this.f10089c, fVar.f10089c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.f10087a.hashCode() * 31;
        String str = this.f10088b;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f10089c;
        return hashCode2 + (str2 != null ? str2.hashCode() : 0);
    }
}
