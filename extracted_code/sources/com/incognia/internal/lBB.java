package com.incognia.internal;

import a1.C1099B;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class lBB {

    /* renamed from: J, reason: collision with root package name */
    public final Nkf f37599J;

    /* renamed from: W, reason: collision with root package name */
    public final Dv f37600W;

    /* renamed from: b, reason: collision with root package name */
    public final Ssq f37601b;

    /* renamed from: f9, reason: collision with root package name */
    public final SWf f37602f9;
    public Long gmP;
    public final FW sVU;
    public static final String PqK = (String) wGk.E48.getValue();

    /* renamed from: V, reason: collision with root package name */
    public static final int f37598V = 27;
    public static final int olU = 10;

    /* renamed from: R, reason: collision with root package name */
    public static final long f37597R = TimeUnit.MINUTES.toMillis(10);
    public static final kZ4 DOu = kZ4.f37563b;

    public lBB(Ssq ssq, Dv dv, SWf sWf, FW fw, W6 w6) {
        this.f37601b = ssq;
        this.f37600W = dv;
        this.f37602f9 = sWf;
        this.sVU = fw;
        this.f37599J = new Nkf(w6, f37597R);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01a6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0170  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.incognia.internal.XOw b() {
        /*
            Method dump skipped, instructions count: 875
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.incognia.internal.lBB.b():com.incognia.internal.XOw");
    }

    public final Long b(List list) {
        Long l10 = this.gmP;
        if (l10 != null) {
            return l10;
        }
        ArrayList arrayList = new ArrayList(list);
        kotlin.collections.p.n(new C1099B(1, l65.f37588b), arrayList);
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        long j10 = -1;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            r3 r3Var = (r3) obj;
            if (j10 != -1) {
                if (j10 != r3Var.f37989f9 || i11 >= 2) {
                    break;
                }
            } else {
                j10 = r3Var.f37989f9;
            }
            i11++;
        }
        long valueOf = i11 > 1 ? Long.valueOf(j10) : -1L;
        this.gmP = valueOf;
        return valueOf;
    }

    public static final int b(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }
}
