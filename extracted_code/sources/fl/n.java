package fl;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class n extends o {

    /* renamed from: a, reason: collision with root package name */
    public final Throwable f44839a;

    public n(Throwable th2) {
        this.f44839a = th2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof n) {
            return Intrinsics.areEqual(this.f44839a, ((n) obj).f44839a);
        }
        return false;
    }

    public final int hashCode() {
        Throwable th2 = this.f44839a;
        if (th2 != null) {
            return th2.hashCode();
        }
        return 0;
    }

    @Override // fl.o
    public final String toString() {
        return "Closed(" + this.f44839a + ')';
    }
}
