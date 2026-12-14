package Fi;

import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: Fi.l, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0387l {

    /* renamed from: a, reason: collision with root package name */
    public final String f5232a;

    /* renamed from: b, reason: collision with root package name */
    public final String f5233b;

    public C0387l(String name, String value) {
        Intrinsics.d(name, "name");
        Intrinsics.d(value, "value");
        this.f5232a = name;
        this.f5233b = value;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0387l)) {
            return false;
        }
        C0387l c0387l = (C0387l) obj;
        return kotlin.text.p.e1(c0387l.f5232a, this.f5232a, true) && kotlin.text.p.e1(c0387l.f5233b, this.f5233b, true);
    }

    public final int hashCode() {
        Locale locale = Locale.ROOT;
        String lowerCase = this.f5232a.toLowerCase(locale);
        Intrinsics.c(lowerCase, "toLowerCase(...)");
        int hashCode = lowerCase.hashCode();
        String lowerCase2 = this.f5233b.toLowerCase(locale);
        Intrinsics.c(lowerCase2, "toLowerCase(...)");
        return lowerCase2.hashCode() + (hashCode * 31) + hashCode;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("HeaderValueParam(name=");
        sb2.append(this.f5232a);
        sb2.append(", value=");
        return A.B.q(sb2, this.f5233b, ", escapeValue=false)");
    }
}
