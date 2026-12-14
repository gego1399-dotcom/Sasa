package defpackage;

import java.util.List;
import kotlin.collections.o;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final Boolean f19417a;

    public a(Boolean bool) {
        this.f19417a = bool;
    }

    public final List a() {
        return o.h(this.f19417a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && Intrinsics.areEqual(this.f19417a, ((a) obj).f19417a);
    }

    public final int hashCode() {
        Boolean bool = this.f19417a;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public final String toString() {
        return "IsEnabledMessage(enabled=" + this.f19417a + ")";
    }
}
