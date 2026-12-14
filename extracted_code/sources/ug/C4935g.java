package ug;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ug.g, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4935g {

    /* renamed from: a, reason: collision with root package name */
    public final Boolean f55656a;

    /* renamed from: b, reason: collision with root package name */
    public final Boolean f55657b;

    /* renamed from: c, reason: collision with root package name */
    public final Boolean f55658c;

    public C4935g(Boolean bool, Boolean bool2, Boolean bool3) {
        this.f55656a = bool;
        this.f55657b = bool2;
        this.f55658c = bool3;
    }

    public final List a() {
        return CollectionsKt.listOf(this.f55656a, this.f55657b, this.f55658c);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), C4935g.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C4935g c4935g = (C4935g) obj;
        return r0.r.f(this.f55656a, c4935g.f55656a) && r0.r.f(this.f55657b, c4935g.f55657b) && r0.r.f(this.f55658c, c4935g.f55658c);
    }

    public final int hashCode() {
        return r0.r.g(this.f55658c) + ((r0.r.g(this.f55657b) + ((r0.r.g(this.f55656a) + (C4935g.class.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "AppleConnectionOptions(notifyOnConnection=" + this.f55656a + ", notifyOnDisconnection=" + this.f55657b + ", notifyOnNotification=" + this.f55658c + ')';
    }
}
