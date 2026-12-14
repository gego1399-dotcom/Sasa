package com.shakebugs.shake.internal;

import android.app.Activity;
import android.view.View;
import com.shakebugs.shake.internal.r6;
import java.lang.ref.WeakReference;

/* loaded from: classes4.dex */
public final class B2 implements t6 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u6 f40049a;

    public B2(u6 u6Var) {
        this.f40049a = u6Var;
    }

    @Override // com.shakebugs.shake.internal.t6
    public final void a() {
        WeakReference weakReference;
        WeakReference weakReference2;
        u6 u6Var = this.f40049a;
        weakReference = u6Var.f41246b;
        if (weakReference != null) {
            weakReference2 = u6Var.f41246b;
            ((Activity) weakReference2.get()).getWindow().getDecorView().setOnTouchListener(null);
        }
    }

    @Override // com.shakebugs.shake.internal.t6
    public final void b() {
        WeakReference weakReference;
        WeakReference weakReference2;
        r6 r6Var;
        u6 u6Var = this.f40049a;
        weakReference = u6Var.f41246b;
        if (weakReference != null) {
            weakReference2 = u6Var.f41246b;
            View decorView = ((Activity) weakReference2.get()).getWindow().getDecorView();
            r6Var = u6Var.f41245a;
            decorView.setOnTouchListener(r6Var);
        }
    }

    @Override // com.shakebugs.shake.internal.t6
    public final void a(r6.c cVar) {
        r6 r6Var;
        r6Var = this.f40049a.f41245a;
        r6Var.a(cVar);
    }
}
