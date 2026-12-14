package com.google.android.gms.auth.api.signin.internal;

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Status;

/* loaded from: classes3.dex */
public final class g extends zbl {
    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ Fb.k createFailedResult(Status status) {
        return status;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.common.api.internal.BaseImplementation.ApiMethodImpl
    public final void doExecute(Api.AnyClient anyClient) {
        c cVar = (c) anyClient;
        k kVar = (k) cVar.getService();
        d dVar = new d(this, 2);
        GoogleSignInOptions googleSignInOptions = cVar.f28668K;
        kVar.getClass();
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(kVar.f18701q);
        int i10 = Yb.i.f18709a;
        obtain.writeStrongBinder(dVar);
        Yb.i.c(obtain, googleSignInOptions);
        kVar.F0(103, obtain);
    }
}
