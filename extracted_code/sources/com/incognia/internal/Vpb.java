package com.incognia.internal;

import Aa.a;
import android.net.TrafficStats;
import android.os.Handler;
import android.os.HandlerThread;
import androidx.room.I;
import dg.C2983n;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;

/* loaded from: classes.dex */
public final class Vpb {

    /* renamed from: J, reason: collision with root package name */
    public static final ArrayList f36592J;
    public static final Handler PqK;

    /* renamed from: V, reason: collision with root package name */
    public static final Handler f36593V;

    /* renamed from: f9, reason: collision with root package name */
    public static final Thread.UncaughtExceptionHandler f36596f9;
    public static final HandlerThread gmP;
    public static final ArrayList olU;
    public static final HandlerThread sVU;

    /* renamed from: b, reason: collision with root package name */
    public static final AtomicInteger f36595b = new AtomicInteger(0);

    /* renamed from: W, reason: collision with root package name */
    public static final XYO f36594W = new XYO();

    static {
        int collectionSizeOrDefault;
        int collectionSizeOrDefault2;
        int i10 = 0;
        C2983n c2983n = new C2983n(1);
        f36596f9 = c2983n;
        sVU = TVm.b(c2983n);
        gmP = TVm.b(c2983n);
        List G02 = CollectionsKt.G0(I.U1(0, 2));
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(G02, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator it = G02.iterator();
        while (it.hasNext()) {
            ((Number) it.next()).intValue();
            AtomicInteger atomicInteger = TVm.f36471b;
            arrayList.add(TVm.b(f36596f9));
        }
        f36592J = new ArrayList();
        PqK = new Handler(sVU.getLooper());
        f36593V = new Handler(gmP.getLooper());
        collectionSizeOrDefault2 = CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10);
        ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault2);
        int size = arrayList.size();
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            arrayList2.add(new Handler(((HandlerThread) obj).getLooper()));
        }
        olU = arrayList2;
        f36593V.post(new a(7));
    }

    public static final void b(Thread thread, Throwable th2) {
        try {
            f36594W.b(th2);
        } catch (Throwable unused) {
        }
    }

    public static final void b() {
        try {
            TrafficStats.setThreadStatsTag((int) Thread.currentThread().getId());
        } catch (Throwable unused) {
        }
    }
}
