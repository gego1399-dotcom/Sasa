package com.incognia.internal;

import bg.a;
import dg.C2970a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class BA2 {

    /* renamed from: b, reason: collision with root package name */
    public static final pl2 f35187b = new pl2(G6.f35550b, true);

    /* renamed from: W, reason: collision with root package name */
    public static final W6 f35186W = new W6();

    /* renamed from: f9, reason: collision with root package name */
    public static final XKr f35188f9 = new XKr();
    public static final ArrayList sVU = new ArrayList();
    public static final ArrayList gmP = new ArrayList();

    public static final void W(sD sDVar) {
        ArrayList I02 = CollectionsKt.I0(f35188f9.b());
        if (!I02.isEmpty()) {
            Iterator it = I02.iterator();
            while (it.hasNext()) {
                sD sDVar2 = (sD) it.next();
                if (Intrinsics.areEqual(sDVar2.f38069b, sDVar.f38069b) && sDVar2.f38068W == sDVar.f38068W) {
                    return;
                }
            }
        }
        if (!I02.isEmpty()) {
            Iterator it2 = I02.iterator();
            while (it2.hasNext()) {
                if (Intrinsics.areEqual(((sD) it2.next()).f38069b, sDVar.f38069b)) {
                    Iterator it3 = I02.iterator();
                    while (it3.hasNext()) {
                        sD sDVar3 = (sD) it3.next();
                        if (Intrinsics.areEqual(sDVar3.f38069b, sDVar.f38069b)) {
                            CollectionsKt.k0(I02, new s8J(sDVar));
                            I02.add(new sD(sDVar.f38069b, sDVar.f38068W, sDVar3.f38070f9));
                            XKr xKr = f35188f9;
                            xKr.getClass();
                            QHn.f36286b.b(XKr.f36703W, CollectionsKt.G0(I02), new h5(xKr));
                        }
                    }
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
            }
        }
        I02.add(sDVar);
        XKr xKr2 = f35188f9;
        xKr2.getClass();
        QHn.f36286b.b(XKr.f36703W, CollectionsKt.G0(I02), new h5(xKr2));
    }

    public static void b(sD sDVar) {
        f35187b.b(new a(1, sDVar));
    }

    public static void b() {
        f35187b.b(new C2970a(0));
    }

    public static final void b(Function0 function0) {
        Object obj;
        if (function0 != null) {
            gmP.add(function0);
        }
        f35186W.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        List b7 = f35188f9.b();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : b7) {
            sD sDVar = (sD) obj2;
            Long l10 = sDVar.f38070f9;
            if (l10 != null) {
                long longValue = l10.longValue();
                if (currentTimeMillis > longValue && currentTimeMillis - longValue <= sDVar.f38068W) {
                }
            }
            arrayList.add(obj2);
        }
        if (!arrayList.isEmpty()) {
            ((Q6I) X8.W()).FL.b(new xkS(arrayList, oBS.f37791b));
        }
        List b8 = f35188f9.b();
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (i11 < size) {
            Object obj3 = arrayList.get(i11);
            i11++;
            sD sDVar2 = (sD) obj3;
            Iterator it = b8.iterator();
            while (true) {
                if (it.hasNext()) {
                    obj = it.next();
                    if (Intrinsics.areEqual(((sD) obj).f38069b, sDVar2.f38069b)) {
                        break;
                    }
                } else {
                    obj = null;
                    break;
                }
            }
            sD sDVar3 = (sD) obj;
            if (sDVar3 != null) {
                sDVar3.f38070f9 = Long.valueOf(currentTimeMillis);
            }
        }
        XKr xKr = f35188f9;
        xKr.getClass();
        QHn.f36286b.b(XKr.f36703W, CollectionsKt.G0(b8), new h5(xKr));
        ArrayList arrayList2 = sVU;
        arrayList2.addAll(arrayList);
        if (arrayList2.isEmpty()) {
            ArrayList arrayList3 = gmP;
            int size2 = arrayList3.size();
            while (i10 < size2) {
                Object obj4 = arrayList3.get(i10);
                i10++;
                try {
                    ((Function0) obj4).invoke();
                } catch (Exception unused) {
                }
            }
            gmP.clear();
        }
    }
}
