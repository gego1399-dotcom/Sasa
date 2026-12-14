package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.data.DataHolder;

/* loaded from: classes3.dex */
public abstract class DataHolderNotifier<L> implements ListenerHolder.Notifier<L> {

    /* renamed from: a, reason: collision with root package name */
    public final DataHolder f28785a;

    public DataHolderNotifier(DataHolder dataHolder) {
        this.f28785a = dataHolder;
    }

    @Override // com.google.android.gms.common.api.internal.ListenerHolder.Notifier
    public final void notifyListener(L l10) {
        notifyListener(l10, this.f28785a);
    }

    public abstract void notifyListener(L l10, DataHolder dataHolder);

    @Override // com.google.android.gms.common.api.internal.ListenerHolder.Notifier
    public void onNotifyListenerFailed() {
        DataHolder dataHolder = this.f28785a;
        if (dataHolder != null) {
            dataHolder.close();
        }
    }
}
