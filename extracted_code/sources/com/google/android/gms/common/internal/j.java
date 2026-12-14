package com.google.android.gms.common.internal;

import Ib.m;
import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;

/* loaded from: classes.dex */
public final class j extends m {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ BaseGmsClient f29098g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(BaseGmsClient baseGmsClient, int i10, Bundle bundle) {
        super(baseGmsClient, i10, bundle);
        this.f29098g = baseGmsClient;
    }

    @Override // Ib.m
    public final boolean a() {
        this.f29098g.f28998p.onReportServiceBinding(ConnectionResult.RESULT_SUCCESS);
        return true;
    }

    @Override // Ib.m
    public final void b(ConnectionResult connectionResult) {
        BaseGmsClient baseGmsClient = this.f29098g;
        if (baseGmsClient.enableLocalFallback() && baseGmsClient.d()) {
            baseGmsClient.c();
        } else {
            baseGmsClient.f28998p.onReportServiceBinding(connectionResult);
            baseGmsClient.onConnectionFailed(connectionResult);
        }
    }
}
