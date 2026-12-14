package androidx.datastore.preferences.protobuf;

/* loaded from: classes3.dex */
public final class S implements a0 {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC1267a f21238a;

    /* renamed from: b, reason: collision with root package name */
    public final f0 f21239b;

    /* renamed from: c, reason: collision with root package name */
    public final C1283q f21240c;

    public S(f0 f0Var, C1283q c1283q, AbstractC1267a abstractC1267a) {
        this.f21239b = f0Var;
        c1283q.getClass();
        this.f21240c = c1283q;
        this.f21238a = abstractC1267a;
    }

    public static S j(f0 f0Var, C1283q c1283q, AbstractC1267a abstractC1267a) {
        return new S(f0Var, c1283q, abstractC1267a);
    }

    @Override // androidx.datastore.preferences.protobuf.a0
    public final void a(Object obj) {
        ((h0) this.f21239b).getClass();
        g0 g0Var = ((AbstractC1290y) obj).unknownFields;
        if (g0Var.f21279e) {
            g0Var.f21279e = false;
        }
        this.f21240c.getClass();
        A.B.u(obj);
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.a0
    public final boolean b(Object obj) {
        this.f21240c.getClass();
        A.B.u(obj);
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.a0
    public final AbstractC1290y c() {
        AbstractC1267a abstractC1267a = this.f21238a;
        return abstractC1267a instanceof AbstractC1290y ? ((AbstractC1290y) abstractC1267a).i() : ((AbstractC1288w) ((AbstractC1290y) abstractC1267a).c(5)).b();
    }

    @Override // androidx.datastore.preferences.protobuf.a0
    public final void d(Object obj, Object obj2) {
        b0.k(this.f21239b, obj, obj2);
    }

    @Override // androidx.datastore.preferences.protobuf.a0
    public final void e(Object obj, J j10) {
        this.f21240c.getClass();
        A.B.u(obj);
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.a0
    public final void f(Object obj, C1277k c1277k, C1282p c1282p) {
        this.f21239b.a(obj);
        this.f21240c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // androidx.datastore.preferences.protobuf.a0
    public final int g(AbstractC1290y abstractC1290y) {
        ((h0) this.f21239b).getClass();
        g0 g0Var = abstractC1290y.unknownFields;
        int i10 = g0Var.f21278d;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < g0Var.f21275a; i12++) {
            int i13 = g0Var.f21276b[i12] >>> 3;
            i11 += C1279m.c1(3, (C1273g) g0Var.f21277c[i12]) + C1279m.f1(i13) + C1279m.e1(2) + (C1279m.e1(1) * 2);
        }
        g0Var.f21278d = i11;
        return i11;
    }

    @Override // androidx.datastore.preferences.protobuf.a0
    public final int h(AbstractC1290y abstractC1290y) {
        ((h0) this.f21239b).getClass();
        return abstractC1290y.unknownFields.hashCode();
    }

    @Override // androidx.datastore.preferences.protobuf.a0
    public final boolean i(AbstractC1290y abstractC1290y, AbstractC1290y abstractC1290y2) {
        h0 h0Var = (h0) this.f21239b;
        h0Var.getClass();
        g0 g0Var = abstractC1290y.unknownFields;
        h0Var.getClass();
        return g0Var.equals(abstractC1290y2.unknownFields);
    }
}
