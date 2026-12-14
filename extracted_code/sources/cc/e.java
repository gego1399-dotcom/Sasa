package cc;

import Rd.A0;

/* loaded from: classes.dex */
public final class e extends g {

    /* renamed from: c, reason: collision with root package name */
    public final transient g f23674c;

    public e(g gVar) {
        this.f23674c = gVar;
    }

    @Override // cc.g, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f23674c.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i10) {
        g gVar = this.f23674c;
        A0.V(i10, gVar.size());
        return gVar.get((gVar.size() - 1) - i10);
    }

    @Override // cc.g, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.f23674c.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r0.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // cc.g, java.util.List
    public final int lastIndexOf(Object obj) {
        int indexOf = this.f23674c.indexOf(obj);
        if (indexOf >= 0) {
            return (r0.size() - 1) - indexOf;
        }
        return -1;
    }

    @Override // cc.b
    public final boolean s() {
        return this.f23674c.s();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f23674c.size();
    }

    @Override // cc.g
    public final g w() {
        return this.f23674c;
    }

    @Override // cc.g, java.util.List
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public final g subList(int i10, int i11) {
        g gVar = this.f23674c;
        A0.X(i10, i11, gVar.size());
        return gVar.subList(gVar.size() - i11, gVar.size() - i10).w();
    }
}
