package com.shakebugs.shake.internal;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.shakebugs.shake.R;
import com.shakebugs.shake.internal.shake.theme.ShakeThemeLoader;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class s5 extends AbstractC2781q0 {

    /* renamed from: b, reason: collision with root package name */
    public p5 f41086b;

    /* renamed from: c, reason: collision with root package name */
    private final RecyclerView f41087c;

    /* renamed from: d, reason: collision with root package name */
    private final LinearLayoutManager f41088d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s5(View itemView) {
        super(itemView);
        Intrinsics.d(itemView, "itemView");
        RecyclerView recyclerView = (RecyclerView) itemView.findViewById(R.id.shake_sdk_panel_recycler);
        this.f41087c = recyclerView;
        itemView.getContext();
        this.f41088d = new LinearLayoutManager();
        if (recyclerView != null) {
            ShakeThemeLoader b7 = b();
            recyclerView.setElevation(b7 != null ? b7.getElevation() : BitmapDescriptorFactory.HUE_RED);
        }
        if (recyclerView == null) {
            return;
        }
        recyclerView.setBackground(c());
    }

    private final Drawable c() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        ShakeThemeLoader b7 = b();
        gradientDrawable.setColor(b7 != null ? b7.getSecondaryBackgroundColor() : 0);
        ShakeThemeLoader b8 = b();
        gradientDrawable.setCornerRadius(b8 != null ? b8.getBorderRadius() : BitmapDescriptorFactory.HUE_RED);
        return gradientDrawable;
    }

    public final void a(p5 p5Var) {
        Intrinsics.d(p5Var, "<set-?>");
        this.f41086b = p5Var;
    }

    public final p5 d() {
        p5 p5Var = this.f41086b;
        if (p5Var != null) {
            return p5Var;
        }
        Intrinsics.k("component");
        throw null;
    }

    @Override // com.shakebugs.shake.internal.AbstractC2781q0
    public void a() {
        o5 o5Var = new o5();
        o5Var.a(d().d());
        this.f41087c.setLayoutManager(this.f41088d);
        this.f41087c.setAdapter(o5Var);
        this.f41087c.setNestedScrollingEnabled(false);
        this.f41087c.setClipToOutline(true);
    }
}
