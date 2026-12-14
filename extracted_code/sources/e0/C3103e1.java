package e0;

import A0.C0076u;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: e0.e1, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3103e1 {

    /* renamed from: a, reason: collision with root package name */
    public final long f43574a = C0076u.f326h;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C3103e1) {
            return C0076u.c(this.f43574a, ((C3103e1) obj).f43574a) && Intrinsics.areEqual(null, null);
        }
        return false;
    }

    public final int hashCode() {
        int i10 = C0076u.f327i;
        return Long.hashCode(this.f43574a) * 31;
    }

    public final String toString() {
        return "RippleConfiguration(color=" + ((Object) C0076u.i(this.f43574a)) + ", rippleAlpha=null)";
    }
}
