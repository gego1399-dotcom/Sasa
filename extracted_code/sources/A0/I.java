package A0;

import kotlin.jvm.internal.Intrinsics;
import z0.C5365c;
import z0.C5366d;

/* loaded from: classes3.dex */
public final class I extends M {

    /* renamed from: e, reason: collision with root package name */
    public final C5366d f235e;

    /* renamed from: f, reason: collision with root package name */
    public final C0067k f236f;

    public I(C5366d c5366d) {
        C0067k c0067k;
        this.f235e = c5366d;
        if (q1.q.g(c5366d)) {
            c0067k = null;
        } else {
            c0067k = AbstractC0069m.a();
            C0067k.a(c0067k, c5366d);
        }
        this.f236f = c0067k;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof I) {
            return Intrinsics.areEqual(this.f235e, ((I) obj).f235e);
        }
        return false;
    }

    public final int hashCode() {
        return this.f235e.hashCode();
    }

    @Override // A0.M
    public final C5365c n() {
        C5366d c5366d = this.f235e;
        return new C5365c(c5366d.f58664a, c5366d.f58665b, c5366d.f58666c, c5366d.f58667d);
    }
}
