package cd;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.RemoteException;
import androidx.room.ServiceConnectionC1409n;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import tc.C4874j;

/* loaded from: classes3.dex */
public final class h {
    public static final HashMap n = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    public final Context f23700a;

    /* renamed from: b, reason: collision with root package name */
    public final D2.a f23701b;

    /* renamed from: g, reason: collision with root package name */
    public boolean f23706g;

    /* renamed from: h, reason: collision with root package name */
    public final Intent f23707h;

    /* renamed from: l, reason: collision with root package name */
    public ServiceConnectionC1409n f23711l;
    public d m;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f23703d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public final HashSet f23704e = new HashSet();

    /* renamed from: f, reason: collision with root package name */
    public final Object f23705f = new Object();

    /* renamed from: j, reason: collision with root package name */
    public final f f23709j = new f(0, this);

    /* renamed from: k, reason: collision with root package name */
    public final AtomicInteger f23710k = new AtomicInteger(0);

    /* renamed from: c, reason: collision with root package name */
    public final String f23702c = "com.google.android.finsky.inappreviewservice.InAppReviewService";

    /* renamed from: i, reason: collision with root package name */
    public final WeakReference f23708i = new WeakReference(null);

    public h(Context context, D2.a aVar, Intent intent) {
        this.f23700a = context;
        this.f23701b = aVar;
        this.f23707h = intent;
    }

    public final Handler a() {
        Handler handler;
        HashMap hashMap = n;
        synchronized (hashMap) {
            try {
                if (!hashMap.containsKey(this.f23702c)) {
                    HandlerThread handlerThread = new HandlerThread(this.f23702c, 10);
                    handlerThread.start();
                    hashMap.put(this.f23702c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) hashMap.get(this.f23702c);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return handler;
    }

    public final void b() {
        synchronized (this.f23705f) {
            try {
                Iterator it = this.f23704e.iterator();
                while (it.hasNext()) {
                    ((C4874j) it.next()).c(new RemoteException(String.valueOf(this.f23702c).concat(" : Binder has died.")));
                }
                this.f23704e.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
