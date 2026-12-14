package com.google.android.gms.internal.auth;

import android.os.Bundle;
import android.os.Parcel;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.TaskUtil;
import tc.C4874j;

/* loaded from: classes3.dex */
public final class W0 extends Yb.h {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C4874j f29391b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W0(C4874j c4874j) {
        super("com.google.android.gms.auth.account.data.IGetTokenWithDetailsCallback", 2);
        this.f29391b = c4874j;
    }

    @Override // Yb.h
    public final boolean H0(int i10, Parcel parcel, Parcel parcel2) {
        if (i10 != 2) {
            return false;
        }
        Status status = (Status) AbstractC2078q.a(parcel, Status.CREATOR);
        Bundle bundle = (Bundle) AbstractC2078q.a(parcel, Bundle.CREATOR);
        AbstractC2078q.b(parcel);
        Api api = C2046a.m;
        if (TaskUtil.trySetResultOrApiException(status, bundle, this.f29391b)) {
            return true;
        }
        C2046a.n.w("The task is already complete.", new Object[0]);
        return true;
    }
}
