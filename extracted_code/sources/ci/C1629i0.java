package ci;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ci.i0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1629i0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f23931a;

    public C1629i0(String str) {
        this.f23931a = str;
    }

    public final List a() {
        return kotlin.collections.o.h(this.f23931a);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), C1629i0.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return android.support.v4.media.session.a.n(this.f23931a, ((C1629i0) obj).f23931a);
    }

    public final int hashCode() {
        return android.support.v4.media.session.a.p(this.f23931a) + (C1629i0.class.hashCode() * 31);
    }

    public final String toString() {
        return A.B.m("PlatformClusterManager(identifier=", this.f23931a, ")");
    }
}
