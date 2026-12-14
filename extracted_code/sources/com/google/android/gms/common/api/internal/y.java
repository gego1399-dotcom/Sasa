package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.internal.RegistrationMethods;
import tc.C4874j;

/* loaded from: classes3.dex */
public final class y extends RegisterListenerMethod {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RegistrationMethods.Builder f28929e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(RegistrationMethods.Builder builder, ListenerHolder listenerHolder, Feature[] featureArr, boolean z5, int i10) {
        super(listenerHolder, featureArr, z5, i10);
        this.f28929e = builder;
    }

    @Override // com.google.android.gms.common.api.internal.RegisterListenerMethod
    public final void registerListener(Api.AnyClient anyClient, C4874j c4874j) {
        this.f28929e.f28861a.accept(anyClient, c4874j);
    }
}
