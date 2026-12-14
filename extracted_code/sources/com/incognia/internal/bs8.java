package com.incognia.internal;

import android.util.Log;
import bg.a;
import dg.C2971b;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class bs8 implements Gg {

    /* renamed from: R, reason: collision with root package name */
    public static final String f36999R;

    /* renamed from: V, reason: collision with root package name */
    public static final String f37000V = (String) wGk.f38426I.getValue();
    public static final ArrayList olU;

    /* renamed from: J, reason: collision with root package name */
    public TCP f37001J;
    public final y6C PqK;

    /* renamed from: W, reason: collision with root package name */
    public final XuT f37002W;

    /* renamed from: b, reason: collision with root package name */
    public final pl2 f37003b;

    /* renamed from: f9, reason: collision with root package name */
    public final Hs8 f37004f9;
    public D5f sVU = aNe.f36890b;
    public List gmP = CollectionsKt.emptyList();

    static {
        ArrayList arrayList = new ArrayList(10);
        for (int i10 = 0; i10 < 10; i10++) {
            arrayList.add(Long.valueOf(TimeUnit.SECONDS.toMillis(30L)));
        }
        olU = arrayList;
        f36999R = (String) wGk.Dy.getValue();
    }

    public bs8(pl2 pl2Var, XuT xuT, Hs8 hs8, zLI zli) {
        this.f37003b = pl2Var;
        this.f37002W = xuT;
        this.f37004f9 = hs8;
        this.PqK = new y6C(f37000V, pl2Var, new TrU(this));
    }

    @Override // com.incognia.internal.Gg
    public final void J() {
        this.sVU = tOI.f38169b;
        this.f37002W.b(Ri.class, this.PqK);
    }

    public final void PqK() {
        int i10;
        try {
            Hs8 hs8 = this.f37004f9;
            int i11 = nD.f37723W;
            Integer f92 = QHn.f36286b.f9(f36999R);
            if (f92 != null) {
                i10 = f92.intValue();
            } else {
                IG ig2 = IG.f35680f9;
                i10 = 0;
            }
            List b7 = hs8.b(i10 != 0 ? i10 != 1 ? HCj.f35617f9 : Cc5.f35252f9 : IG.f35680f9);
            if (!Intrinsics.areEqual(this.gmP, b7)) {
                this.gmP = b7;
                gmP();
            }
            if (W()) {
                TCP tcp = this.f37001J;
                if (tcp != null) {
                    tcp.f36438J.compareAndSet(false, true);
                }
                eSs.f37155b.get();
            }
        } catch (Throwable unused) {
            if (eSs.f37155b.get()) {
                Log.w("Incognia", "Failed to verify requirements");
            }
        }
    }

    public final boolean W() {
        List list = this.gmP;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!Intrinsics.areEqual(((GNY) obj).f35556b, pYG.f37870b)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return true;
        }
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj2 = arrayList.get(i10);
            i10++;
            if (!((GNY) obj2).f35555W) {
                return false;
            }
        }
        return true;
    }

    @Override // com.incognia.internal.Gg
    public final pl2 b() {
        return this.f37003b;
    }

    @Override // com.incognia.internal.Gg
    public final void f9() {
        this.sVU = b66.f36939b;
        njO.b(this, new a(13, this));
    }

    public final void gmP() {
        String str;
        String str2;
        List list = this.gmP;
        String str3 = (String) wGk.Nu.getValue();
        int size = list.size() + 1;
        String[][] strArr = new String[size][];
        for (int i10 = 0; i10 < size; i10++) {
            String[] strArr2 = new String[3];
            for (int i11 = 0; i11 < 3; i11++) {
                strArr2[i11] = "";
            }
            strArr[i10] = strArr2;
        }
        strArr[0][0] = (String) wGk.OXQ.getValue();
        strArr[0][1] = (String) wGk.BH.getValue();
        strArr[0][2] = (String) wGk.CTD.getValue();
        int size2 = list.size();
        if (1 <= size2) {
            int i12 = 1;
            while (true) {
                GNY gny = (GNY) list.get(i12 - 1);
                String[] strArr3 = strArr[i12];
                zKA zka = gny.f35556b;
                Qnk qnk = Qnk.f36312b;
                if (Intrinsics.areEqual(zka, qnk)) {
                    str = (String) wGk.Cch.getValue();
                } else if (Intrinsics.areEqual(zka, aYF.f36897b)) {
                    str = (String) wGk.Hw.getValue();
                } else if (Intrinsics.areEqual(zka, Tk.f36476b)) {
                    str = (String) wGk.EmC.getValue();
                } else if (Intrinsics.areEqual(zka, rG.f38000b)) {
                    str = (String) wGk.f38499ck.getValue();
                } else if (Intrinsics.areEqual(zka, pYG.f37870b)) {
                    str = (String) wGk.vG.getValue();
                } else {
                    if (!Intrinsics.areEqual(zka, w7.f38393b)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    str = (String) wGk.f38477V9.getValue();
                }
                strArr3[0] = str;
                strArr[i12][1] = gny.f35555W ? (String) wGk.YCd.getValue() : (String) wGk.UX.getValue();
                String[] strArr4 = strArr[i12];
                if (gny.f35555W) {
                    str2 = "";
                } else {
                    zKA zka2 = gny.f35556b;
                    if (Intrinsics.areEqual(zka2, qnk)) {
                        str2 = (String) wGk.f38484X4.getValue();
                    } else if (Intrinsics.areEqual(zka2, aYF.f36897b)) {
                        str2 = (String) wGk.f38461Qj.getValue();
                    } else if (Intrinsics.areEqual(zka2, Tk.f36476b)) {
                        str2 = (String) wGk.U0W.getValue();
                    } else if (Intrinsics.areEqual(zka2, rG.f38000b)) {
                        str2 = (String) wGk.JKS.getValue();
                    } else if (Intrinsics.areEqual(zka2, pYG.f37870b)) {
                        str2 = (String) wGk.Ree.getValue();
                    } else {
                        if (!Intrinsics.areEqual(zka2, w7.f38393b)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        str2 = (String) wGk.rC.getValue();
                    }
                }
                strArr4[2] = str2;
                if (i12 == size2) {
                    break;
                } else {
                    i12++;
                }
            }
        }
        if (XC.b(str3, strArr) != null) {
            eSs.f37155b.get();
        }
    }

    @Override // com.incognia.internal.Gg
    public final D5f sVU() {
        return this.sVU;
    }

    public static final void b(bs8 bs8Var) {
        d7p d7pVar;
        TCP tcp = bs8Var.f37001J;
        if (tcp != null) {
            tcp.f36438J.compareAndSet(false, true);
        }
        pl2 pl2Var = bs8Var.f37003b;
        ArrayList arrayList = olU;
        TCP tcp2 = new TCP(pl2Var, arrayList, new nuz(bs8Var));
        bs8Var.f37001J = tcp2;
        if (!tcp2.f36438J.get() && !tcp2.PqK.get() && (d7pVar = tcp2.gmP) != null) {
            pl2Var.b(((Number) CollectionsKt.J(arrayList)).longValue(), d7pVar);
        }
        bs8Var.PqK();
    }

    @Override // com.incognia.internal.Gg
    public final void b(Cj0 cj0) {
        njO.b(this, new C2971b(14, this, cj0));
    }

    public static final void b(bs8 bs8Var, Function0 function0) {
        bs8Var.f37002W.W(Ri.class, bs8Var.PqK);
        TCP tcp = bs8Var.f37001J;
        if (tcp != null) {
            tcp.f36438J.compareAndSet(false, true);
        }
        bs8Var.sVU = L4.f35829b;
        function0.invoke();
    }
}
