package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.internal.BackgroundDetector;

/* renamed from: com.google.android.gms.common.api.internal.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2037i implements BackgroundDetector.BackgroundStateChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GoogleApiManager f28885a;

    public C2037i(GoogleApiManager googleApiManager) {
        this.f28885a = googleApiManager;
    }

    @Override // com.google.android.gms.common.api.internal.BackgroundDetector.BackgroundStateChangeListener
    public final void onBackgroundStateChanged(boolean z5) {
        Boolean valueOf = Boolean.valueOf(z5);
        GoogleApiManager googleApiManager = this.f28885a;
        googleApiManager.n.sendMessage(googleApiManager.n.obtainMessage(1, valueOf));
    }
}
