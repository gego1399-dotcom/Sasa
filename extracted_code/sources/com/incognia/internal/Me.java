package com.incognia.internal;

import android.os.SystemClock;
import bg.a;
import dg.C2971b;
import java.util.ArrayList;
import java.util.List;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.o;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class Me implements Gg {

    /* renamed from: S, reason: collision with root package name */
    public static final long f35930S;
    public static final List eHc;

    /* renamed from: i, reason: collision with root package name */
    public static final List f35931i;
    public final LTK DOu;

    /* renamed from: E, reason: collision with root package name */
    public boolean f35933E;
    public int FL;

    /* renamed from: H, reason: collision with root package name */
    public final ArrayList f35934H;
    public final y6C H02;
    public boolean IB;

    /* renamed from: J, reason: collision with root package name */
    public final W6 f35935J;

    /* renamed from: L, reason: collision with root package name */
    public int f35936L;

    /* renamed from: P, reason: collision with root package name */
    public int f35937P;
    public final CN1 PqK;
    public boolean Qs;

    /* renamed from: R, reason: collision with root package name */
    public final u0 f35938R;

    /* renamed from: V, reason: collision with root package name */
    public final S0A f35939V;

    /* renamed from: W, reason: collision with root package name */
    public final ArrayList f35940W;

    /* renamed from: Y, reason: collision with root package name */
    public String f35941Y;
    public final ArrayList a2F;
    public Long ar;

    /* renamed from: b, reason: collision with root package name */
    public final XuT f35942b;

    /* renamed from: f9, reason: collision with root package name */
    public final pl2 f35943f9;
    public final gzW gmP;
    public D5f jgi;

    /* renamed from: n9, reason: collision with root package name */
    public boolean f35944n9;
    public final K olU;
    public final W2 sVU;

    /* renamed from: K, reason: collision with root package name */
    public static final String f35928K = (String) wGk.PD.getValue();
    public static final String qnE = (String) wGk.iA.getValue();

    /* renamed from: s0, reason: collision with root package name */
    public static final String f35932s0 = (String) wGk.XU.getValue();
    public static final String eeB = (String) wGk.f38513gi.getValue();
    public static final String Gw = (String) wGk.sFZ.getValue();

    /* renamed from: G, reason: collision with root package name */
    public static final String f35927G = (String) wGk.YhP.getValue();

    /* renamed from: Pk, reason: collision with root package name */
    public static final String f35929Pk = (String) wGk.Mm.getValue();
    public static final String fI = (String) wGk.wJ.getValue();
    public static final String WdK = (String) wGk.It.getValue();
    public static final String Sn = (String) wGk.Lzw.getValue();
    public static final String jG = (String) wGk.gcq.getValue();
    public static final long oI = TimeUnit.SECONDS.toMillis(40);
    public static final String iMc = (String) wGk.Xrq.getValue();
    public static final String vZZ = (String) wGk.e0D.getValue();

    static {
        eCe ece = eCe.f37144W;
        f35931i = o.h(ece.W());
        eHc = o.h(ece.W());
        f35930S = TimeUnit.HOURS.toMillis(8L);
    }

    public Me(XuT xuT, ArrayList arrayList, pl2 pl2Var, gzW gzw, W6 w6, CN1 cn1, S0A s0a, K k10, Qy8 qy8) {
        W2 w22 = new W2();
        u0 u0Var = new u0(s0a);
        this.f35942b = xuT;
        this.f35940W = arrayList;
        this.f35943f9 = pl2Var;
        this.sVU = w22;
        this.gmP = gzw;
        this.f35935J = w6;
        this.PqK = cn1;
        this.f35939V = s0a;
        this.olU = k10;
        this.f35938R = u0Var;
        this.DOu = new LTK(qy8.f36322b, pl2Var, new z5(this));
        this.f35937P = -1;
        this.f35936L = -1;
        this.FL = -1;
        this.a2F = new ArrayList();
        this.f35934H = new ArrayList();
        this.H02 = new y6C(f35928K, pl2Var, new Kh(this));
        this.jgi = aNe.f36890b;
    }

    public static final void b(Me me2, Object obj) {
        me2.getClass();
        if (Result.m69exceptionOrNullimpl(obj) == null) {
            AxM axM = (AxM) obj;
            if (me2.IB) {
                me2.sVU.f36614b.put(axM.f35181b, axM);
            }
        }
        ArrayList arrayList = me2.f35940W;
        int i10 = 0;
        if (arrayList == null || !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i11 = 0;
            while (i11 < size) {
                Object obj2 = arrayList.get(i11);
                i11++;
                if (((xIr) ((Rfd) obj2)).sVU) {
                    break;
                }
            }
        }
        if (me2.IB) {
            me2.b(rt.f38036b, new YO(me2));
            return;
        }
        if (me2.f35944n9) {
            ArrayList arrayList2 = me2.f35940W;
            if (arrayList2 == null || !arrayList2.isEmpty()) {
                int size2 = arrayList2.size();
                while (i10 < size2) {
                    Object obj3 = arrayList2.get(i10);
                    i10++;
                    xIr xir = (xIr) ((Rfd) obj3);
                    if (xir.sVU && !xir.gmP) {
                        return;
                    }
                }
            }
            if (me2.f35933E) {
                return;
            }
            me2.f35933E = true;
            me2.b(D6m.f35303b, NG5.f35986b);
        }
    }

    @Override // com.incognia.internal.Gg
    public final void J() {
        this.jgi = tOI.f38169b;
        this.f35942b.b(Nh.class, this.H02);
    }

    public final Long W() {
        Long sVU = QHn.f36287f9.sVU(Gw);
        long longValue = sVU != null ? sVU.longValue() : 0L;
        this.f35935J.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime() - longValue;
        if (elapsedRealtime <= 0 || longValue == 0) {
            return null;
        }
        return Long.valueOf(elapsedRealtime);
    }

    @Override // com.incognia.internal.Gg
    public final void f9() {
        this.jgi = b66.f36939b;
        njO.b(this, new a(7, this));
    }

    @Override // com.incognia.internal.Gg
    public final D5f sVU() {
        return this.jgi;
    }

    @Override // com.incognia.internal.Gg
    public final pl2 b() {
        return this.f35943f9;
    }

    public static final void b(Me me2) {
        me2.b(eCe.f37144W);
    }

    @Override // com.incognia.internal.Gg
    public final void b(Cj0 cj0) {
        this.f35942b.W(Nh.class, this.H02);
        njO.b(this, new C2971b(7, this, cj0));
    }

    public static final void b(Me me2, Function0 function0) {
        TCP tcp = me2.DOu.sVU;
        if (tcp != null) {
            tcp.f36438J.compareAndSet(false, true);
        }
        me2.sVU.f36614b.clear();
        me2.IB = false;
        me2.f35941Y = null;
        me2.Qs = false;
        me2.f35933E = false;
        me2.f35944n9 = false;
        me2.f35934H.clear();
        me2.a2F.clear();
        me2.jgi = L4.f35829b;
        function0.invoke();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01f4 A[LOOP:7: B:101:0x01f2->B:102:0x01f4, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f3 A[LOOP:2: B:50:0x00f1->B:51:0x00f3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0177 A[LOOP:5: B:77:0x0175->B:78:0x0177, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(com.incognia.internal.U91 r11) {
        /*
            Method dump skipped, instructions count: 538
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.incognia.internal.Me.b(com.incognia.internal.U91):void");
    }

    public final void b(MP mp, Function0 function0) {
        if (Intrinsics.areEqual(mp, rt.f38036b) ? true : Intrinsics.areEqual(mp, IW7.f35694b)) {
            pl2 pl2Var = mXi.f37696b;
            mXi.f9(this.f35937P);
            mXi.b(this.f35936L);
            mXi.b(this.FL);
        } else if (Intrinsics.areEqual(mp, D6m.f35303b)) {
            pl2 pl2Var2 = mXi.f37696b;
            mXi.f9(this.f35936L);
        } else if (Intrinsics.areEqual(mp, rc.f38029b)) {
            pl2 pl2Var3 = mXi.f37696b;
            mXi.f9(this.FL);
        }
        pl2 pl2Var4 = mXi.f37696b;
        mXi.b(new qK(this, mp, function0));
    }

    public final void b(MP mp, List list) {
        jNy jny;
        long j10;
        Long l10 = this.ar;
        if (l10 != null) {
            long longValue = l10.longValue();
            this.f35935J.getClass();
            if (SystemClock.elapsedRealtime() - longValue > oI) {
                return;
            }
        }
        if (this.PqK.b() && !this.sVU.f36614b.isEmpty()) {
            W2 w22 = this.sVU;
            FM4 fm4 = new FM4();
            for (AxM axM : w22.f36614b.values()) {
                FYk fYk = axM.f35180W;
                if (fYk.f35500W || fYk.f35501b || fYk.f35502f9) {
                    O0s o0s = axM.sVU;
                    o0s.getClass();
                    o0s.f36073b.b(fm4);
                    Unit unit = Unit.INSTANCE;
                    axM.f35182f9.invoke();
                }
            }
            Om om = new Om(fm4.f35474b, fm4.f35471W, fm4.f35477f9, fm4.sVU, fm4.gmP, fm4.f35458J, fm4.PqK, fm4.f35470V, fm4.olU, fm4.f35467R, fm4.DOu, fm4.IB, fm4.Qs, fm4.f35454E, fm4.f35481n9, fm4.f35472Y, fm4.f35464P, fm4.f35460L, fm4.FL, fm4.ar, fm4.a2F, fm4.f35456H, fm4.H02, fm4.jgi, fm4.f35459K, fm4.qnE, fm4.f35484s0, fm4.eeB, fm4.Gw, fm4.f35455G, fm4.f35465Pk, fm4.fI, fm4.WdK, fm4.Sn, fm4.jG, fm4.oI, fm4.iMc, fm4.vZZ, fm4.f35478i, fm4.eHc, fm4.f35468S, fm4.mn, fm4.f35469Uj, fm4.VL, fm4.wcf, fm4.f35461M, fm4.f35482r, fm4.s1O, fm4.Lu, fm4.f35457H8, fm4.n4S, fm4.CM5, fm4.f35466Q, fm4.Mo1, fm4.nK, fm4.AL, fm4.OyQ, fm4.f35489z, fm4.f35453C, fm4.OJ, fm4.TF1, fm4.f35480mi, fm4.b8, fm4.nT, fm4.hod, fm4.f35462Ni, fm4.f35473Y3, fm4.iM, fm4.f35487xg, fm4.Wdw, fm4.jQN, fm4.UhN, fm4.zX, fm4.f35463O, fm4.f35488y, fm4.pTL, fm4.PRS, fm4.GT, fm4.k8u, fm4.oRC, fm4.f35483s, fm4.YaL, fm4.Btp, fm4.f35476el, fm4.j43, fm4.JE, fm4.f35475d, fm4.f35485w, fm4.nMp, fm4.i2a, fm4.kTC, fm4.grA, fm4.rkR, fm4.f35486x, fm4.P7, fm4.As, fm4.gG, fm4.sA, fm4.Hz, fm4.u, fm4.lCi, fm4.f35479k, fm4.bCl);
            if (this.f35941Y == null) {
                this.f35941Y = UUID.randomUUID().toString();
            }
            List G02 = CollectionsKt.G0(this.f35934H);
            kT kTVar = QHn.f36287f9;
            Long sVU = kTVar.sVU(f35932s0);
            long longValue2 = sVU != null ? sVU.longValue() : 0L;
            Long sVU2 = kTVar.sVU(eeB);
            long longValue3 = sVU2 != null ? sVU2.longValue() : 0L;
            String b7 = mp.b();
            Long W5 = W();
            Long sVU3 = QHn.f36286b.sVU(f35927G);
            jNy jny2 = new jNy(longValue2, longValue3, b7, W5, Long.valueOf(sVU3 != null ? sVU3.longValue() : 0L), list);
            String str = this.f35941Y;
            String str2 = qnE;
            Long sVU4 = kTVar.sVU(str2);
            if (sVU4 != null) {
                jny = jny2;
                j10 = sVU4.longValue();
            } else {
                jny = jny2;
                j10 = 0;
            }
            AZ az = new AZ(str, om, G02, j10, jny);
            jNy jny3 = jny;
            JSONObject b8 = az.b();
            if (b8 == null) {
                return;
            }
            Long sVU5 = kTVar.sVU(str2);
            kTVar.b(str2, Long.valueOf((sVU5 != null ? sVU5.longValue() : 0L) + 1));
            gzW gzw = this.gmP;
            String str3 = iMc;
            this.f35935J.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            this.f35935J.getClass();
            XD xd = new XD(str3, b8, currentTimeMillis, TimeZone.getDefault().getID());
            vC vCVar = new vC(this, G02, az, jny3);
            gzw.getClass();
            gzw.b(o.h(xd), IH0.f35681b, vCVar, true);
            this.f35942b.b(az);
        }
    }
}
