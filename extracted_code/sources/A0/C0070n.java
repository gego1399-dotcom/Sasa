package A0;

import A.AbstractC0032a;
import android.graphics.ColorFilter;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;

/* renamed from: A0.n, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0070n {

    /* renamed from: a, reason: collision with root package name */
    public final ColorFilter f314a;

    /* renamed from: b, reason: collision with root package name */
    public final long f315b;

    /* renamed from: c, reason: collision with root package name */
    public final int f316c;

    public C0070n(long j10, int i10) {
        ColorFilter porterDuffColorFilter;
        if (Build.VERSION.SDK_INT >= 29) {
            AbstractC0071o.j();
            porterDuffColorFilter = AbstractC0071o.a(M.y(j10), AbstractC0058b.d(i10));
        } else {
            porterDuffColorFilter = new PorterDuffColorFilter(M.y(j10), AbstractC0058b.e(i10));
        }
        this.f314a = porterDuffColorFilter;
        this.f315b = j10;
        this.f316c = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0070n)) {
            return false;
        }
        C0070n c0070n = (C0070n) obj;
        return C0076u.c(this.f315b, c0070n.f315b) && this.f316c == c0070n.f316c;
    }

    public final int hashCode() {
        int i10 = C0076u.f327i;
        return Integer.hashCode(this.f316c) + (Long.hashCode(this.f315b) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BlendModeColorFilter(color=");
        AbstractC0032a.l(this.f315b, ", blendMode=", sb2);
        sb2.append((Object) M.C(this.f316c));
        sb2.append(')');
        return sb2.toString();
    }
}
