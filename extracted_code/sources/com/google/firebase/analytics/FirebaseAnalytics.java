package com.google.firebase.analytics;

import Ed.a;
import Ed.b;
import Ed.c;
import Ed.e;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.room.I;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.C2278q3;
import com.google.android.gms.internal.measurement.C2287r3;
import com.google.android.gms.internal.measurement.M3;
import com.google.android.gms.internal.measurement.zzdd;
import com.google.firebase.FirebaseApp;
import java.util.HashMap;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import nc.P0;
import ze.d;

/* loaded from: classes.dex */
public final class FirebaseAnalytics {

    /* renamed from: c, reason: collision with root package name */
    public static volatile FirebaseAnalytics f33014c;

    /* renamed from: a, reason: collision with root package name */
    public final M3 f33015a;

    /* renamed from: b, reason: collision with root package name */
    public c f33016b;

    public FirebaseAnalytics(M3 m32) {
        Preconditions.checkNotNull(m32);
        this.f33015a = m32;
    }

    public static FirebaseAnalytics getInstance(Context context) {
        if (f33014c == null) {
            synchronized (FirebaseAnalytics.class) {
                try {
                    if (f33014c == null) {
                        f33014c = new FirebaseAnalytics(M3.e(context, null));
                    }
                } finally {
                }
            }
        }
        return f33014c;
    }

    public static P0 getScionFrontendApiImplementation(Context context, Bundle bundle) {
        M3 e10 = M3.e(context, bundle);
        if (e10 == null) {
            return null;
        }
        return new e(e10);
    }

    public final void a(HashMap hashMap) {
        Bundle bundle = new Bundle();
        a aVar = (a) hashMap.get(b.f4233a);
        if (aVar != null) {
            int ordinal = aVar.ordinal();
            if (ordinal == 0) {
                bundle.putString("ad_storage", "granted");
            } else if (ordinal == 1) {
                bundle.putString("ad_storage", "denied");
            }
        }
        a aVar2 = (a) hashMap.get(b.f4234b);
        if (aVar2 != null) {
            int ordinal2 = aVar2.ordinal();
            if (ordinal2 == 0) {
                bundle.putString("analytics_storage", "granted");
            } else if (ordinal2 == 1) {
                bundle.putString("analytics_storage", "denied");
            }
        }
        a aVar3 = (a) hashMap.get(b.f4235c);
        if (aVar3 != null) {
            int ordinal3 = aVar3.ordinal();
            if (ordinal3 == 0) {
                bundle.putString("ad_user_data", "granted");
            } else if (ordinal3 == 1) {
                bundle.putString("ad_user_data", "denied");
            }
        }
        a aVar4 = (a) hashMap.get(b.f4236d);
        if (aVar4 != null) {
            int ordinal4 = aVar4.ordinal();
            if (ordinal4 == 0) {
                bundle.putString("ad_personalization", "granted");
            } else if (ordinal4 == 1) {
                bundle.putString("ad_personalization", "denied");
            }
        }
        M3 m32 = this.f33015a;
        m32.getClass();
        m32.c(new C2278q3(m32, bundle, 1));
    }

    public final ExecutorService b() {
        c cVar;
        synchronized (FirebaseAnalytics.class) {
            try {
                if (this.f33016b == null) {
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    this.f33016b = new c(this, new ArrayBlockingQueue(100));
                }
                cVar = this.f33016b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return cVar;
    }

    public String getFirebaseInstanceId() {
        try {
            Object obj = ze.c.m;
            FirebaseApp d7 = FirebaseApp.d();
            Preconditions.checkArgument(true, "Null is not a valid value of FirebaseApp.");
            return (String) I.K(((ze.c) d7.get(d.class)).c(), 30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e10) {
            throw new IllegalStateException(e10);
        } catch (ExecutionException e11) {
            throw new IllegalStateException(e11.getCause());
        } catch (TimeoutException unused) {
            throw new IllegalThreadStateException("Firebase Installations getId Task has timed out.");
        }
    }

    @Deprecated
    public void setCurrentScreen(Activity activity, String str, String str2) {
        zzdd f6 = zzdd.f(activity);
        M3 m32 = this.f33015a;
        m32.getClass();
        m32.c(new C2287r3(m32, f6, str, str2));
    }
}
