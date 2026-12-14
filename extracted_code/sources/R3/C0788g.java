package R3;

import C2.AbstractC0209b;
import java.util.Collections;
import java.util.List;
import z2.C5387m;

/* renamed from: R3.g, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0788g implements h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13537a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f13538b;

    /* renamed from: c, reason: collision with root package name */
    public long f13539c;

    /* renamed from: d, reason: collision with root package name */
    public int f13540d;

    /* renamed from: e, reason: collision with root package name */
    public int f13541e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f13542f;

    /* renamed from: g, reason: collision with root package name */
    public Object f13543g;

    public C0788g(List list) {
        this.f13537a = 0;
        this.f13542f = list;
        this.f13543g = new k3.F[list.size()];
        this.f13539c = -9223372036854775807L;
    }

    @Override // R3.h
    public final void a(C2.y yVar) {
        boolean z5;
        boolean z6;
        switch (this.f13537a) {
            case 0:
                if (this.f13538b) {
                    if (this.f13540d == 2) {
                        if (yVar.a() == 0) {
                            z6 = false;
                        } else {
                            if (yVar.z() != 32) {
                                this.f13538b = false;
                            }
                            this.f13540d--;
                            z6 = this.f13538b;
                        }
                        if (!z6) {
                        }
                    }
                    if (this.f13540d == 1) {
                        if (yVar.a() == 0) {
                            z5 = false;
                        } else {
                            if (yVar.z() != 0) {
                                this.f13538b = false;
                            }
                            this.f13540d--;
                            z5 = this.f13538b;
                        }
                        if (!z5) {
                        }
                    }
                    int i10 = yVar.f2400b;
                    int a2 = yVar.a();
                    for (k3.F f6 : (k3.F[]) this.f13543g) {
                        yVar.M(i10);
                        f6.c(a2, yVar);
                    }
                    this.f13541e += a2;
                    break;
                }
                break;
            default:
                C2.y yVar2 = (C2.y) this.f13542f;
                ((k3.F) this.f13543g).getClass();
                if (this.f13538b) {
                    int a10 = yVar.a();
                    int i11 = this.f13541e;
                    if (i11 < 10) {
                        int min = Math.min(a10, 10 - i11);
                        System.arraycopy(yVar.f2399a, yVar.f2400b, yVar2.f2399a, this.f13541e, min);
                        if (this.f13541e + min == 10) {
                            yVar2.M(0);
                            if (73 != yVar2.z() || 68 != yVar2.z() || 51 != yVar2.z()) {
                                AbstractC0209b.g("Id3Reader", "Discarding invalid ID3 tag");
                                this.f13538b = false;
                                break;
                            } else {
                                yVar2.N(3);
                                this.f13540d = yVar2.y() + 10;
                            }
                        }
                    }
                    int min2 = Math.min(a10, this.f13540d - this.f13541e);
                    ((k3.F) this.f13543g).c(min2, yVar);
                    this.f13541e += min2;
                    break;
                }
                break;
        }
    }

    @Override // R3.h
    public final void c() {
        switch (this.f13537a) {
            case 0:
                this.f13538b = false;
                this.f13539c = -9223372036854775807L;
                break;
            default:
                this.f13538b = false;
                this.f13539c = -9223372036854775807L;
                break;
        }
    }

    @Override // R3.h
    public final void d(boolean z5) {
        int i10;
        switch (this.f13537a) {
            case 0:
                if (this.f13538b) {
                    P4.y.x(this.f13539c != -9223372036854775807L);
                    for (k3.F f6 : (k3.F[]) this.f13543g) {
                        f6.d(this.f13539c, 1, this.f13541e, 0, null);
                    }
                    this.f13538b = false;
                    break;
                }
                break;
            default:
                ((k3.F) this.f13543g).getClass();
                if (this.f13538b && (i10 = this.f13540d) != 0 && this.f13541e == i10) {
                    P4.y.x(this.f13539c != -9223372036854775807L);
                    ((k3.F) this.f13543g).d(this.f13539c, 1, this.f13540d, 0, null);
                    this.f13538b = false;
                    break;
                }
                break;
        }
    }

    @Override // R3.h
    public final void e(k3.p pVar, F f6) {
        switch (this.f13537a) {
            case 0:
                k3.F[] fArr = (k3.F[]) this.f13543g;
                for (int i10 = 0; i10 < fArr.length; i10++) {
                    E e10 = (E) ((List) this.f13542f).get(i10);
                    f6.a();
                    f6.d();
                    k3.F B10 = pVar.B(f6.f13471d, 3);
                    C5387m c5387m = new C5387m();
                    f6.d();
                    c5387m.f58915a = f6.f13472e;
                    c5387m.f58926l = z2.E.p("video/mp2t");
                    c5387m.m = z2.E.p("application/dvbsubs");
                    c5387m.f58928p = Collections.singletonList(e10.f13467b);
                    c5387m.f58918d = e10.f13466a;
                    A.B.A(c5387m, B10);
                    fArr[i10] = B10;
                }
                break;
            default:
                f6.a();
                f6.d();
                k3.F B11 = pVar.B(f6.f13471d, 5);
                this.f13543g = B11;
                C5387m c5387m2 = new C5387m();
                f6.d();
                c5387m2.f58915a = f6.f13472e;
                c5387m2.f58926l = z2.E.p("video/mp2t");
                c5387m2.m = z2.E.p("application/id3");
                A.B.A(c5387m2, B11);
                break;
        }
    }

    @Override // R3.h
    public final void f(int i10, long j10) {
        switch (this.f13537a) {
            case 0:
                if ((i10 & 4) != 0) {
                    this.f13538b = true;
                    this.f13539c = j10;
                    this.f13541e = 0;
                    this.f13540d = 2;
                    break;
                }
                break;
            default:
                if ((i10 & 4) != 0) {
                    this.f13538b = true;
                    this.f13539c = j10;
                    this.f13540d = 0;
                    this.f13541e = 0;
                    break;
                }
                break;
        }
    }

    public C0788g() {
        this.f13537a = 1;
        this.f13542f = new C2.y(10);
        this.f13539c = -9223372036854775807L;
    }
}
