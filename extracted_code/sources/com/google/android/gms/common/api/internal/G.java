package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.internal.ListenerHolder;
import tc.C4874j;

/* loaded from: classes3.dex */
public final class G extends C {

    /* renamed from: c, reason: collision with root package name */
    public final ListenerHolder.ListenerKey f28790c;

    public G(ListenerHolder.ListenerKey listenerKey, C4874j c4874j) {
        super(4, c4874j);
        this.f28790c = listenerKey;
    }

    @Override // com.google.android.gms.common.api.internal.H
    public final /* bridge */ /* synthetic */ void c(C2032d c2032d, boolean z5) {
    }

    @Override // com.google.android.gms.common.api.internal.v
    public final Feature[] f(C2040l c2040l) {
        x xVar = (x) c2040l.f28894t.get(this.f28790c);
        if (xVar == null) {
            return null;
        }
        return xVar.f28926a.getRequiredFeatures();
    }

    @Override // com.google.android.gms.common.api.internal.v
    public final boolean g(C2040l c2040l) {
        x xVar = (x) c2040l.f28894t.get(this.f28790c);
        return xVar != null && xVar.f28926a.f28857c;
    }

    @Override // com.google.android.gms.common.api.internal.v
    public final int h(C2040l c2040l) {
        x xVar = (x) c2040l.f28894t.get(this.f28790c);
        if (xVar != null) {
            return xVar.f28926a.f28858d;
        }
        return -1;
    }

    @Override // com.google.android.gms.common.api.internal.C
    public final void i(C2040l c2040l) {
        x xVar = (x) c2040l.f28894t.remove(this.f28790c);
        C4874j c4874j = this.f28783b;
        if (xVar == null) {
            c4874j.d(Boolean.FALSE);
            return;
        }
        xVar.f28927b.unregisterListener(c2040l.f28890b, c4874j);
        xVar.f28926a.clearListener();
    }
}
