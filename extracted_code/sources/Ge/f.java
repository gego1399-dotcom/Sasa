package ge;

import de.C2957h;
import de.q;

/* loaded from: classes3.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public q f45325a;

    /* renamed from: b, reason: collision with root package name */
    public C2957h f45326b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f.class != obj.getClass()) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f45325a.equals(fVar.f45325a)) {
            return this.f45326b.equals(fVar.f45326b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f45326b.hashCode() + (this.f45325a.hashCode() * 31);
    }
}
