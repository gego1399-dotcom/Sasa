package androidx.lifecycle;

import java.lang.reflect.Method;

/* renamed from: androidx.lifecycle.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1330d {

    /* renamed from: a, reason: collision with root package name */
    public final int f21713a;

    /* renamed from: b, reason: collision with root package name */
    public final Method f21714b;

    public C1330d(int i10, Method method) {
        this.f21713a = i10;
        this.f21714b = method;
        method.setAccessible(true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1330d)) {
            return false;
        }
        C1330d c1330d = (C1330d) obj;
        return this.f21713a == c1330d.f21713a && this.f21714b.getName().equals(c1330d.f21714b.getName());
    }

    public final int hashCode() {
        return this.f21714b.getName().hashCode() + (this.f21713a * 31);
    }
}
