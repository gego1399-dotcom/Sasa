package com.shakebugs.shake.internal;

import android.app.Activity;
import android.content.Context;
import com.shakebugs.shake.internal.h6;
import java.lang.ref.WeakReference;

/* loaded from: classes4.dex */
public final class V0 implements j6 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k6 f40244a;

    public V0(k6 k6Var) {
        this.f40244a = k6Var;
    }

    @Override // com.shakebugs.shake.internal.j6
    public final void a() {
        WeakReference weakReference;
        h6 h6Var;
        h6 h6Var2;
        WeakReference weakReference2;
        k6 k6Var = this.f40244a;
        weakReference = k6Var.f40763b;
        if (weakReference != null) {
            h6Var = k6Var.f40762a;
            if (h6Var != null) {
                h6Var2 = k6Var.f40762a;
                weakReference2 = k6Var.f40763b;
                h6Var2.b((Activity) weakReference2.get());
            }
        }
    }

    @Override // com.shakebugs.shake.internal.j6
    public final boolean b(boolean z5, boolean z6, boolean z10) {
        WeakReference weakReference;
        WeakReference weakReference2;
        WeakReference weakReference3;
        h6 h6Var;
        WeakReference weakReference4;
        h6 h6Var2;
        k6 k6Var = this.f40244a;
        weakReference = k6Var.f40763b;
        if (weakReference == null) {
            return false;
        }
        weakReference2 = k6Var.f40763b;
        if (((Activity) weakReference2.get()).isFinishing()) {
            return false;
        }
        weakReference3 = k6Var.f40763b;
        k6Var.f40762a = new h6((Context) weakReference3.get(), z5, z6, z10);
        h6Var = k6Var.f40762a;
        weakReference4 = k6Var.f40763b;
        h6Var.a((Activity) weakReference4.get());
        h6Var2 = k6Var.f40762a;
        return h6Var2.c();
    }

    @Override // com.shakebugs.shake.internal.j6
    public final void a(h6.h hVar) {
        h6 h6Var;
        h6 h6Var2;
        k6 k6Var = this.f40244a;
        h6Var = k6Var.f40762a;
        if (h6Var != null) {
            h6Var2 = k6Var.f40762a;
            h6Var2.a(hVar);
        }
    }

    @Override // com.shakebugs.shake.internal.j6
    public final void a(float f6, float f10) {
        WeakReference weakReference;
        WeakReference weakReference2;
        WeakReference weakReference3;
        k6 k6Var = this.f40244a;
        weakReference = k6Var.f40763b;
        if (weakReference != null) {
            weakReference2 = k6Var.f40763b;
            a6.a((Context) weakReference2.get(), "bubble_x_percent", f6);
            weakReference3 = k6Var.f40763b;
            a6.a((Context) weakReference3.get(), "bubble_y_percent", f10);
        }
    }

    @Override // com.shakebugs.shake.internal.j6
    public final boolean b() {
        WeakReference weakReference;
        h6 h6Var;
        h6 h6Var2;
        k6 k6Var = this.f40244a;
        weakReference = k6Var.f40763b;
        if (weakReference == null) {
            return false;
        }
        h6Var = k6Var.f40762a;
        if (h6Var == null) {
            return false;
        }
        h6Var2 = k6Var.f40762a;
        return h6Var2.c();
    }

    @Override // com.shakebugs.shake.internal.j6
    public final void a(boolean z5, boolean z6, boolean z10) {
        h6 h6Var;
        h6Var = this.f40244a.f40762a;
        h6Var.a(z5, z6, z10);
    }
}
