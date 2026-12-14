package com.google.android.gms.location;

import android.os.Parcel;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.internal.identity.AbstractC2105k;

/* loaded from: classes3.dex */
public abstract class p extends Yb.h implements q {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f30651b = 0;

    @Override // Yb.h
    public final boolean G0(int i10, Parcel parcel) {
        ListenerHolder listenerHolder;
        if (i10 != 1) {
            return false;
        }
        AbstractC2105k.d(parcel);
        com.google.android.gms.internal.identity.w wVar = (com.google.android.gms.internal.identity.w) this;
        synchronized (wVar) {
            listenerHolder = wVar.f29532q;
        }
        listenerHolder.notifyListener(new com.google.android.gms.internal.identity.v());
        return true;
    }
}
