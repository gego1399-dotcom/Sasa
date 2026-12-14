package com.shakebugs.shake.internal;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.TextView;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.shakebugs.shake.R;
import com.shakebugs.shake.internal.shake.theme.ShakeThemeLoader;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class m5 extends AbstractC2781q0 {

    /* renamed from: b, reason: collision with root package name */
    public l5 f40844b;

    /* renamed from: c, reason: collision with root package name */
    private View f40845c;

    /* renamed from: d, reason: collision with root package name */
    private TextView f40846d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m5(View itemView) {
        super(itemView);
        Intrinsics.d(itemView, "itemView");
        this.f40845c = itemView.findViewById(R.id.shake_sdk_option_bg);
        this.f40846d = (TextView) itemView.findViewById(R.id.shake_sdk_option_text);
        itemView.setClipToOutline(true);
        AbstractC2800v1.a(itemView, new D(8, this));
        View view = this.f40845c;
        if (view == null) {
            return;
        }
        view.setBackground(c());
    }

    private final Drawable c() {
        int a2 = (int) ua.a(this.itemView.getContext(), 2.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        ShakeThemeLoader b7 = b();
        gradientDrawable.setStroke(a2, b7 != null ? b7.getOutlineColor() : 0);
        ShakeThemeLoader b8 = b();
        gradientDrawable.setCornerRadius(b8 != null ? b8.getBorderRadius() : BitmapDescriptorFactory.HUE_RED);
        return gradientDrawable;
    }

    public final void a(l5 l5Var) {
        Intrinsics.d(l5Var, "<set-?>");
        this.f40844b = l5Var;
    }

    public final l5 d() {
        l5 l5Var = this.f40844b;
        if (l5Var != null) {
            return l5Var;
        }
        Intrinsics.k("component");
        throw null;
    }

    @Override // com.shakebugs.shake.internal.AbstractC2781q0
    public void a() {
        TextView textView = this.f40846d;
        if (textView == null) {
            return;
        }
        textView.setText(this.itemView.getContext().getText(d().e()));
    }
}
