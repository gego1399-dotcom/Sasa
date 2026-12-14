package com.google.android.gms.internal.auth;

import android.os.Parcel;
import com.google.android.gms.auth.api.AuthProxy;
import com.google.android.gms.auth.api.proxy.ProxyRequest;
import com.google.android.gms.common.api.GoogleApiClient;

/* renamed from: com.google.android.gms.internal.auth.j, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2064j extends zzbi {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ ProxyRequest f29409o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2064j(GoogleApiClient googleApiClient, ProxyRequest proxyRequest) {
        super(AuthProxy.API, googleApiClient);
        this.f29409o = proxyRequest;
    }

    @Override // com.google.android.gms.internal.auth.zzbi
    public final void f(C2058g c2058g) {
        BinderC2060h binderC2060h = new BinderC2060h(2, this);
        Parcel H02 = c2058g.H0();
        AbstractC2078q.d(H02, binderC2060h);
        AbstractC2078q.c(H02, this.f29409o);
        c2058g.J0(1, H02);
    }
}
