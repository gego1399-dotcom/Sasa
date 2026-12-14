package ed;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.room.ServiceConnectionC1409n;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import tc.C4874j;

/* renamed from: ed.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3199b {

    /* renamed from: o, reason: collision with root package name */
    public static final HashMap f44023o = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    public final Context f44024a;

    /* renamed from: b, reason: collision with root package name */
    public final x f44025b;

    /* renamed from: c, reason: collision with root package name */
    public final String f44026c;

    /* renamed from: g, reason: collision with root package name */
    public boolean f44030g;

    /* renamed from: h, reason: collision with root package name */
    public final Intent f44031h;

    /* renamed from: i, reason: collision with root package name */
    public final V2.f f44032i;
    public ServiceConnectionC1409n m;
    public IInterface n;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f44027d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public final HashSet f44028e = new HashSet();

    /* renamed from: f, reason: collision with root package name */
    public final Object f44029f = new Object();

    /* renamed from: k, reason: collision with root package name */
    public final cd.f f44034k = new cd.f(1, this);

    /* renamed from: l, reason: collision with root package name */
    public final AtomicInteger f44035l = new AtomicInteger(0);

    /* renamed from: j, reason: collision with root package name */
    public final WeakReference f44033j = new WeakReference(null);

    public C3199b(Context context, x xVar, String str, Intent intent, V2.f fVar) {
        this.f44024a = context;
        this.f44025b = xVar;
        this.f44026c = str;
        this.f44031h = intent;
        this.f44032i = fVar;
    }

    public static /* bridge */ /* synthetic */ void b(C3199b c3199b, y yVar) {
        IInterface iInterface = c3199b.n;
        x xVar = c3199b.f44025b;
        ArrayList arrayList = c3199b.f44027d;
        if (iInterface != null || c3199b.f44030g) {
            if (!c3199b.f44030g) {
                yVar.run();
                return;
            } else {
                xVar.b("Waiting to bind to the service.", new Object[0]);
                arrayList.add(yVar);
                return;
            }
        }
        xVar.b("Initiate binding to the service.", new Object[0]);
        arrayList.add(yVar);
        ServiceConnectionC1409n serviceConnectionC1409n = new ServiceConnectionC1409n(2, c3199b);
        c3199b.m = serviceConnectionC1409n;
        c3199b.f44030g = true;
        if (c3199b.f44024a.bindService(c3199b.f44031h, serviceConnectionC1409n, 1)) {
            return;
        }
        xVar.b("Failed to bind to the service.", new Object[0]);
        c3199b.f44030g = false;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((y) it.next()).a(new C3200c());
        }
        arrayList.clear();
    }

    public final Handler a() {
        Handler handler;
        HashMap hashMap = f44023o;
        synchronized (hashMap) {
            try {
                if (!hashMap.containsKey(this.f44026c)) {
                    HandlerThread handlerThread = new HandlerThread(this.f44026c, 10);
                    handlerThread.start();
                    hashMap.put(this.f44026c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) hashMap.get(this.f44026c);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return handler;
    }

    public final void c(C4874j c4874j) {
        synchronized (this.f44029f) {
            this.f44028e.remove(c4874j);
        }
        a().post(new C3198a(1, this));
    }

    public final void d() {
        HashSet hashSet = this.f44028e;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((C4874j) it.next()).c(new RemoteException(String.valueOf(this.f44026c).concat(" : Binder has died.")));
        }
        hashSet.clear();
    }
}
