package com.shakebugs.shake.internal;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.shakebugs.shake.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class r5 extends androidx.recyclerview.widget.G0 {

    /* renamed from: a, reason: collision with root package name */
    private final ImageView f41024a;

    /* renamed from: b, reason: collision with root package name */
    private final TextView f41025b;

    /* renamed from: c, reason: collision with root package name */
    private final TextView f41026c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r5(View itemView) {
        super(itemView);
        Intrinsics.d(itemView, "itemView");
        this.f41024a = (ImageView) itemView.findViewById(R.id.shake_sdk_panel_button_image);
        this.f41025b = (TextView) itemView.findViewById(R.id.shake_sdk_panel_button_title);
        this.f41026c = (TextView) itemView.findViewById(R.id.shake_sdk_panel_button_subtitle);
    }

    public final void a(q5 item) {
        Intrinsics.d(item, "item");
        View itemView = this.itemView;
        Intrinsics.c(itemView, "itemView");
        AbstractC2800v1.a(itemView, new D(11, item));
        Integer b7 = item.b();
        if (b7 != null) {
            this.f41024a.setImageResource(b7.intValue());
        }
        Drawable a2 = item.a();
        if (a2 != null) {
            this.f41024a.setImageDrawable(a2);
        }
        CharSequence g8 = item.g();
        Object obj = "";
        Object obj2 = null;
        if (g8 == null) {
            Integer h6 = item.h();
            if (h6 != null) {
                g8 = this.itemView.getContext().getText(h6.intValue());
            } else {
                g8 = null;
            }
            if (g8 == null) {
                g8 = "";
            }
        }
        this.f41025b.setText(item.d() + ' ' + g8.toString());
        if (item.e() == null && item.f() == null) {
            this.f41026c.setVisibility(8);
        } else {
            this.f41026c.setVisibility(0);
        }
        Object e10 = item.e();
        if (e10 != null) {
            obj = e10;
        } else {
            Integer f6 = item.f();
            if (f6 != null) {
                obj2 = this.itemView.getContext().getText(f6.intValue());
            }
            if (obj2 != null) {
                obj = obj2;
            }
        }
        this.f41026c.setText(obj.toString());
    }
}
