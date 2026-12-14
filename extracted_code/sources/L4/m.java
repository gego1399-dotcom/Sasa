package L4;

import Fi.N;
import Hh.s;
import V2.w;
import android.app.Activity;
import android.content.Context;
import android.os.IBinder;
import android.view.Window;
import android.view.WindowManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class m implements J4.a {

    /* renamed from: c, reason: collision with root package name */
    public static volatile m f9716c;

    /* renamed from: d, reason: collision with root package name */
    public static final ReentrantLock f9717d = new ReentrantLock();

    /* renamed from: a, reason: collision with root package name */
    public final a f9718a;

    /* renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f9719b = new CopyOnWriteArrayList();

    public m(k kVar) {
        this.f9718a = kVar;
        if (kVar != null) {
            kVar.d(new N(15, this));
        }
    }

    @Override // J4.a
    public final void a(s sVar) {
        synchronized (f9717d) {
            try {
                if (this.f9718a == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                Iterator it = this.f9719b.iterator();
                while (it.hasNext()) {
                    l lVar = (l) it.next();
                    if (lVar.f9714b == sVar) {
                        arrayList.add(lVar);
                    }
                }
                this.f9719b.removeAll(arrayList);
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Activity activity = ((l) it2.next()).f9713a;
                    CopyOnWriteArrayList copyOnWriteArrayList = this.f9719b;
                    if (copyOnWriteArrayList == null || !copyOnWriteArrayList.isEmpty()) {
                        Iterator it3 = copyOnWriteArrayList.iterator();
                        while (it3.hasNext()) {
                            if (Intrinsics.areEqual(((l) it3.next()).f9713a, activity)) {
                                break;
                            }
                        }
                    }
                    a aVar = this.f9718a;
                    if (aVar != null) {
                        ((k) aVar).b(activity);
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // J4.a
    public final void b(Context context, w wVar, s sVar) {
        Object obj;
        WindowManager.LayoutParams attributes;
        Unit unit = null;
        r1 = null;
        IBinder iBinder = null;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            ReentrantLock reentrantLock = f9717d;
            reentrantLock.lock();
            try {
                a aVar = this.f9718a;
                if (aVar == null) {
                    sVar.accept(new I4.k(CollectionsKt.emptyList()));
                    return;
                }
                CopyOnWriteArrayList copyOnWriteArrayList = this.f9719b;
                boolean z5 = false;
                if (copyOnWriteArrayList == null || !copyOnWriteArrayList.isEmpty()) {
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        } else if (Intrinsics.areEqual(((l) it.next()).f9713a, activity)) {
                            z5 = true;
                            break;
                        }
                    }
                }
                l lVar = new l(activity, wVar, sVar);
                copyOnWriteArrayList.add(lVar);
                if (z5) {
                    Iterator it2 = copyOnWriteArrayList.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            obj = null;
                            break;
                        } else {
                            obj = it2.next();
                            if (Intrinsics.areEqual(activity, ((l) obj).f9713a)) {
                                break;
                            }
                        }
                    }
                    l lVar2 = (l) obj;
                    I4.k kVar = lVar2 != null ? lVar2.f9715c : null;
                    if (kVar != null) {
                        lVar.f9715c = kVar;
                        lVar.f9714b.accept(kVar);
                    }
                } else {
                    k kVar2 = (k) aVar;
                    Window window = activity.getWindow();
                    if (window != null && (attributes = window.getAttributes()) != null) {
                        iBinder = attributes.token;
                    }
                    if (iBinder != null) {
                        kVar2.c(iBinder, activity);
                    } else {
                        activity.getWindow().getDecorView().addOnAttachStateChangeListener(new j(kVar2, activity));
                    }
                }
                Unit unit2 = Unit.INSTANCE;
                reentrantLock.unlock();
                unit = Unit.INSTANCE;
            } finally {
                reentrantLock.unlock();
            }
        }
        if (unit == null) {
            sVar.accept(new I4.k(CollectionsKt.emptyList()));
        }
    }
}
