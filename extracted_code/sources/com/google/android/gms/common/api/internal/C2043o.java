package com.google.android.gms.common.api.internal;

import Ib.InterfaceC0512a;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.BaseGmsClient;
import java.util.Objects;
import java.util.Set;

/* renamed from: com.google.android.gms.common.api.internal.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2043o implements BaseGmsClient.ConnectionProgressReportCallbacks {

    /* renamed from: a, reason: collision with root package name */
    public final Api.Client f28904a;

    /* renamed from: b, reason: collision with root package name */
    public final ApiKey f28905b;

    /* renamed from: c, reason: collision with root package name */
    public InterfaceC0512a f28906c;

    /* renamed from: d, reason: collision with root package name */
    public Set f28907d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f28908e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ GoogleApiManager f28909f;

    public C2043o(GoogleApiManager googleApiManager, Api.Client client, ApiKey apiKey) {
        Objects.requireNonNull(googleApiManager);
        this.f28909f = googleApiManager;
        this.f28906c = null;
        this.f28907d = null;
        this.f28908e = false;
        this.f28904a = client;
        this.f28905b = apiKey;
    }

    public final void a(ConnectionResult connectionResult) {
        C2040l c2040l = (C2040l) this.f28909f.f28805j.get(this.f28905b);
        if (c2040l != null) {
            c2040l.l(connectionResult);
        }
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.ConnectionProgressReportCallbacks
    public final void onReportServiceBinding(ConnectionResult connectionResult) {
        this.f28909f.n.post(new RunnableC2042n(this, connectionResult));
    }
}
