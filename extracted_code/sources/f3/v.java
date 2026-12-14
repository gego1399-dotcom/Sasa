package f3;

import A.B;
import C2.P;
import I2.AbstractC0483a;
import I2.s0;
import O4.C0650q;
import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.util.Pair;
import android.view.accessibility.CaptioningManager;
import androidx.room.I;
import c3.C1550C;
import c3.n0;
import hd.J;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import z2.Q;
import z2.S;
import z2.T;
import z2.W;

/* loaded from: classes.dex */
public abstract class v {

    /* renamed from: a, reason: collision with root package name */
    public w f44533a;

    /* renamed from: b, reason: collision with root package name */
    public g3.d f44534b;

    public abstract void a();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v17 */
    public final x b(AbstractC0483a[] abstractC0483aArr, n0 n0Var, C1550C c1550c, Q q5) {
        final C3269j c3269j;
        int i10;
        boolean z5;
        final String str;
        S s6;
        Pair pair;
        Object obj;
        int i11;
        int i12;
        int i13;
        CaptioningManager captioningManager;
        Locale locale;
        Context context;
        int[] iArr;
        n0 n0Var2 = n0Var;
        int i14 = 1;
        int[] iArr2 = new int[abstractC0483aArr.length + 1];
        int length = abstractC0483aArr.length + 1;
        S[][] sArr = new S[length][];
        int[][][] iArr3 = new int[abstractC0483aArr.length + 1][][];
        for (int i15 = 0; i15 < length; i15++) {
            int i16 = n0Var2.f23489a;
            sArr[i15] = new S[i16];
            iArr3[i15] = new int[i16][];
        }
        int length2 = abstractC0483aArr.length;
        final int[] iArr4 = new int[length2];
        for (int i17 = 0; i17 < length2; i17++) {
            iArr4[i17] = abstractC0483aArr[i17].E();
        }
        int i18 = 0;
        while (i18 < n0Var2.f23489a) {
            S a2 = n0Var2.a(i18);
            int i19 = a2.f58809c == 5 ? i14 : 0;
            int length3 = abstractC0483aArr.length;
            int i20 = i14;
            int i21 = 0;
            int i22 = 0;
            while (i21 < abstractC0483aArr.length) {
                AbstractC0483a abstractC0483a = abstractC0483aArr[i21];
                int i23 = i14;
                int i24 = 0;
                for (int i25 = 0; i25 < a2.f58807a; i25++) {
                    i24 = Math.max(i24, abstractC0483a.D(a2.f58810d[i25]) & 7);
                }
                int i26 = iArr2[i21] == 0 ? i23 : 0;
                if (i24 > i22 || (i24 == i22 && i19 != 0 && i20 == 0 && i26 != 0)) {
                    i20 = i26;
                    i22 = i24;
                    length3 = i21;
                }
                i21++;
                i14 = i23;
            }
            int i27 = i14;
            if (length3 == abstractC0483aArr.length) {
                iArr = new int[a2.f58807a];
            } else {
                AbstractC0483a abstractC0483a2 = abstractC0483aArr[length3];
                int[] iArr5 = new int[a2.f58807a];
                for (int i28 = 0; i28 < a2.f58807a; i28++) {
                    iArr5[i28] = abstractC0483a2.D(a2.f58810d[i28]);
                }
                iArr = iArr5;
            }
            int i29 = iArr2[length3];
            sArr[length3][i29] = a2;
            iArr3[length3][i29] = iArr;
            iArr2[length3] = i29 + 1;
            i18++;
            n0Var2 = n0Var;
            i14 = i27;
        }
        int i30 = i14;
        n0[] n0VarArr = new n0[abstractC0483aArr.length];
        String[] strArr = new String[abstractC0483aArr.length];
        int[] iArr6 = new int[abstractC0483aArr.length];
        for (int i31 = 0; i31 < abstractC0483aArr.length; i31++) {
            int i32 = iArr2[i31];
            n0VarArr[i31] = new n0((S[]) P.S(i32, sArr[i31]));
            iArr3[i31] = (int[][]) P.S(i32, iArr3[i31]);
            strArr[i31] = abstractC0483aArr[i31].k();
            iArr6[i31] = abstractC0483aArr[i31].f7136b;
        }
        u uVar = new u(iArr6, n0VarArr, iArr4, iArr3, new n0((S[]) P.S(iArr2[abstractC0483aArr.length], sArr[abstractC0483aArr.length])));
        q qVar = (q) this;
        synchronized (qVar.f44517c) {
            qVar.f44521g = Thread.currentThread();
            c3269j = qVar.f44520f;
        }
        if (qVar.f44524j == null && (context = qVar.f44518d) != null) {
            qVar.f44524j = Boolean.valueOf(P.P(context));
        }
        if (c3269j.f44475B && Build.VERSION.SDK_INT >= 32 && qVar.f44522h == null) {
            qVar.f44522h = new l(qVar.f44518d, qVar, qVar.f44524j);
        }
        int a10 = uVar.a();
        Context context2 = qVar.f44518d;
        int a11 = uVar.a();
        r[] rVarArr = new r[a11];
        int i33 = 0;
        while (true) {
            i10 = 2;
            if (i33 >= uVar.a()) {
                z5 = 0;
                break;
            }
            if (2 == uVar.b(i33) && uVar.c(i33).f23489a > 0) {
                z5 = i30;
                break;
            }
            i33++;
        }
        Pair j10 = q.j(i30, uVar, iArr3, new Vd.b(z5, qVar, c3269j, iArr4), new I3.d(19));
        if (j10 != null) {
            rVarArr[((Integer) j10.second).intValue()] = (r) j10.first;
        }
        if (j10 == null) {
            str = null;
        } else {
            r rVar = (r) j10.first;
            str = rVar.f44525a.f58810d[rVar.f44526b[0]].f21800d;
        }
        c3269j.f58849q.getClass();
        final Point y6 = (!c3269j.f58841g || context2 == null) ? null : P.y(context2);
        Pair j11 = q.j(2, uVar, iArr3, new n() { // from class: f3.d
            /* JADX WARN: Removed duplicated region for block: B:24:0x0052  */
            /* JADX WARN: Removed duplicated region for block: B:36:0x005c  */
            @Override // f3.n
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final hd.l0 c(int r17, z2.S r18, int[] r19) {
                /*
                    Method dump skipped, instructions count: 201
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: f3.C3263d.c(int, z2.S, int[]):hd.l0");
            }
        }, new I3.d(18));
        int i34 = 20;
        int i35 = 4;
        if (j11 == null) {
            s6 = null;
            pair = q.j(4, uVar, iArr3, new Va.j(i34, c3269j), new I3.d(17));
        } else {
            s6 = null;
            pair = null;
        }
        if (pair != null) {
            rVarArr[((Integer) pair.second).intValue()] = (r) pair.first;
        } else if (j11 != null) {
            rVarArr[((Integer) j11.second).intValue()] = (r) j11.first;
        }
        if (!c3269j.f58852t || context2 == null || (captioningManager = (CaptioningManager) context2.getSystemService("captioning")) == null || !captioningManager.isEnabled() || (locale = captioningManager.getLocale()) == null) {
            obj = s6;
        } else {
            String str2 = P.f2293a;
            obj = locale.toLanguageTag();
        }
        int i36 = 3;
        Pair j12 = q.j(3, uVar, iArr3, new C0650q(c3269j, str, obj, i36), new I3.d(20));
        if (j12 != null) {
            rVarArr[((Integer) j12.second).intValue()] = (r) j12.first;
        }
        int i37 = 0;
        while (i37 < a11) {
            int b7 = uVar.b(i37);
            if (b7 == i10 || b7 == 1 || b7 == i36 || b7 == i35) {
                i11 = i37;
                i12 = a11;
            } else {
                n0 c2 = uVar.c(i37);
                int[][] iArr7 = iArr3[i37];
                S s10 = s6;
                S s11 = s10;
                int i38 = 0;
                int i39 = 0;
                while (i38 < c2.f23489a) {
                    S a12 = c2.a(i38);
                    int[] iArr8 = iArr7[i38];
                    int i40 = 0;
                    C3267h c3267h = s11;
                    while (i40 < a12.f58807a) {
                        int i41 = i37;
                        if (AbstractC0483a.n(iArr8[i40], c3269j.f44476C)) {
                            i13 = a11;
                            C3267h c3267h2 = new C3267h(a12.f58810d[i40], iArr8[i40]);
                            if (c3267h == 0 || c3267h2.compareTo(c3267h) > 0) {
                                s10 = a12;
                                i39 = i40;
                                c3267h = c3267h2;
                            }
                        } else {
                            i13 = a11;
                        }
                        i40++;
                        i37 = i41;
                        a11 = i13;
                        c3267h = c3267h;
                    }
                    i38++;
                    s11 = c3267h;
                }
                i11 = i37;
                i12 = a11;
                rVarArr[i11] = s10 == null ? s6 : new r(s10, i39);
            }
            i37 = i11 + 1;
            a11 = i12;
            i10 = 2;
            i36 = 3;
            i35 = 4;
        }
        int a13 = uVar.a();
        HashMap hashMap = new HashMap();
        for (int i42 = 0; i42 < a13; i42++) {
            q.e(uVar.c(i42), c3269j, hashMap);
        }
        q.e(uVar.d(), c3269j, hashMap);
        for (int i43 = 0; i43 < a13; i43++) {
            T t9 = (T) hashMap.get(Integer.valueOf(uVar.b(i43)));
            if (t9 != null) {
                S s12 = t9.f58812a;
                J j13 = t9.f58813b;
                rVarArr[i43] = (j13.isEmpty() || uVar.c(i43).b(s12) == -1) ? s6 : new r(s12, I.P1(j13));
            }
        }
        int a14 = uVar.a();
        for (int i44 = 0; i44 < a14; i44++) {
            n0 c4 = uVar.c(i44);
            Map map = (Map) c3269j.f44478E.get(i44);
            if (map != null && map.containsKey(c4)) {
                Map map2 = (Map) c3269j.f44478E.get(i44);
                if (map2 != null) {
                    B.u(map2.get(c4));
                }
                rVarArr[i44] = s6;
            }
        }
        for (int i45 = 0; i45 < a10; i45++) {
            int b8 = uVar.b(i45);
            if (c3269j.f44479F.get(i45) || c3269j.f58854w.contains(Integer.valueOf(b8))) {
                rVarArr[i45] = s6;
            }
        }
        s sVar = qVar.f44519e;
        g3.d dVar = qVar.f44534b;
        dVar.getClass();
        t[] i46 = sVar.i(rVarArr, dVar);
        s0[] s0VarArr = new s0[a10];
        for (int i47 = 0; i47 < a10; i47++) {
            s0VarArr[i47] = (c3269j.f44479F.get(i47) || c3269j.f58854w.contains(Integer.valueOf(uVar.b(i47))) || (uVar.b(i47) != -2 && i46[i47] == null)) ? s6 : s0.f7349c;
        }
        c3269j.f58849q.getClass();
        Pair create = Pair.create(s0VarArr, i46);
        return new x((s0[]) create.first, (t[]) create.second, kc.d.o(uVar, (t[]) create.second), uVar);
    }

    public abstract void c(W w6);
}
