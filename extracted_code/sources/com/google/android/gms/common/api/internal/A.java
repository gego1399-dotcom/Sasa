package com.google.android.gms.common.api.internal;

import ac.HandlerC1144e;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.signin.internal.SignInClientImpl;
import java.util.Set;
import qc.AbstractBinderC4654a;

/* loaded from: classes.dex */
public final class A extends AbstractBinderC4654a implements Fb.e, Fb.f {

    /* renamed from: w, reason: collision with root package name */
    public static final pc.b f28753w = pc.d.f53955a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f28754b;

    /* renamed from: q, reason: collision with root package name */
    public final Handler f28755q;

    /* renamed from: r, reason: collision with root package name */
    public final pc.b f28756r;

    /* renamed from: s, reason: collision with root package name */
    public final Set f28757s;

    /* renamed from: t, reason: collision with root package name */
    public final ClientSettings f28758t;
    public pc.e u;

    /* renamed from: v, reason: collision with root package name */
    public C2043o f28759v;

    public A(Context context, HandlerC1144e handlerC1144e, ClientSettings clientSettings) {
        super("com.google.android.gms.signin.internal.ISignInCallbacks", 0);
        this.f28754b = context;
        this.f28755q = handlerC1144e;
        this.f28758t = (ClientSettings) Preconditions.checkNotNull(clientSettings, "ClientSettings must not be null");
        this.f28757s = clientSettings.getRequiredScopes();
        this.f28756r = f28753w;
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public final void onConnected(Bundle bundle) {
        ((SignInClientImpl) this.u).h(this);
    }

    @Override // com.google.android.gms.common.api.internal.OnConnectionFailedListener
    public final void onConnectionFailed(ConnectionResult connectionResult) {
        this.f28759v.a(connectionResult);
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public final void onConnectionSuspended(int i10) {
        C2043o c2043o = this.f28759v;
        C2040l c2040l = (C2040l) c2043o.f28909f.f28805j.get(c2043o.f28905b);
        if (c2040l != null) {
            if (c2040l.f28896w) {
                c2040l.l(new ConnectionResult(17, null, null));
            } else {
                c2040l.onConnectionSuspended(i10);
            }
        }
    }
}
