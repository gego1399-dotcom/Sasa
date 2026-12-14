package Ek;

import Qk.AbstractC0744z;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class p extends r {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0744z f4305a;

    public p(AbstractC0744z abstractC0744z) {
        this.f4305a = abstractC0744z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p) && Intrinsics.areEqual(this.f4305a, ((p) obj).f4305a);
    }

    public final int hashCode() {
        return this.f4305a.hashCode();
    }

    public final String toString() {
        return "LocalClass(type=" + this.f4305a + ')';
    }
}
