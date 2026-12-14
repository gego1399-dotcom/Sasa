package com.google.android.gms.auth.api.signin.internal;

import android.content.Context;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Status;

/* loaded from: classes3.dex */
public final class e extends zbl {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Context f28671o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ GoogleSignInOptions f28672p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(GoogleApiClient googleApiClient, Context context, GoogleSignInOptions googleSignInOptions) {
        super(googleApiClient);
        this.f28671o = context;
        this.f28672p = googleSignInOptions;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ Fb.k createFailedResult(Status status) {
        return new Db.b(null, status);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.common.api.internal.BaseImplementation.ApiMethodImpl
    public final void doExecute(Api.AnyClient anyClient) {
        k kVar = (k) ((c) anyClient).getService();
        d dVar = new d(this, 0);
        kVar.getClass();
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(kVar.f18701q);
        int i10 = Yb.i.f18709a;
        obtain.writeStrongBinder(dVar);
        Yb.i.c(obtain, this.f28672p);
        kVar.F0(101, obtain);
    }
}
