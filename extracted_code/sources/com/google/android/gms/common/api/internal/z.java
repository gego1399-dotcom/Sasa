package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.api.internal.RegistrationMethods;
import tc.C4874j;

/* loaded from: classes3.dex */
public final class z extends UnregisterListenerMethod {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ RegistrationMethods.Builder f28930b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(RegistrationMethods.Builder builder, ListenerHolder.ListenerKey listenerKey) {
        super(listenerKey);
        this.f28930b = builder;
    }

    @Override // com.google.android.gms.common.api.internal.UnregisterListenerMethod
    public final void unregisterListener(Api.AnyClient anyClient, C4874j c4874j) {
        this.f28930b.f28862b.accept(anyClient, c4874j);
    }
}
