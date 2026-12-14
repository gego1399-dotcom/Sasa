package ei;

import A.B;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ei.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3217a {

    /* renamed from: a, reason: collision with root package name */
    public final String f44121a;

    /* renamed from: b, reason: collision with root package name */
    public final String f44122b;

    public C3217a(String code, String str) {
        Intrinsics.d(code, "code");
        this.f44121a = code;
        this.f44122b = str;
    }

    public final List a() {
        return CollectionsKt.listOf(this.f44121a, this.f44122b);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), C3217a.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C3217a c3217a = (C3217a) obj;
        return com.bumptech.glide.c.m(this.f44121a, c3217a.f44121a) && com.bumptech.glide.c.m(this.f44122b, c3217a.f44122b);
    }

    public final int hashCode() {
        return com.bumptech.glide.c.n(this.f44122b) + ((com.bumptech.glide.c.n(this.f44121a) + (C3217a.class.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return B.o("CacheRetrievalError(code=", this.f44121a, ", message=", this.f44122b, ")");
    }
}
