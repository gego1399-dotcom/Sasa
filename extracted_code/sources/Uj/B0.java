package Uj;

import java.lang.ref.WeakReference;

/* loaded from: classes4.dex */
public final class B0 {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f16244a;

    /* renamed from: b, reason: collision with root package name */
    public final int f16245b;

    public B0(ClassLoader classLoader) {
        this.f16244a = new WeakReference(classLoader);
        this.f16245b = System.identityHashCode(classLoader);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof B0) && this.f16244a.get() == ((B0) obj).f16244a.get();
    }

    public final int hashCode() {
        return this.f16245b;
    }

    public final String toString() {
        String obj;
        ClassLoader classLoader = (ClassLoader) this.f16244a.get();
        return (classLoader == null || (obj = classLoader.toString()) == null) ? "<null>" : obj;
    }
}
