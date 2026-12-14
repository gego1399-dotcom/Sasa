package com.google.android.gms.measurement;

import android.app.Service;
import android.app.job.JobParameters;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;
import dc.RunnableC2926o0;
import io.flutter.plugin.platform.y;
import nc.BinderC4405n0;
import nc.C4390i0;
import nc.E1;
import nc.InterfaceC4403m1;
import nc.S;
import q2.AbstractC4637a;

/* loaded from: classes3.dex */
public final class AppMeasurementService extends Service implements InterfaceC4403m1 {

    /* renamed from: a, reason: collision with root package name */
    public y f30801a;

    @Override // nc.InterfaceC4403m1
    public final boolean a(int i10) {
        return stopSelfResult(i10);
    }

    @Override // nc.InterfaceC4403m1
    public final void b(Intent intent) {
        AbstractC4637a.a(intent);
    }

    @Override // nc.InterfaceC4403m1
    public final void c(JobParameters jobParameters) {
        throw new UnsupportedOperationException();
    }

    public final y d() {
        if (this.f30801a == null) {
            this.f30801a = new y((Service) this);
        }
        return this.f30801a;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        y d7 = d();
        d7.getClass();
        if (intent == null) {
            Log.e("FA", "onBind called with null intent");
            return null;
        }
        String action = intent.getAction();
        if ("com.google.android.gms.measurement.START".equals(action)) {
            return new BinderC4405n0(E1.C((Service) d7.f47495b));
        }
        Log.w("FA", "onBind received unknown action: ".concat(String.valueOf(action)));
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        ((Service) d().f47495b).getClass().getSimpleName().concat(" is starting up.");
    }

    @Override // android.app.Service
    public final void onDestroy() {
        ((Service) d().f47495b).getClass().getSimpleName().concat(" is shutting down.");
        super.onDestroy();
    }

    @Override // android.app.Service
    public final void onRebind(Intent intent) {
        d();
        if (intent == null) {
            Log.e("FA", "onRebind called with null intent");
        } else {
            "onRebind called. action: ".concat(String.valueOf(intent.getAction()));
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(final Intent intent, int i10, final int i11) {
        final y d7 = d();
        if (intent == null) {
            d7.getClass();
            Log.w("FA", "AppMeasurementService started with null intent");
            return 2;
        }
        Service service = (Service) d7.f47495b;
        final S s6 = C4390i0.s(service, null, null, null).f52673g;
        C4390i0.m(s6);
        String action = intent.getAction();
        s6.f52434o.d(Integer.valueOf(i11), action, "Local AppMeasurementService called. startId, action");
        if (!"com.google.android.gms.measurement.UPLOAD".equals(action)) {
            return 2;
        }
        Runnable runnable = new Runnable() { // from class: nc.n1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                Service service2 = (Service) io.flutter.plugin.platform.y.this.f47495b;
                InterfaceC4403m1 interfaceC4403m1 = (InterfaceC4403m1) service2;
                int i12 = i11;
                if (interfaceC4403m1.a(i12)) {
                    s6.f52434o.c(Integer.valueOf(i12), "Local AppMeasurementService processed last upload request. StartId");
                    S s10 = C4390i0.s(service2, null, null, null).f52673g;
                    C4390i0.m(s10);
                    s10.f52434o.b("Completed wakeful intent.");
                    interfaceC4403m1.b(intent);
                }
            }
        };
        E1 C9 = E1.C(service);
        C9.c().K(new RunnableC2926o0(d7, C9, runnable));
        return 2;
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        d();
        if (intent == null) {
            Log.e("FA", "onUnbind called with null intent");
            return true;
        }
        "onUnbind called for intent. action: ".concat(String.valueOf(intent.getAction()));
        return true;
    }
}
