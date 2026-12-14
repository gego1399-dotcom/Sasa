package cc;

import Rd.A0;
import java.util.Objects;

/* loaded from: classes.dex */
public final class h extends g {

    /* renamed from: e, reason: collision with root package name */
    public static final h f23679e = new h(0, new Object[0]);

    /* renamed from: c, reason: collision with root package name */
    public final transient Object[] f23680c;

    /* renamed from: d, reason: collision with root package name */
    public final transient int f23681d;

    public h(int i10, Object[] objArr) {
        this.f23680c = objArr;
        this.f23681d = i10;
    }

    @Override // cc.b
    public final Object[] f() {
        return this.f23680c;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        A0.V(i10, this.f23681d);
        Object obj = this.f23680c[i10];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // cc.b
    public final int n() {
        return 0;
    }

    @Override // cc.b
    public final int r() {
        return this.f23681d;
    }

    @Override // cc.b
    public final boolean s() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f23681d;
    }

    @Override // cc.g, cc.b
    public final int t(Object[] objArr) {
        Object[] objArr2 = this.f23680c;
        int i10 = this.f23681d;
        System.arraycopy(objArr2, 0, objArr, 0, i10);
        return i10;
    }
}
