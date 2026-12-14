package com.google.android.gms.common.api.internal;

import android.app.Activity;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.Status;
import java.util.concurrent.CancellationException;
import tc.C4874j;
import tc.C4881q;

/* loaded from: classes3.dex */
public final class s extends M {

    /* renamed from: e, reason: collision with root package name */
    public C4874j f28913e;

    public static s e(Activity activity) {
        LifecycleFragment fragment = LifecycleCallback.getFragment(activity);
        s sVar = (s) fragment.getCallbackOrNull("GmsAvailabilityHelper", s.class);
        if (sVar != null) {
            if (sVar.f28913e.f55147a.l()) {
                sVar.f28913e = new C4874j();
            }
            return sVar;
        }
        s sVar2 = new s(fragment, GoogleApiAvailability.getInstance());
        sVar2.f28913e = new C4874j();
        sVar2.mLifecycleFragment.addCallback("GmsAvailabilityHelper", sVar2);
        return sVar2;
    }

    @Override // com.google.android.gms.common.api.internal.M
    public final void b(ConnectionResult connectionResult, int i10) {
        String str = connectionResult.f28687d;
        if (str == null) {
            str = "Error connecting to Google Play services";
        }
        this.f28913e.a(new Fb.c(new Status(connectionResult, str, connectionResult.f28685b)));
    }

    @Override // com.google.android.gms.common.api.internal.M
    public final void c() {
        Activity lifecycleActivity = this.mLifecycleFragment.getLifecycleActivity();
        if (lifecycleActivity == null) {
            this.f28913e.c(new Fb.c(new Status(8, null, null, null)));
            return;
        }
        int isGooglePlayServicesAvailable = this.f28836d.isGooglePlayServicesAvailable(lifecycleActivity);
        if (isGooglePlayServicesAvailable == 0) {
            this.f28913e.d(null);
        } else {
            if (this.f28913e.f55147a.l()) {
                return;
            }
            d(new ConnectionResult(isGooglePlayServicesAvailable, null, null), 0);
        }
    }

    public final C4881q f() {
        return this.f28913e.f55147a;
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void onDestroy() {
        super.onDestroy();
        this.f28913e.c(new CancellationException("Host activity was destroyed before Google Play services could be made available."));
    }
}
