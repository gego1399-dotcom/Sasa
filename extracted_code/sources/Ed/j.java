package ed;

import java.util.Objects;

/* loaded from: classes3.dex */
public final class j extends h {

    /* renamed from: d, reason: collision with root package name */
    public static final j f44047d = new j(new Object[0]);

    /* renamed from: c, reason: collision with root package name */
    public final transient Object[] f44048c;

    public j(Object[] objArr) {
        this.f44048c = objArr;
    }

    @Override // ed.h, ed.AbstractC3202e
    public final int f(Object[] objArr) {
        System.arraycopy(this.f44048c, 0, objArr, 0, 0);
        return 0;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        K0.c.g(i10, 0);
        Object obj = this.f44048c[i10];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // ed.AbstractC3202e
    public final int n() {
        return 0;
    }

    @Override // ed.AbstractC3202e
    public final int r() {
        return 0;
    }

    @Override // ed.AbstractC3202e
    public final Object[] s() {
        return this.f44048c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return 0;
    }
}
