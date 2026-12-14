package sk;

import Rh.C;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final String f54937a;

    public p(String str) {
        this.f54937a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p) && Intrinsics.areEqual(this.f54937a, ((p) obj).f54937a);
    }

    public final int hashCode() {
        return this.f54937a.hashCode();
    }

    public final String toString() {
        return C.s(new StringBuilder("MemberSignature(signature="), this.f54937a, ')');
    }
}
