package jk;

import kotlin.jvm.internal.Intrinsics;
import zk.C5435f;

/* renamed from: jk.J, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3968J {

    /* renamed from: a, reason: collision with root package name */
    public final C5435f f50197a;

    /* renamed from: b, reason: collision with root package name */
    public final String f50198b;

    public C3968J(C5435f c5435f, String signature) {
        Intrinsics.d(signature, "signature");
        this.f50197a = c5435f;
        this.f50198b = signature;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3968J)) {
            return false;
        }
        C3968J c3968j = (C3968J) obj;
        return Intrinsics.areEqual(this.f50197a, c3968j.f50197a) && Intrinsics.areEqual(this.f50198b, c3968j.f50198b);
    }

    public final int hashCode() {
        return this.f50198b.hashCode() + (this.f50197a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("NameAndSignature(name=");
        sb2.append(this.f50197a);
        sb2.append(", signature=");
        return Rh.C.s(sb2, this.f50198b, ')');
    }
}
