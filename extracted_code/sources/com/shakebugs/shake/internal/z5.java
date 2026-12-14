package com.shakebugs.shake.internal;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.TextView;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.shakebugs.shake.R;
import com.shakebugs.shake.internal.shake.theme.ShakeThemeLoader;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class z5 extends AbstractC2781q0 {

    /* renamed from: b, reason: collision with root package name */
    public x5 f41504b;

    /* renamed from: c, reason: collision with root package name */
    private View f41505c;

    /* renamed from: d, reason: collision with root package name */
    private TextView f41506d;

    /* renamed from: e, reason: collision with root package name */
    private TextView f41507e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z5(View itemView) {
        super(itemView);
        Intrinsics.d(itemView, "itemView");
        this.f41505c = itemView.findViewById(R.id.shake_sdk_picker_root);
        this.f41506d = (TextView) itemView.findViewById(R.id.shake_sdk_picker_title);
        this.f41507e = (TextView) itemView.findViewById(R.id.shake_sdk_picker_value);
        itemView.setClipToOutline(true);
        View view = this.f41505c;
        if (view != null) {
            ShakeThemeLoader b7 = b();
            view.setElevation(b7 != null ? b7.getElevation() : BitmapDescriptorFactory.HUE_RED);
        }
        View view2 = this.f41505c;
        if (view2 == null) {
            return;
        }
        view2.setBackground(c());
    }

    private final Drawable c() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        ShakeThemeLoader b7 = b();
        gradientDrawable.setColor(b7 != null ? b7.getSecondaryBackgroundColor() : 0);
        ShakeThemeLoader b8 = b();
        gradientDrawable.setCornerRadius(b8 != null ? b8.getBorderRadius() : BitmapDescriptorFactory.HUE_RED);
        return gradientDrawable;
    }

    public final void a(x5 x5Var) {
        Intrinsics.d(x5Var, "<set-?>");
        this.f41504b = x5Var;
    }

    public final x5 d() {
        x5 x5Var = this.f41504b;
        if (x5Var != null) {
            return x5Var;
        }
        Intrinsics.k("component");
        throw null;
    }

    @Override // com.shakebugs.shake.internal.AbstractC2781q0
    public void a() {
        Integer f6;
        String g8;
        View itemView = this.itemView;
        Intrinsics.c(itemView, "itemView");
        AbstractC2800v1.a(itemView, new D(15, this));
        TextView textView = this.f41506d;
        String str = "";
        String str2 = null;
        if (textView != null) {
            String h6 = d().h();
            if (h6 == null) {
                Integer i10 = d().i();
                h6 = i10 != null ? this.itemView.getContext().getString(i10.intValue()) : null;
                if (h6 == null) {
                    h6 = "";
                }
            }
            textView.setText(h6);
        }
        y5 y5Var = (y5) CollectionsKt.P(d().g(), d().d());
        TextView textView2 = this.f41507e;
        if (textView2 == null) {
            return;
        }
        if (y5Var == null || (g8 = y5Var.g()) == null) {
            if (y5Var != null && (f6 = y5Var.f()) != null) {
                str2 = this.itemView.getContext().getString(f6.intValue());
            }
            if (str2 != null) {
                str = str2;
            }
        } else {
            str = g8;
        }
        textView2.setText(str);
    }
}
