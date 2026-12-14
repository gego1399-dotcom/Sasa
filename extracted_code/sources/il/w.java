package il;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class w implements Aj.j {

    /* renamed from: a, reason: collision with root package name */
    public final ThreadLocal f47259a;

    public w(ThreadLocal threadLocal) {
        this.f47259a = threadLocal;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof w) && Intrinsics.areEqual(this.f47259a, ((w) obj).f47259a);
    }

    public final int hashCode() {
        return this.f47259a.hashCode();
    }

    public final String toString() {
        return "ThreadLocalKey(threadLocal=" + this.f47259a + ')';
    }
}
