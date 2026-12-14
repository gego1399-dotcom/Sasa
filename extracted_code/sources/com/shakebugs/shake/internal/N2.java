package com.shakebugs.shake.internal;

import android.view.View;

/* loaded from: classes4.dex */
public final /* synthetic */ class N2 implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40163a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y4 f40164b;

    public /* synthetic */ N2(y4 y4Var, int i10) {
        this.f40163a = i10;
        this.f40164b = y4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f40163a) {
            case 0:
                y4.a(this.f40164b, view);
                break;
            default:
                y4.b(this.f40164b, view);
                break;
        }
    }
}
