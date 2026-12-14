package h0;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import y.C5248F;

/* renamed from: h0.r0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3506r0 implements InterfaceC3476c {

    /* renamed from: a, reason: collision with root package name */
    public final y.y f45904a = new y.y();

    /* renamed from: b, reason: collision with root package name */
    public final C5248F f45905b = new C5248F();

    /* renamed from: c, reason: collision with root package name */
    public final Object f45906c;

    public C3506r0(Object obj) {
        this.f45906c = obj;
    }

    public final void a(com.google.android.gms.auth.api.signin.internal.i iVar, p0.i iVar2) {
        Exception exc;
        y.y yVar = this.f45904a;
        int i10 = yVar.f57932b;
        C5248F c5248f = new C5248F();
        int i11 = 0;
        int i12 = 0;
        while (true) {
            C5248F c5248f2 = this.f45905b;
            if (i11 >= i10) {
                if (i12 != c5248f2.f57894b) {
                    AbstractC3508t.c("Applier operation size mismatch");
                }
                c5248f2.i();
                yVar.f57932b = 0;
                iVar.h();
                return;
            }
            int i13 = i11 + 1;
            try {
                try {
                    switch (yVar.a(i11)) {
                        case 0:
                            iVar.q();
                            i11 = i13;
                        case 1:
                            int i14 = i12 + 1;
                            iVar.m(c5248f2.b(i12));
                            i12 = i14;
                            i11 = i13;
                        case 2:
                            int i15 = i11 + 2;
                            i11 += 3;
                            iVar.d(yVar.a(i13), yVar.a(i15));
                        case 3:
                            int i16 = i11 + 2;
                            try {
                                int i17 = i11 + 3;
                                try {
                                    i11 += 4;
                                    iVar.c(yVar.a(i13), yVar.a(i16), yVar.a(i17));
                                } catch (Exception e10) {
                                    exc = e10;
                                    i11 = i17;
                                    break;
                                }
                            } catch (Exception e11) {
                                exc = e11;
                                i11 = i16;
                                break;
                            }
                        case 4:
                            iVar.t();
                            i11 = i13;
                        case 5:
                            i11 += 2;
                            int i18 = i12 + 1;
                            iVar.k(yVar.a(i13), c5248f2.b(i12));
                            i12 = i18;
                        case 6:
                            i11 += 2;
                            try {
                                yVar.a(i13);
                                int i19 = i12 + 1;
                                i12 = i19;
                            } catch (Exception e12) {
                                exc = e12;
                                break;
                            }
                        case 7:
                            int i20 = i12 + 1;
                            Object b7 = c5248f2.b(i12);
                            Intrinsics.b(b7, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
                            kotlin.jvm.internal.A.e(2, b7);
                            i12 += 2;
                            iVar.e(c5248f2.b(i20), (Function2) b7);
                            i11 = i13;
                        case 8:
                            Object obj = iVar.f28679d;
                            if (obj instanceof InterfaceC3490j) {
                                InterfaceC3490j interfaceC3490j = (InterfaceC3490j) obj;
                                if (iVar2.f53799f.m(interfaceC3490j)) {
                                    interfaceC3490j.a();
                                }
                            }
                            c5248f.g(obj);
                            iVar.n();
                            i11 = i13;
                        default:
                            i11 = i13;
                    }
                } catch (Throwable th2) {
                    iVar.h();
                    throw th2;
                }
            } catch (Exception e13) {
                exc = e13;
                i11 = i13;
            }
            exc = e12;
            throw new C3494l(c5248f2, c5248f, yVar, i11, exc);
        }
    }

    @Override // h0.InterfaceC3476c
    public final void c(int i10, int i11, int i12) {
        y.y yVar = this.f45904a;
        yVar.c(3);
        yVar.c(i10);
        yVar.c(i11);
        yVar.c(i12);
    }

    @Override // h0.InterfaceC3476c
    public final void d(int i10, int i11) {
        y.y yVar = this.f45904a;
        yVar.c(2);
        yVar.c(i10);
        yVar.c(i11);
    }

    @Override // h0.InterfaceC3476c
    public final void e(Object obj, Function2 function2) {
        this.f45904a.c(7);
        C5248F c5248f = this.f45905b;
        c5248f.g(function2);
        c5248f.g(obj);
    }

    @Override // h0.InterfaceC3476c
    public final void f(int i10, Object obj) {
        y.y yVar = this.f45904a;
        yVar.c(6);
        yVar.c(i10);
        this.f45905b.g(obj);
    }

    @Override // h0.InterfaceC3476c
    public final Object i() {
        return this.f45906c;
    }

    @Override // h0.InterfaceC3476c
    public final void k(int i10, Object obj) {
        y.y yVar = this.f45904a;
        yVar.c(5);
        yVar.c(i10);
        this.f45905b.g(obj);
    }

    @Override // h0.InterfaceC3476c
    public final void m(Object obj) {
        this.f45904a.c(1);
        this.f45905b.g(obj);
    }

    @Override // h0.InterfaceC3476c
    public final void n() {
        this.f45904a.c(8);
    }

    @Override // h0.InterfaceC3476c
    public final void q() {
        this.f45904a.c(0);
    }
}
