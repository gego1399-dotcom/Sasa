package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Api.AnyClient;
import com.google.android.gms.common.api.internal.ListenerHolder;
import tc.C4874j;

/* loaded from: classes3.dex */
public abstract class UnregisterListenerMethod<A extends Api.AnyClient, L> {

    /* renamed from: a, reason: collision with root package name */
    public final ListenerHolder.ListenerKey f28876a;

    public UnregisterListenerMethod(ListenerHolder.ListenerKey<L> listenerKey) {
        this.f28876a = listenerKey;
    }

    public ListenerHolder.ListenerKey<L> getListenerKey() {
        return this.f28876a;
    }

    public abstract void unregisterListener(A a2, C4874j c4874j) throws RemoteException;
}
