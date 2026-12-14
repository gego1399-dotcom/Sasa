package com.shakebugs.shake.internal;

import android.os.Bundle;
import android.view.View;
import com.shakebugs.shake.R;
import com.shakebugs.shake.internal.shake.theme.ShakeThemeLoader;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.shakebugs.shake.internal.u, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC2795u extends androidx.fragment.app.I {

    /* renamed from: a, reason: collision with root package name */
    private final ShakeThemeLoader f41218a;

    /* renamed from: b, reason: collision with root package name */
    private k4 f41219b;

    public /* synthetic */ AbstractC2795u(int i10, ShakeThemeLoader shakeThemeLoader, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, (i11 & 2) != 0 ? t7.P() : shakeThemeLoader);
    }

    private final void e() {
        View view = getView();
        View findViewById = view != null ? view.findViewById(R.id.shake_sdk_fragment_root) : null;
        if (findViewById != null) {
            ShakeThemeLoader shakeThemeLoader = this.f41218a;
            findViewById.setBackgroundColor(shakeThemeLoader != null ? shakeThemeLoader.getBackgroundColor() : 0);
        }
    }

    public final void a() {
        k4 k4Var = this.f41219b;
        if (k4Var != null) {
            k4Var.i();
        }
    }

    public final k4 b() {
        return this.f41219b;
    }

    public final ShakeThemeLoader c() {
        return this.f41218a;
    }

    public final void d() {
        k4 k4Var = this.f41219b;
        if (k4Var != null) {
            k4Var.e();
        }
    }

    @Override // androidx.fragment.app.I
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.d(view, "view");
        F1.f activity = getActivity();
        this.f41219b = activity instanceof k4 ? (k4) activity : null;
        super.onViewCreated(view, bundle);
        e();
    }

    public AbstractC2795u(int i10, ShakeThemeLoader shakeThemeLoader) {
        super(i10);
        this.f41218a = shakeThemeLoader;
    }
}
