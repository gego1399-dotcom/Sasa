package Yd;

import Ig.J;
import com.google.android.gms.internal.identity.C2111q;
import de.C2957h;
import le.r;

/* loaded from: classes3.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final C2111q f18735a;

    /* renamed from: b, reason: collision with root package name */
    public final C2957h f18736b;

    public k(r rVar) {
        C2111q c2111q = new C2111q(9, rVar);
        C2957h c2957h = new C2957h("");
        this.f18735a = c2111q;
        this.f18736b = c2957h;
        new J(c2957h).i(((r) c2111q.f29522b).p0(c2957h).getValue());
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f18735a.equals(kVar.f18735a) && this.f18736b.equals(kVar.f18736b);
    }

    public final String toString() {
        le.c x10 = this.f18736b.x();
        StringBuilder sb2 = new StringBuilder("MutableData { key = ");
        sb2.append(x10 != null ? x10.f51393a : "<none>");
        sb2.append(", value = ");
        sb2.append(((r) this.f18735a.f29522b).e0(true));
        sb2.append(" }");
        return sb2.toString();
    }
}
