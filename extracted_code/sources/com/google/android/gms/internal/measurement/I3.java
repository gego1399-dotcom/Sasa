package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import nc.InterfaceC4424x0;

/* loaded from: classes.dex */
public final class I3 extends AbstractBinderC2208j3 {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC4424x0 f29741a;

    public I3(InterfaceC4424x0 interfaceC4424x0) {
        this.f29741a = interfaceC4424x0;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2218k3
    public final void h(String str, String str2, Bundle bundle, long j10) {
        this.f29741a.onEvent(str, str2, bundle, j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2218k3
    public final int w() {
        return System.identityHashCode(this.f29741a);
    }
}
