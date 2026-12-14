package sa;

import kotlin.jvm.internal.Intrinsics;
import q1.w;

/* renamed from: sa.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4796a extends w {

    /* renamed from: a, reason: collision with root package name */
    public final Throwable f54861a;

    public C4796a(Throwable th2) {
        this.f54861a = th2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof C4796a) && Intrinsics.areEqual(this.f54861a, ((C4796a) obj).f54861a);
        }
        return true;
    }

    public final int hashCode() {
        Throwable th2 = this.f54861a;
        if (th2 != null) {
            return th2.hashCode();
        }
        return 0;
    }

    public final String toString() {
        return "Error(cause=" + this.f54861a + ")";
    }
}
