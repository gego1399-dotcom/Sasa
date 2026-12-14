package com.google.crypto.tink.shaded.protobuf;

import A.AbstractC0032a;

/* loaded from: classes3.dex */
public final class V implements e0 {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC2606a f32906a;

    /* renamed from: b, reason: collision with root package name */
    public final h0 f32907b;

    /* renamed from: c, reason: collision with root package name */
    public final AbstractC2623s f32908c;

    public V(h0 h0Var, AbstractC2623s abstractC2623s, AbstractC2606a abstractC2606a) {
        this.f32907b = h0Var;
        abstractC2623s.getClass();
        this.f32908c = abstractC2623s;
        this.f32906a = abstractC2606a;
    }

    public static V k(h0 h0Var, AbstractC2623s abstractC2623s, AbstractC2606a abstractC2606a) {
        return new V(h0Var, abstractC2623s, abstractC2606a);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final void a(Object obj) {
        ((j0) this.f32907b).getClass();
        ((A) obj).unknownFields.f32939e = false;
        ((C2624t) this.f32908c).getClass();
        A.B.u(obj);
        throw null;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final boolean b(Object obj) {
        ((C2624t) this.f32908c).getClass();
        A.B.u(obj);
        throw null;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final Object c() {
        return ((AbstractC2629y) ((A) this.f32906a).f(5)).b();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final void d(Object obj, C2620o c2620o) {
        ((C2624t) this.f32908c).getClass();
        A.B.u(obj);
        throw null;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final void e(Object obj, byte[] bArr, int i10, int i11, C2609d c2609d) {
        A a2 = (A) obj;
        if (a2.unknownFields == i0.f32934f) {
            a2.unknownFields = i0.b();
        }
        throw AbstractC0032a.d(obj);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final void f(Object obj, d0 d0Var, r rVar) {
        ((j0) this.f32907b).getClass();
        A a2 = (A) obj;
        if (a2.unknownFields == i0.f32934f) {
            a2.unknownFields = i0.b();
        }
        ((C2624t) this.f32908c).getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final boolean g(A a2, A a10) {
        j0 j0Var = (j0) this.f32907b;
        j0Var.getClass();
        i0 i0Var = a2.unknownFields;
        j0Var.getClass();
        return i0Var.equals(a10.unknownFields);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final int h(A a2) {
        ((j0) this.f32907b).getClass();
        return a2.unknownFields.hashCode();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final int i(AbstractC2606a abstractC2606a) {
        ((j0) this.f32907b).getClass();
        i0 i0Var = ((A) abstractC2606a).unknownFields;
        int i10 = i0Var.f32938d;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < i0Var.f32935a; i12++) {
            int i13 = i0Var.f32936b[i12] >>> 3;
            i11 += C2618m.X0(3, (AbstractC2615j) i0Var.f32937c[i12]) + C2618m.f1(i13) + C2618m.e1(2) + (C2618m.e1(1) * 2);
        }
        i0Var.f32938d = i11;
        return i11;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final void j(A a2, A a10) {
        f0.w(this.f32907b, a2, a10);
    }
}
