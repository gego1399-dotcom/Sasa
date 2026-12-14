package com.incognia.internal;

import android.content.Context;
import android.util.Log;
import bg.a;
import com.incognia.IncogniaOptions;
import com.incognia.internal.RjL;
import dg.C2970a;
import dg.C2989u;
import dg.C2991w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class RjL {

    /* renamed from: b, reason: collision with root package name */
    public static final pl2 f36356b = new pl2(Pgh.f36235b, true);

    /* renamed from: W, reason: collision with root package name */
    public static final fX f36355W = new C2989u();

    public static final void W() {
        f9();
    }

    public static final void b(Function1 function1) {
        try {
            function1.invoke((ow) DDS.f35308b.get());
        } catch (Throwable th2) {
            L3 l32 = new L3(th2);
            if (eSs.f37155b.get()) {
                Log.e("Incognia", "Error running the Incognia SDK! " + l32.getMessage());
            }
            ow owVar = (ow) DDS.f35308b.get();
            owVar.getClass();
            if (owVar instanceof zfv) {
                ((Q6I) X8.W()).f36262P.b(th2, false);
            } else {
                Lsv.b(th2, false);
            }
        }
    }

    public static void f9() {
        try {
            X8.W();
            List b7 = b();
            ArrayList arrayList = new ArrayList();
            for (Object obj : b7) {
                if (Intrinsics.areEqual(((Gg) obj).sVU(), b66.f36939b)) {
                    arrayList.add(obj);
                }
            }
            CountDownLatch countDownLatch = new CountDownLatch(arrayList.size());
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj2 = arrayList.get(i10);
                i10++;
                ((Gg) obj2).b(new Cj0(countDownLatch));
            }
            countDownLatch.await();
        } catch (NullPointerException unused) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:156:0x01bb, code lost:
    
        if (r4 == null) goto L78;
     */
    /* JADX WARN: Removed duplicated region for block: B:104:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x042d A[Catch: all -> 0x043b, TryCatch #2 {all -> 0x043b, blocks: (B:65:0x0416, B:67:0x042d, B:68:0x0435), top: B:64:0x0416 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void b(com.incognia.internal.vY r20) {
        /*
            Method dump skipped, instructions count: 1108
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.incognia.internal.RjL.b(com.incognia.internal.vY):void");
    }

    public static List b() {
        return CollectionsKt.listOf(((Q6I) X8.W()).f36262P, ((Q6I) X8.W()).sVU, ((Q6I) X8.W()).gmP, ((Q6I) X8.W()).f36266S, ((Q6I) X8.W()).f36256H, ((Q6I) X8.W()).H02, ((Q6I) X8.W()).ar, ((Q6I) X8.W()).PqK, ((Q6I) X8.W()).f36258J, ((Q6I) X8.W()).mn, ((Q6I) X8.W()).oI, ((Q6I) X8.W()).IB, ((Q6I) X8.W()).olU, ((Q6I) X8.W()).f36260L, ((Q6I) X8.W()).f36270Y, ((Q6I) X8.W()).f36271b, ((Q6I) X8.W()).Gw, ((Q6I) X8.W()).f36255G, ((Q6I) X8.W()).qnE, ((Q6I) X8.W()).jG, ((Q6I) X8.W()).vZZ, ((Q6I) X8.W()).f36269W);
    }

    public static final void b(ow owVar) {
        if (Intrinsics.areEqual(owVar, RXl.f36344b)) {
            f36356b.b(new C2970a(3));
        }
    }

    public static void b(Context context, final IncogniaOptions incogniaOptions) {
        adG.b();
        final int b7 = mXi.b("internal_init");
        OQ.f36095b = context.getApplicationContext().getApplicationContext();
        AtomicReference atomicReference = DDS.f35308b;
        f0 f0Var = f0.f37187b;
        GLs gLs = GLs.f35553b;
        AtomicReference atomicReference2 = DDS.f35308b;
        while (true) {
            if (atomicReference2.compareAndSet(f0Var, gLs)) {
                Iterator it = DDS.f35307W.iterator();
                while (it.hasNext()) {
                    ((fX) it.next()).b(gLs);
                }
            } else if (atomicReference2.get() != f0Var) {
                break;
            }
        }
        AtomicReference atomicReference3 = IZZ.f35697W;
        Context context2 = OQ.f36095b;
        if (context2 != null) {
            IZZ.b(context2.getApplicationContext());
            f36356b.b(new d7p() { // from class: dg.v
                @Override // com.incognia.internal.d7p
                public final void run() {
                    RjL.b(IncogniaOptions.this, b7);
                }
            });
            return;
        }
        throw new NullPointerException("Using SDK context before initialization");
    }

    public static final void b(IncogniaOptions incogniaOptions, int i10) {
        vY vYVar;
        if (incogniaOptions != null) {
            try {
                vYVar = new vY(incogniaOptions.getAppId(), incogniaOptions.getLogEnabled(), incogniaOptions.getLocationEnabled(), incogniaOptions.getInstalledAppsCollectionEnabled(), 16);
            } catch (Throwable th2) {
                try {
                    AtomicReference atomicReference = DDS.f35308b;
                    DDS.b(d3Z.f37071b);
                    f36356b.b(new a(9, th2));
                    return;
                } finally {
                    mXi.f9(i10);
                }
            }
        } else {
            vYVar = null;
        }
        ow owVar = (ow) DDS.f35308b.get();
        if (Intrinsics.areEqual(owVar, GLs.f35553b)) {
            b(vYVar);
        } else if (Intrinsics.areEqual(owVar, zfv.f38761b)) {
            eSs.f37155b.get();
        } else {
            if (Intrinsics.areEqual(owVar, RXl.f36344b) ? true : Intrinsics.areEqual(owVar, d3Z.f37071b)) {
                if (eSs.f37155b.get()) {
                    Log.e("Incognia", "Incognia SDK is in an error state and won't initialize");
                }
            } else {
                Intrinsics.areEqual(owVar, f0.f37187b);
            }
        }
    }

    public static final void b(Throwable th2) {
        L3 l32 = new L3(th2);
        if (eSs.f37155b.get()) {
            Log.e("Incognia", "Error initializing Incognia SDK! " + l32.getMessage());
        }
        Lsv.b(th2, true);
        f9();
        AtomicReference atomicReference = DDS.f35308b;
        DDS.b(RXl.f36344b);
    }

    public static void b(Fk fk2) {
        f36356b.b(new C2991w(fk2, 0));
    }
}
