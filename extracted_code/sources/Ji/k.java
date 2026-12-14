package ji;

import A.AbstractC0032a;
import java.util.List;

/* loaded from: classes4.dex */
public final class k extends q {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f50121a;

    public k(boolean z5) {
        this.f50121a = z5;
    }

    public final List a() {
        return kotlin.collections.o.h(Boolean.valueOf(this.f50121a));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return kotlin.jvm.internal.j.w(a(), ((k) obj).a());
    }

    public final int hashCode() {
        return a().hashCode();
    }

    public final String toString() {
        return AbstractC0032a.f("IsPlayingStateEvent(isPlaying=", ")", this.f50121a);
    }
}
