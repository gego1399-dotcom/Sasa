package com.google.android.gms.common.api.internal;

import ac.HandlerC1144e;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import y.C5264g;

/* renamed from: com.google.android.gms.common.api.internal.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2033e extends M {

    /* renamed from: e, reason: collision with root package name */
    public final C5264g f28880e;

    /* renamed from: f, reason: collision with root package name */
    public final GoogleApiManager f28881f;

    public C2033e(LifecycleFragment lifecycleFragment, GoogleApiManager googleApiManager, GoogleApiAvailability googleApiAvailability) {
        super(lifecycleFragment, googleApiAvailability);
        this.f28880e = new C5264g(0);
        this.f28881f = googleApiManager;
        this.mLifecycleFragment.addCallback("ConnectionlessLifecycleHelper", this);
    }

    @Override // com.google.android.gms.common.api.internal.M
    public final void b(ConnectionResult connectionResult, int i10) {
        this.f28881f.i(connectionResult, i10);
    }

    @Override // com.google.android.gms.common.api.internal.M
    public final void c() {
        HandlerC1144e handlerC1144e = this.f28881f.n;
        handlerC1144e.sendMessage(handlerC1144e.obtainMessage(3));
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void onResume() {
        super.onResume();
        if (this.f28880e.isEmpty()) {
            return;
        }
        this.f28881f.e(this);
    }

    @Override // com.google.android.gms.common.api.internal.M, com.google.android.gms.common.api.internal.LifecycleCallback
    public final void onStart() {
        super.onStart();
        if (this.f28880e.isEmpty()) {
            return;
        }
        this.f28881f.e(this);
    }

    @Override // com.google.android.gms.common.api.internal.M, com.google.android.gms.common.api.internal.LifecycleCallback
    public final void onStop() {
        super.onStop();
        GoogleApiManager googleApiManager = this.f28881f;
        googleApiManager.getClass();
        synchronized (GoogleApiManager.f28793r) {
            try {
                if (googleApiManager.f28806k == this) {
                    googleApiManager.f28806k = null;
                    googleApiManager.f28807l.clear();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
