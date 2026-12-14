package com.google.android.gms.measurement;

import Ac.d;
import W4.f;
import android.app.Service;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.C2307t3;
import com.google.android.gms.internal.measurement.M3;
import dc.RunnableC2926o0;
import io.flutter.plugin.platform.y;
import java.util.Objects;
import nc.E1;
import nc.InterfaceC4403m1;
import nc.S;

/* loaded from: classes3.dex */
public final class AppMeasurementJobService extends JobService implements InterfaceC4403m1 {

    /* renamed from: a, reason: collision with root package name */
    public y f30799a;

    @Override // nc.InterfaceC4403m1
    public final boolean a(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // nc.InterfaceC4403m1
    public final void b(Intent intent) {
    }

    @Override // nc.InterfaceC4403m1
    public final void c(JobParameters jobParameters) {
        jobFinished(jobParameters, false);
    }

    public final y d() {
        if (this.f30799a == null) {
            this.f30799a = new y((Service) this);
        }
        return this.f30799a;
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

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        JobParameters jobParameters2;
        y d7 = d();
        Service service = (Service) d7.f47495b;
        String string = jobParameters.getExtras().getString("action");
        "onStartJob received action: ".concat(String.valueOf(string));
        if (Objects.equals(string, "com.google.android.gms.measurement.UPLOAD")) {
            String str = (String) Preconditions.checkNotNull(string);
            E1 C9 = E1.C(service);
            S b7 = C9.b();
            f fVar = C9.m.f52670d;
            b7.f52434o.c(str, "Local AppMeasurementJobService called. action");
            jobParameters2 = jobParameters;
            C9.c().K(new RunnableC2926o0(d7, C9, new d(20, d7, b7, jobParameters2, false)));
        } else {
            jobParameters2 = jobParameters;
        }
        if (!Objects.equals(string, "com.google.android.gms.measurement.SCION_UPLOAD")) {
            return true;
        }
        M3 e10 = M3.e(service, null);
        RunnableC2926o0 runnableC2926o0 = new RunnableC2926o0(22, d7, jobParameters2, false);
        e10.getClass();
        e10.c(new C2307t3(e10, runnableC2926o0));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return false;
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
