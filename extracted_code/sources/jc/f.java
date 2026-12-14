package jc;

import android.content.Context;
import android.os.Bundle;
import android.os.StrictMode;
import android.widget.FrameLayout;
import com.google.android.gms.dynamic.DeferredLifecycleHelper;
import com.google.android.gms.maps.GoogleMapOptions;

/* loaded from: classes3.dex */
public final class f extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    public final k f50018a;

    public f(Context context) {
        super(context);
        this.f50018a = new k(this, context, null);
        setClickable(true);
    }

    public final void a(Bundle bundle) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
        try {
            k kVar = this.f50018a;
            kVar.onCreate(bundle);
            if (kVar.getDelegate() == null) {
                DeferredLifecycleHelper.showGooglePlayUnavailableMessage(this);
            }
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public final void b() {
        this.f50018a.onDestroy();
    }

    public final void c() {
        this.f50018a.onPause();
    }

    public final void d() {
        this.f50018a.onResume();
    }

    public f(Context context, GoogleMapOptions googleMapOptions) {
        super(context);
        this.f50018a = new k(this, context, googleMapOptions);
        setClickable(true);
    }
}
