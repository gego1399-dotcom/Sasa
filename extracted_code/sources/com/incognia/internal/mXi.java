package com.incognia.internal;

import android.os.SystemClock;
import com.incognia.internal.mXi;
import dg.C2991w;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public abstract class mXi {

    /* renamed from: b, reason: collision with root package name */
    public static final pl2 f37696b = new pl2(FD.f35439b, true);

    /* renamed from: W, reason: collision with root package name */
    public static final XYO f37695W = new XYO();

    /* renamed from: f9, reason: collision with root package name */
    public static final W6 f37697f9 = new W6();
    public static final LinkedHashMap sVU = new LinkedHashMap();
    public static final AtomicInteger gmP = new AtomicInteger(0);

    public static final void W(int i10) {
        try {
            sVU.remove(Integer.valueOf(i10));
        } catch (Throwable th2) {
            f37695W.b(th2);
        }
    }

    public static int b(final String str) {
        final int incrementAndGet = gmP.incrementAndGet();
        try {
            W6 w6 = f37697f9;
            w6.getClass();
            final long currentTimeMillis = System.currentTimeMillis();
            final v73 v73Var = new v73(w6);
            f37696b.b(new d7p() { // from class: dg.S
                @Override // com.incognia.internal.d7p
                public final void run() {
                    mXi.b(incrementAndGet, str, currentTimeMillis, v73Var);
                }
            });
            return incrementAndGet;
        } catch (Throwable th2) {
            f37695W.b(th2);
            return incrementAndGet;
        }
    }

    public static void f9(final int i10) {
        try {
            f37697f9.getClass();
            final long currentTimeMillis = System.currentTimeMillis();
            final long uptimeMillis = SystemClock.uptimeMillis();
            f37696b.b(new d7p() { // from class: dg.T
                @Override // com.incognia.internal.d7p
                public final void run() {
                    mXi.b(i10, uptimeMillis, currentTimeMillis);
                }
            });
        } catch (Throwable th2) {
            f37695W.b(th2);
        }
    }

    public static final void b(int i10, String str, long j10, v73 v73Var) {
        sVU.put(Integer.valueOf(i10), new WDG(str, j10, v73Var));
    }

    public static final void b(int i10, long j10, long j11) {
        WDG wdg = (WDG) sVU.get(Integer.valueOf(i10));
        if (wdg != null) {
            wdg.sVU = Long.valueOf(j10 - wdg.gmP.f38327b);
            wdg.f36635f9 = Long.valueOf(j11);
        }
    }

    public static void b(final int i10) {
        f37696b.b(new d7p() { // from class: dg.Q
            @Override // com.incognia.internal.d7p
            public final void run() {
                mXi.W(i10);
            }
        });
    }

    public static void b(qK qKVar) {
        f37696b.b(new C2991w(qKVar, 1));
    }

    public static final void b(Function1 function1) {
        int collectionSizeOrDefault;
        try {
            Collection values = sVU.values();
            ArrayList arrayList = new ArrayList();
            for (Object obj : values) {
                if (((WDG) obj).f36635f9 != null) {
                    arrayList.add(obj);
                }
            }
            List<WDG> G02 = CollectionsKt.G0(arrayList);
            if (G02.isEmpty()) {
                Result.Companion companion = Result.INSTANCE;
                function1.invoke(Result.m65boximpl(Result.m66constructorimpl(CollectionsKt.emptyList())));
                return;
            }
            CollectionsKt.j0(sVU.entrySet(), RZF.f36346b);
            collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(G02, 10);
            ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault);
            for (WDG wdg : G02) {
                arrayList2.add(new C3K(wdg.f36634b, Long.valueOf(wdg.f36633W), wdg.f36635f9, wdg.sVU));
            }
            function1.invoke(Result.m65boximpl(Result.m66constructorimpl(CollectionsKt.w0(arrayList2, new B3()))));
        } catch (Throwable th2) {
            f37695W.b(th2);
            Result.Companion companion2 = Result.INSTANCE;
            function1.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(th2))));
        }
    }
}
