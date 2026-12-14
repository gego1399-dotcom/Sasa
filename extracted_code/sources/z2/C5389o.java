package z2;

import java.util.Objects;

/* renamed from: z2.o, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5389o {

    /* renamed from: a, reason: collision with root package name */
    public final String f58938a;

    /* renamed from: b, reason: collision with root package name */
    public final String f58939b;

    static {
        C2.P.L(0);
        C2.P.L(1);
    }

    public C5389o(String str, String str2) {
        this.f58938a = C2.P.R(str);
        this.f58939b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C5389o.class == obj.getClass()) {
            C5389o c5389o = (C5389o) obj;
            if (Objects.equals(this.f58938a, c5389o.f58938a) && Objects.equals(this.f58939b, c5389o.f58939b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.f58939b.hashCode() * 31;
        String str = this.f58938a;
        return hashCode + (str != null ? str.hashCode() : 0);
    }
}
