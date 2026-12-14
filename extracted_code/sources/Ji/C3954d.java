package ji;

import java.util.List;

/* renamed from: ji.d, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3954d extends q {

    /* renamed from: a, reason: collision with root package name */
    public final String f50089a;

    public C3954d(String str) {
        this.f50089a = str;
    }

    public final List a() {
        return kotlin.collections.o.h(this.f50089a);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C3954d)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return kotlin.jvm.internal.j.w(kotlin.collections.o.h(this.f50089a), kotlin.collections.o.h(((C3954d) obj).f50089a));
    }

    public final int hashCode() {
        return kotlin.collections.o.h(this.f50089a).hashCode();
    }

    public final String toString() {
        return A.B.m("AudioTrackChangedEvent(selectedTrackId=", this.f50089a, ")");
    }
}
