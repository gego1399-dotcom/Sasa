package Dd;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.google.firebase.FirebaseApp;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import y.C5261d;

/* loaded from: classes3.dex */
public final class f extends BroadcastReceiver {

    /* renamed from: b, reason: collision with root package name */
    public static final AtomicReference f3539b = new AtomicReference();

    /* renamed from: a, reason: collision with root package name */
    public final Context f3540a;

    public f(Context context) {
        this.f3540a = context;
    }

    public static void a(Context context) {
        AtomicReference atomicReference = f3539b;
        if (atomicReference.get() == null) {
            f fVar = new f(context);
            while (!atomicReference.compareAndSet(null, fVar)) {
                if (atomicReference.get() != null) {
                    return;
                }
            }
            context.registerReceiver(fVar, new IntentFilter("android.intent.action.USER_UNLOCKED"));
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        synchronized (FirebaseApp.f32988k) {
            try {
                Iterator it = ((C5261d) FirebaseApp.f32989l.values()).iterator();
                while (it.hasNext()) {
                    ((FirebaseApp) it.next()).f();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f3540a.unregisterReceiver(this);
    }
}
