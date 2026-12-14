package y1;

/* loaded from: classes3.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public int f58124a;

    /* renamed from: d, reason: collision with root package name */
    public c f58127d;

    /* renamed from: e, reason: collision with root package name */
    public c f58128e;

    /* renamed from: f, reason: collision with root package name */
    public c f58129f;

    /* renamed from: g, reason: collision with root package name */
    public c f58130g;

    /* renamed from: h, reason: collision with root package name */
    public int f58131h;

    /* renamed from: i, reason: collision with root package name */
    public int f58132i;

    /* renamed from: j, reason: collision with root package name */
    public int f58133j;

    /* renamed from: k, reason: collision with root package name */
    public int f58134k;

    /* renamed from: q, reason: collision with root package name */
    public int f58138q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ g f58139r;

    /* renamed from: b, reason: collision with root package name */
    public d f58125b = null;

    /* renamed from: c, reason: collision with root package name */
    public int f58126c = 0;

    /* renamed from: l, reason: collision with root package name */
    public int f58135l = 0;
    public int m = 0;
    public int n = 0;

    /* renamed from: o, reason: collision with root package name */
    public int f58136o = 0;

    /* renamed from: p, reason: collision with root package name */
    public int f58137p = 0;

    public f(g gVar, int i10, c cVar, c cVar2, c cVar3, c cVar4, int i11) {
        this.f58139r = gVar;
        this.f58131h = 0;
        this.f58132i = 0;
        this.f58133j = 0;
        this.f58134k = 0;
        this.f58138q = 0;
        this.f58124a = i10;
        this.f58127d = cVar;
        this.f58128e = cVar2;
        this.f58129f = cVar3;
        this.f58130g = cVar4;
        this.f58131h = gVar.f58159j0;
        this.f58132i = gVar.f58155f0;
        this.f58133j = gVar.f58160k0;
        this.f58134k = gVar.f58156g0;
        this.f58138q = i11;
    }

    public final void a(d dVar) {
        int i10 = this.f58124a;
        g gVar = this.f58139r;
        if (i10 == 0) {
            int D10 = gVar.D(dVar, this.f58138q);
            if (dVar.c0[0] == 3) {
                this.f58137p++;
                D10 = 0;
            }
            this.f58135l = D10 + (dVar.f58080V != 8 ? gVar.f58142C0 : 0) + this.f58135l;
            int C9 = gVar.C(dVar, this.f58138q);
            if (this.f58125b == null || this.f58126c < C9) {
                this.f58125b = dVar;
                this.f58126c = C9;
                this.m = C9;
            }
        } else {
            int D11 = gVar.D(dVar, this.f58138q);
            int C10 = gVar.C(dVar, this.f58138q);
            if (dVar.c0[1] == 3) {
                this.f58137p++;
                C10 = 0;
            }
            this.m = C10 + (dVar.f58080V != 8 ? gVar.f58143D0 : 0) + this.m;
            if (this.f58125b == null || this.f58126c < D11) {
                this.f58125b = dVar;
                this.f58126c = D11;
                this.f58135l = D11;
            }
        }
        this.f58136o++;
    }

    public final void b(int i10, boolean z5, boolean z6) {
        g gVar;
        int i11;
        int i12;
        d dVar;
        char c2;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18 = this.f58136o;
        int i19 = 0;
        while (true) {
            gVar = this.f58139r;
            if (i19 >= i18 || (i17 = this.n + i19) >= gVar.f58154O0) {
                break;
            }
            d dVar2 = gVar.f58153N0[i17];
            if (dVar2 != null) {
                dVar2.t();
            }
            i19++;
        }
        if (i18 == 0 || this.f58125b == null) {
            return;
        }
        boolean z10 = z6 && i10 == 0;
        int i20 = -1;
        int i21 = -1;
        for (int i22 = 0; i22 < i18; i22++) {
            int i23 = this.n + (z5 ? (i18 - 1) - i22 : i22);
            if (i23 >= gVar.f58154O0) {
                break;
            }
            if (gVar.f58153N0[i23].f58080V == 0) {
                if (i20 == -1) {
                    i20 = i22;
                }
                i21 = i22;
            }
        }
        if (this.f58124a != 0) {
            d dVar3 = this.f58125b;
            dVar3.f58082X = gVar.f58166q0;
            c cVar = dVar3.f58106x;
            c cVar2 = dVar3.f58108z;
            int i24 = this.f58131h;
            if (i10 > 0) {
                i24 += gVar.f58142C0;
            }
            if (z5) {
                cVar2.a(this.f58129f, i24);
                if (z6) {
                    cVar.a(this.f58127d, this.f58133j);
                }
                if (i10 > 0) {
                    this.f58129f.f58053b.f58106x.a(cVar2, 0);
                }
            } else {
                cVar.a(this.f58127d, i24);
                if (z6) {
                    cVar2.a(this.f58129f, this.f58133j);
                }
                if (i10 > 0) {
                    this.f58127d.f58053b.f58108z.a(cVar, 0);
                }
            }
            d dVar4 = null;
            int i25 = 0;
            while (i25 < i18) {
                int i26 = this.n + i25;
                if (i26 >= gVar.f58154O0) {
                    return;
                }
                d dVar5 = gVar.f58153N0[i26];
                if (i25 == 0) {
                    dVar5.e(dVar5.f58107y, this.f58128e, this.f58132i);
                    int i27 = gVar.f58167r0;
                    float f6 = gVar.f58173x0;
                    if (this.n == 0) {
                        i12 = gVar.f58169t0;
                        i11 = -1;
                        if (i12 != -1) {
                            f6 = gVar.f58175z0;
                            i27 = i12;
                            dVar5.f58083Y = i27;
                            dVar5.f58078T = f6;
                        }
                    } else {
                        i11 = -1;
                    }
                    if (z6 && (i12 = gVar.f58171v0) != i11) {
                        f6 = gVar.f58141B0;
                        i27 = i12;
                    }
                    dVar5.f58083Y = i27;
                    dVar5.f58078T = f6;
                }
                if (i25 == i18 - 1) {
                    dVar5.e(dVar5.f58059A, this.f58130g, this.f58134k);
                }
                if (dVar4 != null) {
                    c cVar3 = dVar4.f58059A;
                    c cVar4 = dVar5.f58107y;
                    cVar4.a(cVar3, gVar.f58143D0);
                    if (i25 == i20) {
                        int i28 = this.f58132i;
                        if (cVar4.f()) {
                            cVar4.f58057f = i28;
                        }
                    }
                    cVar3.a(cVar4, 0);
                    if (i25 == i21 + 1) {
                        int i29 = this.f58134k;
                        if (cVar3.f()) {
                            cVar3.f58057f = i29;
                        }
                    }
                }
                if (dVar5 != dVar3) {
                    if (z5) {
                        int i30 = gVar.f58144E0;
                        if (i30 == 0) {
                            dVar5.f58108z.a(cVar2, 0);
                        } else if (i30 == 1) {
                            dVar5.f58106x.a(cVar, 0);
                        } else if (i30 == 2) {
                            dVar5.f58106x.a(cVar, 0);
                            dVar5.f58108z.a(cVar2, 0);
                        }
                    } else {
                        int i31 = gVar.f58144E0;
                        if (i31 == 0) {
                            dVar5.f58106x.a(cVar, 0);
                        } else if (i31 == 1) {
                            dVar5.f58108z.a(cVar2, 0);
                        } else if (i31 == 2) {
                            if (z10) {
                                dVar5.f58106x.a(this.f58127d, this.f58131h);
                                dVar5.f58108z.a(this.f58129f, this.f58133j);
                            } else {
                                dVar5.f58106x.a(cVar, 0);
                                dVar5.f58108z.a(cVar2, 0);
                            }
                        }
                        i25++;
                        dVar4 = dVar5;
                    }
                }
                i25++;
                dVar4 = dVar5;
            }
            return;
        }
        d dVar6 = this.f58125b;
        dVar6.f58083Y = gVar.f58167r0;
        c cVar5 = dVar6.f58059A;
        c cVar6 = dVar6.f58107y;
        int i32 = this.f58132i;
        if (i10 > 0) {
            i32 += gVar.f58143D0;
        }
        cVar6.a(this.f58128e, i32);
        if (z6) {
            cVar5.a(this.f58130g, this.f58134k);
        }
        if (i10 > 0) {
            this.f58128e.f58053b.f58059A.a(cVar6, 0);
        }
        if (gVar.f58145F0 == 3 && !dVar6.f58105w) {
            for (int i33 = 0; i33 < i18; i33++) {
                int i34 = this.n + (z5 ? (i18 - 1) - i33 : i33);
                if (i34 >= gVar.f58154O0) {
                    break;
                }
                dVar = gVar.f58153N0[i34];
                if (dVar.f58105w) {
                    break;
                }
            }
        }
        dVar = dVar6;
        int i35 = 0;
        d dVar7 = null;
        while (i35 < i18) {
            int i36 = z5 ? (i18 - 1) - i35 : i35;
            int i37 = this.n + i36;
            if (i37 >= gVar.f58154O0) {
                return;
            }
            d dVar8 = gVar.f58153N0[i37];
            if (i35 == 0) {
                dVar8.e(dVar8.f58106x, this.f58127d, this.f58131h);
            }
            if (i36 == 0) {
                int i38 = gVar.f58166q0;
                float f10 = gVar.f58172w0;
                if (this.n == 0) {
                    i16 = gVar.f58168s0;
                    i13 = i38;
                    i14 = -1;
                    if (i16 != -1) {
                        f10 = gVar.f58174y0;
                        i15 = i16;
                        dVar8.f58082X = i15;
                        dVar8.f58077S = f10;
                    }
                } else {
                    i13 = i38;
                    i14 = -1;
                }
                if (!z6 || (i16 = gVar.f58170u0) == i14) {
                    i15 = i13;
                    dVar8.f58082X = i15;
                    dVar8.f58077S = f10;
                } else {
                    f10 = gVar.f58140A0;
                    i15 = i16;
                    dVar8.f58082X = i15;
                    dVar8.f58077S = f10;
                }
            }
            if (i35 == i18 - 1) {
                dVar8.e(dVar8.f58108z, this.f58129f, this.f58133j);
            }
            if (dVar7 != null) {
                c cVar7 = dVar7.f58108z;
                c cVar8 = dVar8.f58106x;
                cVar8.a(cVar7, gVar.f58142C0);
                if (i35 == i20) {
                    int i39 = this.f58131h;
                    if (cVar8.f()) {
                        cVar8.f58057f = i39;
                    }
                }
                cVar7.a(cVar8, 0);
                if (i35 == i21 + 1) {
                    int i40 = this.f58133j;
                    if (cVar7.f()) {
                        cVar7.f58057f = i40;
                    }
                }
            }
            if (dVar8 != dVar6) {
                int i41 = gVar.f58145F0;
                c2 = 3;
                if (i41 == 3 && dVar.f58105w && dVar8 != dVar && dVar8.f58105w) {
                    dVar8.f58060B.a(dVar.f58060B, 0);
                } else if (i41 == 0) {
                    dVar8.f58107y.a(cVar6, 0);
                } else if (i41 == 1) {
                    dVar8.f58059A.a(cVar5, 0);
                } else if (z10) {
                    dVar8.f58107y.a(this.f58128e, this.f58132i);
                    dVar8.f58059A.a(this.f58130g, this.f58134k);
                } else {
                    dVar8.f58107y.a(cVar6, 0);
                    dVar8.f58059A.a(cVar5, 0);
                }
            } else {
                c2 = 3;
            }
            i35++;
            dVar7 = dVar8;
        }
    }

    public final int c() {
        return this.f58124a == 1 ? this.m - this.f58139r.f58143D0 : this.m;
    }

    public final int d() {
        return this.f58124a == 0 ? this.f58135l - this.f58139r.f58142C0 : this.f58135l;
    }

    public final void e(int i10) {
        g gVar;
        int i11;
        int i12 = this.f58137p;
        if (i12 == 0) {
            return;
        }
        int i13 = this.f58136o;
        int i14 = i10 / i12;
        int i15 = 0;
        while (true) {
            gVar = this.f58139r;
            if (i15 >= i13 || (i11 = this.n + i15) >= gVar.f58154O0) {
                break;
            }
            d dVar = gVar.f58153N0[i11];
            if (this.f58124a == 0) {
                if (dVar != null) {
                    int[] iArr = dVar.c0;
                    if (iArr[0] == 3 && dVar.f58095j == 0) {
                        gVar.E(1, i14, iArr[1], dVar.i(), dVar);
                    }
                }
            } else if (dVar != null) {
                int[] iArr2 = dVar.c0;
                if (iArr2[1] == 3 && dVar.f58096k == 0) {
                    int i16 = i14;
                    gVar.E(iArr2[0], dVar.l(), 1, i16, dVar);
                    i14 = i16;
                }
            }
            i15++;
        }
        this.f58135l = 0;
        this.m = 0;
        this.f58125b = null;
        this.f58126c = 0;
        int i17 = this.f58136o;
        for (int i18 = 0; i18 < i17; i18++) {
            int i19 = this.n + i18;
            if (i19 >= gVar.f58154O0) {
                return;
            }
            d dVar2 = gVar.f58153N0[i19];
            if (this.f58124a == 0) {
                int l10 = dVar2.l();
                int i20 = gVar.f58142C0;
                if (dVar2.f58080V == 8) {
                    i20 = 0;
                }
                this.f58135l = l10 + i20 + this.f58135l;
                int C9 = gVar.C(dVar2, this.f58138q);
                if (this.f58125b == null || this.f58126c < C9) {
                    this.f58125b = dVar2;
                    this.f58126c = C9;
                    this.m = C9;
                }
            } else {
                int D10 = gVar.D(dVar2, this.f58138q);
                int C10 = gVar.C(dVar2, this.f58138q);
                int i21 = gVar.f58143D0;
                if (dVar2.f58080V == 8) {
                    i21 = 0;
                }
                this.m = C10 + i21 + this.m;
                if (this.f58125b == null || this.f58126c < D10) {
                    this.f58125b = dVar2;
                    this.f58126c = D10;
                    this.f58135l = D10;
                }
            }
        }
    }

    public final void f(int i10, c cVar, c cVar2, c cVar3, c cVar4, int i11, int i12, int i13, int i14, int i15) {
        this.f58124a = i10;
        this.f58127d = cVar;
        this.f58128e = cVar2;
        this.f58129f = cVar3;
        this.f58130g = cVar4;
        this.f58131h = i11;
        this.f58132i = i12;
        this.f58133j = i13;
        this.f58134k = i14;
        this.f58138q = i15;
    }
}
