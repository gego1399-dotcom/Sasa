package com.braze.managers;

import A.B;
import B.C0132e;
import B5.Z;
import M5.C0600d;
import Rh.C;
import android.graphics.Rect;
import android.view.View;
import com.braze.coroutine.BrazeCoroutineScope;
import com.braze.support.BrazeLogger;
import dl.J;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class g {
    public static void a(String placementId, View view, boolean z5) {
        Intrinsics.d(placementId, "placementId");
        Intrinsics.d(view, "view");
        ReentrantLock reentrantLock = j.f24680k;
        reentrantLock.lock();
        try {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) j.f24677h, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C0132e(12, placementId, view), 7, (Object) null);
            Iterator it = j.f24681l.iterator();
            while (it.hasNext()) {
                d dVar = (d) it.next();
                if (Intrinsics.areEqual(dVar.f24635b.get(), view)) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) j.f24677h, BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new C0132e(13, dVar, placementId), 6, (Object) null);
                    it.remove();
                }
            }
            j.f24681l.add(new d(placementId, new WeakReference(view), z5));
            b();
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public static void b() {
        if (j.f24679j != null) {
            return;
        }
        j.f24679j = BrazeCoroutineScope.launchDelayed$default(BrazeCoroutineScope.INSTANCE, 200L, null, new f(null), 2, null);
    }

    public static final String c(d dVar) {
        return C.p("Resetting impression for ", dVar.a());
    }

    public static final String b(List list) {
        return "Setting banner placement list to " + list;
    }

    public static final String b(d dVar) {
        return B.m("Banner is not shown ", dVar.a(), " because view is null");
    }

    public static void a() {
        ReentrantLock reentrantLock = j.f24680k;
        reentrantLock.lock();
        try {
            Iterator it = j.f24681l.iterator();
            while (it.hasNext()) {
                d dVar = (d) it.next();
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) j.f24677h, BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new C0600d(dVar, 3), 6, (Object) null);
                dVar.f24636c = false;
            }
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
            b();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final boolean a(d dVar) {
        View view = (View) dVar.f24635b.get();
        if (view == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C0600d(dVar, 2), 7, (Object) null);
            return true;
        }
        String str = dVar.f24634a;
        if (view.isShown()) {
            Rect rect = new Rect();
            if (view.getGlobalVisibleRect(rect) && rect.width() != 0 && rect.height() != 0) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new Z(str, 26), 7, (Object) null);
                J.x(BrazeCoroutineScope.INSTANCE, null, null, new e(view, str, dVar, null), 3);
            }
        }
        return false;
    }

    public final void a(List placementIds) {
        Intrinsics.d(placementIds, "placementIds");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new M5.e(0, placementIds), 7, (Object) null);
        ReentrantLock reentrantLock = j.m;
        reentrantLock.lock();
        try {
            ArrayList arrayList = j.n;
            arrayList.clear();
            arrayList.addAll(placementIds);
        } finally {
            reentrantLock.unlock();
        }
    }

    public static final String a(String str, View view) {
        return "Adding monitor for " + str + " for BannerView " + view;
    }

    public static final String a(d dVar, String str) {
        return B.B("Removing banner from monitor list ", dVar.a(), " because view is now used by ", str);
    }

    public static final String a(String str) {
        return B.m("Banner is shown ", str, ".");
    }
}
