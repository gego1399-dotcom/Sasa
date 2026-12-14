package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import nc.InterfaceC4422w0;

/* loaded from: classes.dex */
public final class H3 extends AbstractBinderC2208j3 {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC4422w0 f29724a;

    public H3(InterfaceC4422w0 interfaceC4422w0) {
        this.f29724a = interfaceC4422w0;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2218k3
    public final void h(String str, String str2, Bundle bundle, long j10) {
        this.f29724a.interceptEvent(str, str2, bundle, j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2218k3
    public final int w() {
        return System.identityHashCode(this.f29724a);
    }
}
