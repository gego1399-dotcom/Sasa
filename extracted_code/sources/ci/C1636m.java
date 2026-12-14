package ci;

import android.content.Context;
import android.util.SparseBooleanArray;
import g0.AbstractC3328c;
import h1.AbstractC3533l;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import z2.C5386l;

/* renamed from: ci.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1636m implements InterfaceC1607C {

    /* renamed from: d, reason: collision with root package name */
    public static ai.i f23979d;

    /* renamed from: b, reason: collision with root package name */
    public boolean f23980b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f23981c;

    public C1636m(Hh.H h6) {
        this.f23981c = h6;
        this.f23980b = true;
    }

    public void a(int i10) {
        P4.y.x(!this.f23980b);
        ((SparseBooleanArray) this.f23981c).append(i10, true);
    }

    public C5386l b() {
        P4.y.x(!this.f23980b);
        this.f23980b = true;
        return new C5386l((SparseBooleanArray) this.f23981c);
    }

    public void c() {
        this.f23980b = false;
    }

    public void d(int i10) {
        this.f23980b = true;
        if (f23979d != null) {
            int d7 = AbstractC3328c.d(i10);
            if (d7 == 0) {
                S0.b(f23979d, G0.f23785c);
            } else if (d7 != 1) {
                S0.a(f23979d, new C1628i("Unknown renderer type", "Initialized with unknown renderer type", AbstractC3533l.A(i10)));
            } else {
                S0.b(f23979d, G0.f23786d);
            }
            f23979d = null;
        }
    }

    public void e(byte b7) {
        ((Hh.H) this.f23981c).h(String.valueOf(b7));
    }

    public void f(char c2) {
        Hh.H h6 = (Hh.H) this.f23981c;
        h6.b(h6.f6531b, 1);
        char[] cArr = (char[]) h6.f6532c;
        int i10 = h6.f6531b;
        h6.f6531b = i10 + 1;
        cArr[i10] = c2;
    }

    public void g(int i10) {
        ((Hh.H) this.f23981c).h(String.valueOf(i10));
    }

    public void h(long j10) {
        ((Hh.H) this.f23981c).h(String.valueOf(j10));
    }

    public void i(String v10) {
        Intrinsics.d(v10, "v");
        ((Hh.H) this.f23981c).h(v10);
    }

    public void j(short s6) {
        ((Hh.H) this.f23981c).h(String.valueOf(s6));
    }

    public void k(String value) {
        int i10;
        Intrinsics.d(value, "value");
        Hh.H h6 = (Hh.H) this.f23981c;
        h6.b(h6.f6531b, value.length() + 2);
        char[] cArr = (char[]) h6.f6532c;
        int i11 = h6.f6531b;
        int i12 = i11 + 1;
        cArr[i11] = '\"';
        int length = value.length();
        value.getChars(0, length, cArr, i12);
        int i13 = length + i12;
        int i14 = i12;
        while (i14 < i13) {
            char c2 = cArr[i14];
            byte[] bArr = yl.F.f58586b;
            if (c2 < bArr.length && bArr[c2] != 0) {
                int length2 = value.length();
                for (int i15 = i14 - i12; i15 < length2; i15++) {
                    h6.b(i14, 2);
                    char charAt = value.charAt(i15);
                    byte[] bArr2 = yl.F.f58586b;
                    if (charAt < bArr2.length) {
                        byte b7 = bArr2[charAt];
                        if (b7 == 0) {
                            i10 = i14 + 1;
                            ((char[]) h6.f6532c)[i14] = charAt;
                        } else {
                            if (b7 == 1) {
                                String str = yl.F.f58585a[charAt];
                                Intrinsics.checkNotNull(str);
                                h6.b(i14, str.length());
                                str.getChars(0, str.length(), (char[]) h6.f6532c, i14);
                                int length3 = str.length() + i14;
                                h6.f6531b = length3;
                                i14 = length3;
                            } else {
                                char[] cArr2 = (char[]) h6.f6532c;
                                cArr2[i14] = '\\';
                                cArr2[i14 + 1] = (char) b7;
                                i14 += 2;
                                h6.f6531b = i14;
                            }
                        }
                    } else {
                        i10 = i14 + 1;
                        ((char[]) h6.f6532c)[i14] = charAt;
                    }
                    i14 = i10;
                }
                h6.b(i14, 1);
                ((char[]) h6.f6532c)[i14] = '\"';
                h6.f6531b = i14 + 1;
                return;
            }
            i14++;
        }
        cArr[i13] = '\"';
        h6.f6531b = i13 + 1;
    }

    public void l() {
    }

    public void m() {
    }

    public C1636m(Context context, Sh.f binaryMessenger) {
        this.f23980b = false;
        this.f23981c = context;
        InterfaceC1607C.f23746a.getClass();
        Intrinsics.d(binaryMessenger, "binaryMessenger");
        Lazy lazy = C1606B.f23743b;
        Object obj = null;
        Em.X x10 = new Em.X(binaryMessenger, "dev.flutter.pigeon.google_maps_flutter_android.MapsInitializerApi.initializeWithPreferredRenderer", (Sh.n) lazy.getValue(), obj, 3);
        final int i10 = 0;
        x10.q(new Sh.b(this) { // from class: ci.A

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1636m f23738b;

            {
                this.f23738b = this;
            }

            @Override // Sh.b
            public final void d(Object obj2, Rh.J j10) {
                List L10;
                switch (i10) {
                    case 0:
                        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        G0 g02 = (G0) ((List) obj2).get(0);
                        ai.i iVar = new ai.i(j10, 4);
                        C1636m c1636m = this.f23738b;
                        if (c1636m.f23980b || C1636m.f23979d != null) {
                            S0.a(iVar, new C1628i("Renderer already initialized", "Renderer initialization called multiple times", null));
                            return;
                        }
                        C1636m.f23979d = iVar;
                        jc.g.F((Context) c1636m.f23981c, AbstractC1626h.q(g02), c1636m);
                        return;
                    default:
                        try {
                            try {
                                jc.f fVar = new jc.f((Context) this.f23738b.f23981c);
                                fVar.a(null);
                                fVar.d();
                                fVar.c();
                                fVar.b();
                                L10 = kotlin.collections.o.h(null);
                            } catch (Exception e10) {
                                throw new C1628i("Could not warm up", e10.toString(), null);
                            }
                        } catch (Throwable th2) {
                            L10 = android.support.v4.media.session.a.L(th2);
                        }
                        j10.k(L10);
                        return;
                }
            }
        });
        Em.X x11 = new Em.X(binaryMessenger, "dev.flutter.pigeon.google_maps_flutter_android.MapsInitializerApi.warmup", (Sh.n) lazy.getValue(), obj, 3);
        final int i11 = 1;
        x11.q(new Sh.b(this) { // from class: ci.A

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1636m f23738b;

            {
                this.f23738b = this;
            }

            @Override // Sh.b
            public final void d(Object obj2, Rh.J j10) {
                List L10;
                switch (i11) {
                    case 0:
                        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        G0 g02 = (G0) ((List) obj2).get(0);
                        ai.i iVar = new ai.i(j10, 4);
                        C1636m c1636m = this.f23738b;
                        if (c1636m.f23980b || C1636m.f23979d != null) {
                            S0.a(iVar, new C1628i("Renderer already initialized", "Renderer initialization called multiple times", null));
                            return;
                        }
                        C1636m.f23979d = iVar;
                        jc.g.F((Context) c1636m.f23981c, AbstractC1626h.q(g02), c1636m);
                        return;
                    default:
                        try {
                            try {
                                jc.f fVar = new jc.f((Context) this.f23738b.f23981c);
                                fVar.a(null);
                                fVar.d();
                                fVar.c();
                                fVar.b();
                                L10 = kotlin.collections.o.h(null);
                            } catch (Exception e10) {
                                throw new C1628i("Could not warm up", e10.toString(), null);
                            }
                        } catch (Throwable th2) {
                            L10 = android.support.v4.media.session.a.L(th2);
                        }
                        j10.k(L10);
                        return;
                }
            }
        });
    }

    public C1636m() {
        this.f23981c = new SparseBooleanArray();
    }

    public C1636m(boolean z5, String[] strArr) {
        this.f23980b = z5;
        this.f23981c = strArr;
    }
}
