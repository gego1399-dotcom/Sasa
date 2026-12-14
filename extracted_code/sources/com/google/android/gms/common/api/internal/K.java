package com.google.android.gms.common.api.internal;

import android.app.Dialog;

/* loaded from: classes3.dex */
public final class K extends AbstractC2045q {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Dialog f28823a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ L f28824b;

    public K(L l10, Dialog dialog) {
        this.f28823a = dialog;
        this.f28824b = l10;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2045q
    public final void a() {
        M m = (M) this.f28824b.f28827c;
        m.f28834b.set(null);
        m.c();
        Dialog dialog = this.f28823a;
        if (dialog.isShowing()) {
            dialog.dismiss();
        }
    }
}
