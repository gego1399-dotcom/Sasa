package com.google.android.gms.common.api.internal;

import ac.HandlerC1144e;
import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public abstract class M extends LifecycleCallback implements DialogInterface.OnCancelListener {

    /* renamed from: a, reason: collision with root package name */
    public volatile boolean f28833a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicReference f28834b;

    /* renamed from: c, reason: collision with root package name */
    public final HandlerC1144e f28835c;

    /* renamed from: d, reason: collision with root package name */
    public final GoogleApiAvailability f28836d;

    public M(LifecycleFragment lifecycleFragment, GoogleApiAvailability googleApiAvailability) {
        super(lifecycleFragment);
        this.f28834b = new AtomicReference(null);
        this.f28835c = new HandlerC1144e(Looper.getMainLooper(), 0);
        this.f28836d = googleApiAvailability;
    }

    public final void a(ConnectionResult connectionResult, int i10) {
        this.f28834b.set(null);
        b(connectionResult, i10);
    }

    public abstract void b(ConnectionResult connectionResult, int i10);

    public abstract void c();

    public final void d(ConnectionResult connectionResult, int i10) {
        J j10 = new J(connectionResult, i10);
        if (AbstractC1704b.n(this.f28834b, j10)) {
            this.f28835c.post(new L(0, this, j10));
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void onActivityResult(int i10, int i11, Intent intent) {
        AtomicReference atomicReference = this.f28834b;
        J j10 = (J) atomicReference.get();
        if (i10 != 1) {
            if (i10 == 2) {
                int isGooglePlayServicesAvailable = this.f28836d.isGooglePlayServicesAvailable(getActivity());
                if (isGooglePlayServicesAvailable == 0) {
                    atomicReference.set(null);
                    c();
                    return;
                } else {
                    if (j10 == null) {
                        return;
                    }
                    if (j10.b().f28685b == 18 && isGooglePlayServicesAvailable == 18) {
                        return;
                    }
                }
            }
        } else if (i11 == -1) {
            atomicReference.set(null);
            c();
            return;
        } else if (i11 == 0) {
            if (j10 != null) {
                a(new ConnectionResult(intent != null ? intent.getIntExtra("<<ResolutionFailureErrorDetail>>", 13) : 13, null, j10.b().toString()), j10.a());
                return;
            }
            return;
        }
        if (j10 != null) {
            a(j10.b(), j10.a());
        }
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        ConnectionResult connectionResult = new ConnectionResult(13, null, null);
        J j10 = (J) this.f28834b.get();
        a(connectionResult, j10 == null ? -1 : j10.a());
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.f28834b.set(bundle.getBoolean("resolving_error", false) ? new J(new ConnectionResult(bundle.getInt("failed_status"), (PendingIntent) bundle.getParcelable("failed_resolution"), null), bundle.getInt("failed_client_id", -1)) : null);
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        J j10 = (J) this.f28834b.get();
        if (j10 == null) {
            return;
        }
        bundle.putBoolean("resolving_error", true);
        bundle.putInt("failed_client_id", j10.a());
        bundle.putInt("failed_status", j10.b().f28685b);
        bundle.putParcelable("failed_resolution", j10.b().f28686c);
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public void onStart() {
        super.onStart();
        this.f28833a = true;
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public void onStop() {
        super.onStop();
        this.f28833a = false;
    }
}
