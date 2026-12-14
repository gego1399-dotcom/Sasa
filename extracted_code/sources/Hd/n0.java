package hd;

import java.util.Map;

/* loaded from: classes3.dex */
public final class n0 extends S {

    /* renamed from: d, reason: collision with root package name */
    public final transient N f46309d;

    /* renamed from: e, reason: collision with root package name */
    public final transient Object[] f46310e;

    /* renamed from: f, reason: collision with root package name */
    public final transient int f46311f;

    public n0(N n, Object[] objArr, int i10) {
        this.f46309d = n;
        this.f46310e = objArr;
        this.f46311f = i10;
    }

    @Override // hd.S
    public final J D() {
        return new m0(this);
    }

    @Override // hd.C, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f46309d.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // hd.C
    public final int n(int i10, Object[] objArr) {
        return f().n(i10, objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f46311f;
    }

    @Override // hd.C
    public final boolean w() {
        return true;
    }

    @Override // hd.S, hd.C
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // hd.C
    /* renamed from: x */
    public final cc.i iterator() {
        return f().listIterator(0);
    }
}
