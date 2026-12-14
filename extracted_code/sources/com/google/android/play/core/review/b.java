package com.google.android.play.core.review;

import A.B;
import android.app.Activity;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.room.I;
import bd.C1515a;
import bd.C1516b;
import bd.C1517c;
import cd.h;
import com.google.android.gms.common.api.Status;
import com.google.android.play.core.common.PlayCoreDialogWrapperActivity;
import dd.AbstractC2948a;
import java.util.HashMap;
import java.util.Locale;
import tc.C4874j;
import tc.C4881q;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final C1517c f31502a;

    /* renamed from: b, reason: collision with root package name */
    public final Handler f31503b = new Handler(Looper.getMainLooper());

    public b(C1517c c1517c) {
        this.f31502a = c1517c;
    }

    public final C4881q a(Activity activity, ReviewInfo reviewInfo) {
        zza zzaVar = (zza) reviewInfo;
        if (zzaVar.f31508b) {
            return I.Y0(null);
        }
        Intent intent = new Intent(activity, (Class<?>) PlayCoreDialogWrapperActivity.class);
        intent.putExtra("confirmation_intent", zzaVar.f31507a);
        intent.putExtra("window_flags", activity.getWindow().getDecorView().getWindowSystemUiVisibility());
        C4874j c4874j = new C4874j();
        intent.putExtra("result_receiver", new zzc(this.f31503b, c4874j));
        activity.startActivity(intent);
        return c4874j.f55147a;
    }

    public final C4881q b() {
        C1517c c1517c = this.f31502a;
        D2.a aVar = C1517c.f22986c;
        aVar.w("requestInAppReview (%s)", c1517c.f22988b);
        if (c1517c.f22987a == null) {
            Object[] objArr = new Object[0];
            if (Log.isLoggable("PlayCore", 6)) {
                Log.e("PlayCore", D2.a.x(aVar.f3158b, "Play Store app is either not installed or not the official version", objArr));
            }
            Locale locale = Locale.getDefault();
            HashMap hashMap = AbstractC2948a.f42318a;
            return I.X0(new C1515a(new Status(-1, String.format(locale, "Review Error(%d): %s", -1, !hashMap.containsKey(-1) ? "" : B.n((String) hashMap.get(-1), " (https://developer.android.com/reference/com/google/android/play/core/review/model/ReviewErrorCode.html#", (String) AbstractC2948a.f42319b.get(-1), ")")), null, null)));
        }
        C4874j c4874j = new C4874j();
        h hVar = c1517c.f22987a;
        C1516b c1516b = new C1516b(c1517c, c4874j, c4874j, 0);
        synchronized (hVar.f23705f) {
            hVar.f23704e.add(c4874j);
            c4874j.f55147a.c(new Ve.a(16, hVar, c4874j, false));
        }
        synchronized (hVar.f23705f) {
            try {
                if (hVar.f23710k.getAndIncrement() > 0) {
                    D2.a aVar2 = hVar.f23701b;
                    Object[] objArr2 = new Object[0];
                    aVar2.getClass();
                    if (Log.isLoggable("PlayCore", 3)) {
                        D2.a.x(aVar2.f3158b, "Already connected to the service.", objArr2);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        hVar.a().post(new C1516b(hVar, c4874j, c1516b, 1));
        return c4874j.f55147a;
    }
}
