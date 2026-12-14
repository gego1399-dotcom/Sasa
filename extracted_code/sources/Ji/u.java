package ji;

import java.util.List;

/* loaded from: classes4.dex */
public final class u extends q {

    /* renamed from: a, reason: collision with root package name */
    public final p f50140a;

    public u(p pVar) {
        this.f50140a = pVar;
    }

    public final List a() {
        return kotlin.collections.o.h(this.f50140a);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof u)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return kotlin.jvm.internal.j.w(kotlin.collections.o.h(this.f50140a), kotlin.collections.o.h(((u) obj).f50140a));
    }

    public final int hashCode() {
        return kotlin.collections.o.h(this.f50140a).hashCode();
    }

    public final String toString() {
        return "PlaybackStateChangeEvent(state=" + this.f50140a + ")";
    }
}
