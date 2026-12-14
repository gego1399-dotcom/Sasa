package xl;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class t extends AbstractC5231E {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f57817a;

    /* renamed from: b, reason: collision with root package name */
    public final String f57818b;

    public t(String body, boolean z5) {
        Intrinsics.d(body, "body");
        this.f57817a = z5;
        this.f57818b = body.toString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || t.class != obj.getClass()) {
            return false;
        }
        t tVar = (t) obj;
        return this.f57817a == tVar.f57817a && Intrinsics.areEqual(this.f57818b, tVar.f57818b);
    }

    @Override // xl.AbstractC5231E
    public final String f() {
        return this.f57818b;
    }

    public final int hashCode() {
        return this.f57818b.hashCode() + (Boolean.hashCode(this.f57817a) * 31);
    }

    @Override // xl.AbstractC5231E
    public final String toString() {
        boolean z5 = this.f57817a;
        String str = this.f57818b;
        if (!z5) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        yl.F.a(sb2, str);
        return sb2.toString();
    }
}
