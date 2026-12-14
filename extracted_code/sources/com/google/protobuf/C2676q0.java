package com.google.protobuf;

import A.AbstractC0032a;
import com.google.android.gms.internal.identity.C2111q;

/* renamed from: com.google.protobuf.q0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2676q0 implements y0 {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC2668m0 f33513a;

    /* renamed from: b, reason: collision with root package name */
    public final E0 f33514b;

    /* renamed from: c, reason: collision with root package name */
    public final C2689y f33515c;

    public C2676q0(E0 e02, C2689y c2689y, InterfaceC2668m0 interfaceC2668m0) {
        this.f33514b = e02;
        c2689y.getClass();
        this.f33515c = c2689y;
        this.f33513a = interfaceC2668m0;
    }

    public static C2676q0 k(E0 e02, C2689y c2689y, InterfaceC2668m0 interfaceC2668m0) {
        return new C2676q0(e02, c2689y, interfaceC2668m0);
    }

    @Override // com.google.protobuf.y0
    public final void a(Object obj) {
        ((G0) this.f33514b).getClass();
        ((J) obj).unknownFields.f33378e = false;
        this.f33515c.getClass();
        A.B.u(obj);
        throw null;
    }

    @Override // com.google.protobuf.y0
    public final boolean b(Object obj) {
        this.f33515c.getClass();
        A.B.u(obj);
        throw null;
    }

    @Override // com.google.protobuf.y0
    public final Object c() {
        InterfaceC2668m0 interfaceC2668m0 = this.f33513a;
        return interfaceC2668m0 instanceof J ? ((J) interfaceC2668m0).newMutableInstance() : interfaceC2668m0.newBuilderForType().buildPartial();
    }

    @Override // com.google.protobuf.y0
    public final void d(Object obj, Object obj2) {
        z0.x(this.f33514b, obj, obj2);
    }

    @Override // com.google.protobuf.y0
    public final void e(Object obj, C2111q c2111q) {
        this.f33515c.getClass();
        A.B.u(obj);
        throw null;
    }

    @Override // com.google.protobuf.y0
    public final void f(Object obj, byte[] bArr, int i10, int i11, com.google.android.gms.internal.auth.P p10) {
        J j10 = (J) obj;
        if (j10.unknownFields == F0.f33373f) {
            j10.unknownFields = new F0();
        }
        throw AbstractC0032a.d(obj);
    }

    @Override // com.google.protobuf.y0
    public final void g(Object obj, C2673p c2673p, C2688x c2688x) {
        this.f33514b.a(obj);
        this.f33515c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // com.google.protobuf.y0
    public final int h(J j10) {
        ((G0) this.f33514b).getClass();
        return j10.unknownFields.hashCode();
    }

    @Override // com.google.protobuf.y0
    public final int i(J j10) {
        ((G0) this.f33514b).getClass();
        F0 f02 = j10.unknownFields;
        int i10 = f02.f33377d;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < f02.f33374a; i12++) {
            int i13 = f02.f33375b[i12] >>> 3;
            i11 += AbstractC2680t.e0(3, (AbstractC2663k) f02.f33376c[i12]) + AbstractC2680t.E0(2, i13) + (AbstractC2680t.D0(1) * 2);
        }
        f02.f33377d = i11;
        return i11;
    }

    @Override // com.google.protobuf.y0
    public final boolean j(J j10, J j11) {
        G0 g02 = (G0) this.f33514b;
        g02.getClass();
        F0 f02 = j10.unknownFields;
        g02.getClass();
        return f02.equals(j11.unknownFields);
    }
}
