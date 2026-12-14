package com.shakebugs.shake.internal;

import android.view.View;
import com.shakebugs.shake.internal.h6;

/* loaded from: classes4.dex */
public final class A0 implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h6 f40035a;

    public A0(h6 h6Var) {
        this.f40035a = h6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        h6.h hVar;
        h6.h hVar2;
        h6 h6Var = this.f40035a;
        hVar = h6Var.f40614r;
        if (hVar != null) {
            hVar2 = h6Var.f40614r;
            hVar2.b();
        }
    }
}
