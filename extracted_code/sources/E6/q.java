package E6;

import java.util.concurrent.Executor;

/* loaded from: classes3.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final U6.g f4086a;

    /* renamed from: b, reason: collision with root package name */
    public final Executor f4087b;

    public q(U6.g gVar, Executor executor) {
        this.f4086a = gVar;
        this.f4087b = executor;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof q) {
            return this.f4086a.equals(((q) obj).f4086a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f4086a.hashCode();
    }
}
