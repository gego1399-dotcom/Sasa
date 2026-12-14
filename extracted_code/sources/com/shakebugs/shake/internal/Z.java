package com.shakebugs.shake.internal;

import android.view.View;
import android.widget.ProgressBar;
import com.shakebugs.shake.internal.h6;

/* loaded from: classes4.dex */
public final class Z implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h6 f40266a;

    public Z(h6 h6Var) {
        this.f40266a = h6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        h6.h hVar;
        ProgressBar progressBar;
        h6.h hVar2;
        h6 h6Var = this.f40266a;
        hVar = h6Var.f40614r;
        if (hVar != null) {
            h6.f40598v = 0;
            progressBar = h6Var.f40612p;
            progressBar.setProgress(0);
            hVar2 = h6Var.f40614r;
            hVar2.a();
        }
    }
}
