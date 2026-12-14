package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Api.AnyClient;
import com.google.android.gms.common.api.internal.ListenerHolder;
import tc.C4874j;

/* loaded from: classes3.dex */
public abstract class RegisterListenerMethod<A extends Api.AnyClient, L> {

    /* renamed from: a, reason: collision with root package name */
    public final ListenerHolder f28855a;

    /* renamed from: b, reason: collision with root package name */
    public final Feature[] f28856b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f28857c;

    /* renamed from: d, reason: collision with root package name */
    public final int f28858d;

    public RegisterListenerMethod(ListenerHolder<L> listenerHolder, Feature[] featureArr, boolean z5, int i10) {
        this.f28855a = listenerHolder;
        this.f28856b = featureArr;
        this.f28857c = z5;
        this.f28858d = i10;
    }

    public final int a() {
        return this.f28858d;
    }

    public void clearListener() {
        this.f28855a.clear();
    }

    public ListenerHolder.ListenerKey<L> getListenerKey() {
        return this.f28855a.getListenerKey();
    }

    public Feature[] getRequiredFeatures() {
        return this.f28856b;
    }

    public abstract void registerListener(A a2, C4874j c4874j) throws RemoteException;

    public RegisterListenerMethod(ListenerHolder<L> listenerHolder) {
        this(listenerHolder, null, false, 0);
    }

    public RegisterListenerMethod(ListenerHolder<L> listenerHolder, Feature[] featureArr, boolean z5) {
        this(listenerHolder, featureArr, z5, 0);
    }
}
