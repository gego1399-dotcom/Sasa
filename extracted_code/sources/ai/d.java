package ai;

import A.B;
import java.util.List;

/* loaded from: classes4.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final String f19950a;

    public d(String str) {
        this.f19950a = str;
    }

    public final List a() {
        return kotlin.collections.o.h(this.f19950a);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return kc.d.t(kotlin.collections.o.h(this.f19950a), kotlin.collections.o.h(((d) obj).f19950a));
    }

    public final int hashCode() {
        return kotlin.collections.o.h(this.f19950a).hashCode();
    }

    public final String toString() {
        return B.m("DatabaseReferencePlatform(path=", this.f19950a, ")");
    }
}
