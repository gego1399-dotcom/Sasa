package hd;

import java.util.AbstractMap;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class m0 extends J {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n0 f46305c;

    public m0(n0 n0Var) {
        this.f46305c = n0Var;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        n0 n0Var = this.f46305c;
        P4.y.n(i10, n0Var.f46311f);
        Object[] objArr = n0Var.f46310e;
        int i11 = i10 * 2;
        Object obj = objArr[i11];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i11 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f46305c.f46311f;
    }

    @Override // hd.C
    public final boolean w() {
        return true;
    }

    @Override // hd.J, hd.C
    public Object writeReplace() {
        return super.writeReplace();
    }
}
