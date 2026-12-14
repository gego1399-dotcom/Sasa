package ci;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class L {

    /* renamed from: a, reason: collision with root package name */
    public final String f23818a;

    /* renamed from: b, reason: collision with root package name */
    public final String f23819b;

    public L(String str, String str2) {
        this.f23818a = str;
        this.f23819b = str2;
    }

    public final List a() {
        return CollectionsKt.listOf(this.f23818a, this.f23819b);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), L.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        L l10 = (L) obj;
        return android.support.v4.media.session.a.n(this.f23818a, l10.f23818a) && android.support.v4.media.session.a.n(this.f23819b, l10.f23819b);
    }

    public final int hashCode() {
        return android.support.v4.media.session.a.p(this.f23819b) + ((android.support.v4.media.session.a.p(this.f23818a) + (L.class.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return A.B.o("PlatformBitmapAsset(name=", this.f23818a, ", pkg=", this.f23819b, ")");
    }
}
