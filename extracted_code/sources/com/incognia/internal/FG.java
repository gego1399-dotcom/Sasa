package com.incognia.internal;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.G;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class FG implements P0 {
    public Set DOu;
    public Set IB;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f35443J = LazyKt.lazy(Fe.f35509b);
    public Set PqK;

    /* renamed from: R, reason: collision with root package name */
    public Set f35444R;

    /* renamed from: V, reason: collision with root package name */
    public Set f35445V;

    /* renamed from: W, reason: collision with root package name */
    public final Dv f35446W;

    /* renamed from: b, reason: collision with root package name */
    public final Ssq f35447b;

    /* renamed from: f9, reason: collision with root package name */
    public final SWf f35448f9;
    public final vY gmP;
    public Set olU;
    public final jCW sVU;
    public static final String Qs = (String) wGk.Daf.getValue();

    /* renamed from: E, reason: collision with root package name */
    public static final String f35441E = (String) wGk.NI.getValue();

    /* renamed from: n9, reason: collision with root package name */
    public static final Qi f35442n9 = Qi.f36309b;

    public FG(Ssq ssq, Dv dv, SWf sWf, jCW jcw, vY vYVar) {
        this.f35447b = ssq;
        this.f35446W = dv;
        this.f35448f9 = sWf;
        this.sVU = jcw;
        this.gmP = vYVar;
    }

    public static ArrayList sVU(List list) {
        int collectionSizeOrDefault;
        Bundle bundle;
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            r3 r3Var = (r3) obj;
            if (r3Var.f37984R != null && (bundle = r3Var.IB) != null && bundle.containsKey(f35441E)) {
                arrayList.add(obj);
            }
        }
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10);
        ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault);
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj2 = arrayList.get(i10);
            i10++;
            arrayList2.add(((r3) obj2).f37984R);
        }
        return arrayList2;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f35443J.getValue();
    }

    @Override // com.incognia.internal.P0
    public final boolean b() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List f9(java.util.List r8) {
        /*
            Method dump skipped, instructions count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.incognia.internal.FG.f9(java.util.List):java.util.List");
    }

    public final ArrayList W(List list) {
        int collectionSizeOrDefault;
        if (list == null) {
            return null;
        }
        Set set = this.PqK;
        if (set == null) {
            set = null;
        }
        Set set2 = this.f35445V;
        if (set2 == null) {
            set2 = null;
        }
        LinkedHashSet q5 = G.q(set, set2);
        Set set3 = this.olU;
        if (set3 == null) {
            set3 = null;
        }
        LinkedHashSet q10 = G.q(q5, set3);
        Set set4 = this.f35444R;
        if (set4 == null) {
            set4 = null;
        }
        LinkedHashSet q11 = G.q(q10, set4);
        Set set5 = this.DOu;
        LinkedHashSet q12 = G.q(q11, set5 != null ? set5 : null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            String str = ((r3) obj).f37984R;
            if (str != null && q12.contains(str)) {
                arrayList.add(obj);
            }
        }
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10);
        ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault);
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj2 = arrayList.get(i10);
            i10++;
            arrayList2.add(((r3) obj2).f37984R);
        }
        return arrayList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0211 A[Catch: all -> 0x002b, TryCatch #0 {all -> 0x002b, blocks: (B:3:0x0002, B:5:0x0027, B:6:0x002e, B:8:0x0053, B:9:0x0056, B:11:0x007a, B:12:0x007d, B:14:0x00a1, B:15:0x00a4, B:17:0x00c8, B:18:0x00cb, B:20:0x00ef, B:21:0x00f2, B:23:0x0113, B:24:0x0117, B:26:0x011d, B:28:0x0129, B:29:0x012f, B:31:0x0135, B:33:0x0141, B:34:0x0148, B:36:0x015c, B:38:0x0168, B:40:0x0173, B:41:0x018c, B:43:0x01a0, B:44:0x01a7, B:48:0x01fd, B:51:0x0202, B:52:0x020b, B:54:0x0211, B:56:0x0222, B:58:0x022a, B:66:0x0235, B:67:0x0241, B:74:0x01c2, B:76:0x01c8, B:77:0x01d1, B:79:0x01d7, B:81:0x01e3, B:83:0x01e9, B:87:0x01ef, B:93:0x01f7), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0235 A[Catch: all -> 0x002b, TryCatch #0 {all -> 0x002b, blocks: (B:3:0x0002, B:5:0x0027, B:6:0x002e, B:8:0x0053, B:9:0x0056, B:11:0x007a, B:12:0x007d, B:14:0x00a1, B:15:0x00a4, B:17:0x00c8, B:18:0x00cb, B:20:0x00ef, B:21:0x00f2, B:23:0x0113, B:24:0x0117, B:26:0x011d, B:28:0x0129, B:29:0x012f, B:31:0x0135, B:33:0x0141, B:34:0x0148, B:36:0x015c, B:38:0x0168, B:40:0x0173, B:41:0x018c, B:43:0x01a0, B:44:0x01a7, B:48:0x01fd, B:51:0x0202, B:52:0x020b, B:54:0x0211, B:56:0x0222, B:58:0x022a, B:66:0x0235, B:67:0x0241, B:74:0x01c2, B:76:0x01c8, B:77:0x01d1, B:79:0x01d7, B:81:0x01e3, B:83:0x01e9, B:87:0x01ef, B:93:0x01f7), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0240  */
    @Override // com.incognia.internal.P0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(com.incognia.internal.yE r19, com.incognia.internal.WA r20) {
        /*
            Method dump skipped, instructions count: 616
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.incognia.internal.FG.b(com.incognia.internal.yE, com.incognia.internal.WA):void");
    }

    public final List W(List list, List list2) {
        fKw fkw;
        Object obj;
        if (list == null || list2 == null) {
            return null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!linkedHashSet.contains(str)) {
                Ssq ssq = this.f35447b;
                ssq.getClass();
                try {
                    fkw = ssq.f9(str);
                } catch (Throwable unused) {
                    fkw = null;
                }
                String str2 = fkw != null ? fkw.f37201b : null;
                boolean z5 = str2 != null && Intrinsics.areEqual((String) wGk.ESK.getValue(), str2);
                Iterator it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it2.next();
                    if (Intrinsics.areEqual(((r3) obj).f37984R, str)) {
                        break;
                    }
                }
                r3 r3Var = (r3) obj;
                boolean z6 = r3Var != null ? r3Var.sVU : false;
                if (!z5 && !z6) {
                    linkedHashSet.add(str);
                }
            }
        }
        return CollectionsKt.G0(linkedHashSet);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0056 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List b(java.util.List r9, java.util.List r10) {
        /*
            r8 = this;
            r0 = 0
            if (r9 == 0) goto L74
            if (r10 == 0) goto L74
            java.util.LinkedHashSet r1 = new java.util.LinkedHashSet
            r1.<init>()
            java.util.LinkedHashSet r2 = new java.util.LinkedHashSet
            r2.<init>()
            java.util.Iterator r10 = r10.iterator()
        L13:
            boolean r3 = r10.hasNext()
            if (r3 == 0) goto L6f
            java.lang.Object r3 = r10.next()
            java.lang.String r3 = (java.lang.String) r3
            boolean r4 = r2.contains(r3)
            if (r4 != 0) goto L13
            com.incognia.internal.vY r4 = r8.gmP
            boolean r4 = r4.sVU
            if (r4 == 0) goto L3b
            com.incognia.internal.Ssq r4 = r8.f35447b
            r4.getClass()
            com.incognia.internal.fKw r4 = r4.f9(r3)     // Catch: java.lang.Throwable -> L35
            goto L36
        L35:
            r4 = r0
        L36:
            if (r4 == 0) goto L3b
            java.lang.String r4 = r4.f37201b
            goto L3c
        L3b:
            r4 = r0
        L3c:
            java.util.Iterator r5 = r9.iterator()
        L40:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L56
            java.lang.Object r6 = r5.next()
            r7 = r6
            com.incognia.internal.r3 r7 = (com.incognia.internal.r3) r7
            java.lang.String r7 = r7.f37984R
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r3)
            if (r7 == 0) goto L40
            goto L57
        L56:
            r6 = r0
        L57:
            com.incognia.internal.r3 r6 = (com.incognia.internal.r3) r6
            if (r6 == 0) goto L62
            boolean r5 = r6.sVU
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            goto L63
        L62:
            r5 = r0
        L63:
            com.incognia.internal.CS r6 = new com.incognia.internal.CS
            r6.<init>(r3, r4, r5)
            r2.add(r3)
            r1.add(r6)
            goto L13
        L6f:
            java.util.List r9 = kotlin.collections.CollectionsKt.G0(r1)
            return r9
        L74:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.incognia.internal.FG.b(java.util.List, java.util.List):java.util.List");
    }

    public static ArrayList b(List list) {
        int collectionSizeOrDefault;
        List list2;
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            r3 r3Var = (r3) obj;
            if (r3Var.f37984R != null && (list2 = r3Var.f37985V) != null && list2.contains(Qs)) {
                arrayList.add(obj);
            }
        }
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10);
        ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault);
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj2 = arrayList.get(i10);
            i10++;
            arrayList2.add(((r3) obj2).f37984R);
        }
        return arrayList2;
    }
}
