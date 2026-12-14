package com.shakebugs.shake.internal;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.FrameLayout;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.shakebugs.shake.R;
import com.shakebugs.shake.internal.shake.theme.ShakeThemeLoader;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.shakebugs.shake.internal.d2, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C2731d2 extends androidx.recyclerview.widget.G0 {

    /* renamed from: a, reason: collision with root package name */
    private final ShakeThemeLoader f40391a;

    /* renamed from: b, reason: collision with root package name */
    private final FrameLayout f40392b;

    /* renamed from: c, reason: collision with root package name */
    private final FrameLayout f40393c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2731d2(View itemView) {
        super(itemView);
        Intrinsics.d(itemView, "itemView");
        ShakeThemeLoader P5 = t7.P();
        this.f40391a = P5;
        this.f40392b = (FrameLayout) itemView.findViewById(R.id.shake_sdk_button_attachment_root);
        FrameLayout frameLayout = (FrameLayout) itemView.findViewById(R.id.shake_sdk_button_add_file);
        this.f40393c = frameLayout;
        if (frameLayout != null) {
            frameLayout.setBackground(a());
        }
        if (frameLayout == null) {
            return;
        }
        frameLayout.setElevation(P5 != null ? P5.getElevation() : BitmapDescriptorFactory.HUE_RED);
    }

    public final void a(Function0 function0) {
        FrameLayout frameLayout = this.f40392b;
        if (frameLayout != null) {
            AbstractC2800v1.a(frameLayout, new F(0, function0));
        }
    }

    private final Drawable a() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        ShakeThemeLoader shakeThemeLoader = this.f40391a;
        gradientDrawable.setColor(shakeThemeLoader != null ? shakeThemeLoader.getSecondaryBackgroundColor() : 0);
        return gradientDrawable;
    }
}
