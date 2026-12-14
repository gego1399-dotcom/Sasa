package y1;

import java.util.ArrayList;
import z1.C5369b;

/* loaded from: classes3.dex */
public final class g extends i {

    /* renamed from: A0, reason: collision with root package name */
    public float f58140A0;

    /* renamed from: B0, reason: collision with root package name */
    public float f58141B0;

    /* renamed from: C0, reason: collision with root package name */
    public int f58142C0;

    /* renamed from: D0, reason: collision with root package name */
    public int f58143D0;

    /* renamed from: E0, reason: collision with root package name */
    public int f58144E0;

    /* renamed from: F0, reason: collision with root package name */
    public int f58145F0;

    /* renamed from: G0, reason: collision with root package name */
    public int f58146G0;

    /* renamed from: H0, reason: collision with root package name */
    public int f58147H0;

    /* renamed from: I0, reason: collision with root package name */
    public int f58148I0;

    /* renamed from: J0, reason: collision with root package name */
    public ArrayList f58149J0;

    /* renamed from: K0, reason: collision with root package name */
    public d[] f58150K0;

    /* renamed from: L0, reason: collision with root package name */
    public d[] f58151L0;

    /* renamed from: M0, reason: collision with root package name */
    public int[] f58152M0;

    /* renamed from: N0, reason: collision with root package name */
    public d[] f58153N0;

    /* renamed from: O0, reason: collision with root package name */
    public int f58154O0;

    /* renamed from: f0, reason: collision with root package name */
    public int f58155f0;

    /* renamed from: g0, reason: collision with root package name */
    public int f58156g0;

    /* renamed from: h0, reason: collision with root package name */
    public int f58157h0;

    /* renamed from: i0, reason: collision with root package name */
    public int f58158i0;

    /* renamed from: j0, reason: collision with root package name */
    public int f58159j0;

    /* renamed from: k0, reason: collision with root package name */
    public int f58160k0;

    /* renamed from: l0, reason: collision with root package name */
    public boolean f58161l0;

    /* renamed from: m0, reason: collision with root package name */
    public int f58162m0;

    /* renamed from: n0, reason: collision with root package name */
    public int f58163n0;

    /* renamed from: o0, reason: collision with root package name */
    public C5369b f58164o0;

    /* renamed from: p0, reason: collision with root package name */
    public A1.e f58165p0;

    /* renamed from: q0, reason: collision with root package name */
    public int f58166q0;

    /* renamed from: r0, reason: collision with root package name */
    public int f58167r0;

    /* renamed from: s0, reason: collision with root package name */
    public int f58168s0;

    /* renamed from: t0, reason: collision with root package name */
    public int f58169t0;

    /* renamed from: u0, reason: collision with root package name */
    public int f58170u0;

    /* renamed from: v0, reason: collision with root package name */
    public int f58171v0;

    /* renamed from: w0, reason: collision with root package name */
    public float f58172w0;

    /* renamed from: x0, reason: collision with root package name */
    public float f58173x0;

    /* renamed from: y0, reason: collision with root package name */
    public float f58174y0;

    /* renamed from: z0, reason: collision with root package name */
    public float f58175z0;

    @Override // y1.i
    public final void B() {
        for (int i10 = 0; i10 < this.f58182e0; i10++) {
            d dVar = this.f58181d0[i10];
        }
    }

    public final int C(d dVar, int i10) {
        d dVar2;
        if (dVar != null) {
            int[] iArr = dVar.c0;
            if (iArr[1] == 3) {
                int i11 = dVar.f58096k;
                if (i11 != 0) {
                    if (i11 == 2) {
                        int i12 = (int) (dVar.f58101r * i10);
                        if (i12 != dVar.i()) {
                            E(iArr[0], dVar.l(), 1, i12, dVar);
                        }
                        return i12;
                    }
                    dVar2 = dVar;
                    if (i11 == 1) {
                        return dVar2.i();
                    }
                    if (i11 == 3) {
                        return (int) ((dVar2.l() * dVar2.f58070L) + 0.5f);
                    }
                }
            } else {
                dVar2 = dVar;
            }
            return dVar2.i();
        }
        return 0;
    }

    public final int D(d dVar, int i10) {
        d dVar2;
        if (dVar != null) {
            int[] iArr = dVar.c0;
            if (iArr[0] == 3) {
                int i11 = dVar.f58095j;
                if (i11 != 0) {
                    if (i11 == 2) {
                        int i12 = (int) (dVar.f58098o * i10);
                        if (i12 != dVar.l()) {
                            E(1, i12, iArr[1], dVar.i(), dVar);
                        }
                        return i12;
                    }
                    dVar2 = dVar;
                    if (i11 == 1) {
                        return dVar2.l();
                    }
                    if (i11 == 3) {
                        return (int) ((dVar2.i() * dVar2.f58070L) + 0.5f);
                    }
                }
            } else {
                dVar2 = dVar;
            }
            return dVar2.l();
        }
        return 0;
    }

    public final void E(int i10, int i11, int i12, int i13, d dVar) {
        A1.e eVar;
        d dVar2;
        C5369b c5369b = this.f58164o0;
        while (true) {
            eVar = this.f58165p0;
            if (eVar != null || (dVar2 = this.f58067I) == null) {
                break;
            } else {
                this.f58165p0 = ((e) dVar2).f58112g0;
            }
        }
        c5369b.f58673a = i10;
        c5369b.f58674b = i12;
        c5369b.f58675c = i11;
        c5369b.f58676d = i13;
        eVar.a(dVar, c5369b);
        dVar.y(c5369b.f58677e);
        dVar.v(c5369b.f58678f);
        dVar.f58105w = c5369b.f58680h;
        int i14 = c5369b.f58679g;
        dVar.f58074P = i14;
        dVar.f58105w = i14 > 0;
    }

    @Override // y1.d
    public final void a(x1.e eVar) {
        d dVar;
        ArrayList arrayList = this.f58149J0;
        super.a(eVar);
        d dVar2 = this.f58067I;
        boolean z5 = dVar2 != null ? ((e) dVar2).f58113h0 : false;
        int i10 = this.f58146G0;
        if (i10 != 0) {
            if (i10 == 1) {
                int size = arrayList.size();
                int i11 = 0;
                while (i11 < size) {
                    ((f) arrayList.get(i11)).b(i11, z5, i11 == size + (-1));
                    i11++;
                }
            } else if (i10 == 2 && this.f58152M0 != null && this.f58151L0 != null && this.f58150K0 != null) {
                for (int i12 = 0; i12 < this.f58154O0; i12++) {
                    this.f58153N0[i12].t();
                }
                int[] iArr = this.f58152M0;
                int i13 = iArr[0];
                int i14 = iArr[1];
                d dVar3 = null;
                for (int i15 = 0; i15 < i13; i15++) {
                    d dVar4 = this.f58151L0[z5 ? (i13 - i15) - 1 : i15];
                    if (dVar4 != null) {
                        c cVar = dVar4.f58106x;
                        if (dVar4.f58080V != 8) {
                            if (i15 == 0) {
                                dVar4.e(cVar, this.f58106x, this.f58159j0);
                                dVar4.f58082X = this.f58166q0;
                                dVar4.f58077S = this.f58172w0;
                            }
                            if (i15 == i13 - 1) {
                                dVar4.e(dVar4.f58108z, this.f58108z, this.f58160k0);
                            }
                            if (i15 > 0) {
                                dVar4.e(cVar, dVar3.f58108z, this.f58142C0);
                                dVar3.e(dVar3.f58108z, cVar, 0);
                            }
                            dVar3 = dVar4;
                        }
                    }
                }
                for (int i16 = 0; i16 < i14; i16++) {
                    d dVar5 = this.f58150K0[i16];
                    if (dVar5 != null) {
                        c cVar2 = dVar5.f58107y;
                        if (dVar5.f58080V != 8) {
                            if (i16 == 0) {
                                dVar5.e(cVar2, this.f58107y, this.f58155f0);
                                dVar5.f58083Y = this.f58167r0;
                                dVar5.f58078T = this.f58173x0;
                            }
                            if (i16 == i14 - 1) {
                                dVar5.e(dVar5.f58059A, this.f58059A, this.f58156g0);
                            }
                            if (i16 > 0) {
                                dVar5.e(cVar2, dVar3.f58059A, this.f58143D0);
                                dVar3.e(dVar3.f58059A, cVar2, 0);
                            }
                            dVar3 = dVar5;
                        }
                    }
                }
                for (int i17 = 0; i17 < i13; i17++) {
                    for (int i18 = 0; i18 < i14; i18++) {
                        int i19 = (i18 * i13) + i17;
                        if (this.f58148I0 == 1) {
                            i19 = (i17 * i14) + i18;
                        }
                        d[] dVarArr = this.f58153N0;
                        if (i19 < dVarArr.length && (dVar = dVarArr[i19]) != null && dVar.f58080V != 8) {
                            d dVar6 = this.f58151L0[i17];
                            d dVar7 = this.f58150K0[i18];
                            if (dVar != dVar6) {
                                dVar.e(dVar.f58106x, dVar6.f58106x, 0);
                                dVar.e(dVar.f58108z, dVar6.f58108z, 0);
                            }
                            if (dVar != dVar7) {
                                dVar.e(dVar.f58107y, dVar7.f58107y, 0);
                                dVar.e(dVar.f58059A, dVar7.f58059A, 0);
                            }
                        }
                    }
                }
            }
        } else if (arrayList.size() > 0) {
            ((f) arrayList.get(0)).b(0, z5, true);
        }
        this.f58161l0 = false;
    }
}
