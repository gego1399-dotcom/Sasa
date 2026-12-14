package com.shakebugs.shake.internal;

import android.view.View;
import android.widget.TextView;
import com.google.android.material.card.MaterialCardView;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.shakebugs.shake.R;
import com.shakebugs.shake.internal.shake.theme.ShakeThemeLoader;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.shakebugs.shake.internal.a0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C2717a0 extends AbstractC2781q0 {

    /* renamed from: b, reason: collision with root package name */
    public C2807y f40277b;

    /* renamed from: c, reason: collision with root package name */
    private final MaterialCardView f40278c;

    /* renamed from: d, reason: collision with root package name */
    private final TextView f40279d;

    /* renamed from: e, reason: collision with root package name */
    private final TextView f40280e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2717a0(View itemView) {
        super(itemView);
        Intrinsics.d(itemView, "itemView");
        View findViewById = itemView.findViewById(R.id.shake_sdk_chat_bubble_recipient_bg);
        Intrinsics.c(findViewById, "itemView.findViewById(R.…chat_bubble_recipient_bg)");
        MaterialCardView materialCardView = (MaterialCardView) findViewById;
        this.f40278c = materialCardView;
        View findViewById2 = itemView.findViewById(R.id.shake_sdk_chat_bubble_recipient_text);
        Intrinsics.c(findViewById2, "itemView.findViewById(R.…at_bubble_recipient_text)");
        this.f40279d = (TextView) findViewById2;
        View findViewById3 = itemView.findViewById(R.id.shake_sdk_chat_bubble_recipient_time);
        Intrinsics.c(findViewById3, "itemView.findViewById(R.…at_bubble_recipient_time)");
        this.f40280e = (TextView) findViewById3;
        ShakeThemeLoader b7 = b();
        materialCardView.setCardBackgroundColor(b7 != null ? b7.getSecondaryBackgroundColor() : 0);
    }

    public final void a(C2807y c2807y) {
        Intrinsics.d(c2807y, "<set-?>");
        this.f40277b = c2807y;
    }

    public final C2807y c() {
        C2807y c2807y = this.f40277b;
        if (c2807y != null) {
            return c2807y;
        }
        Intrinsics.k("component");
        throw null;
    }

    @Override // com.shakebugs.shake.internal.AbstractC2781q0
    public void a() {
        this.f40279d.setText(c().f());
        this.f40280e.setText(C2762l1.b(c().g()));
        if (c().e()) {
            this.f40280e.setVisibility(0);
        } else {
            this.f40280e.setVisibility(8);
        }
        ShakeThemeLoader b7 = b();
        float borderRadius = b7 != null ? b7.getBorderRadius() : 0.0f;
        if (c().d()) {
            MaterialCardView materialCardView = this.f40278c;
            Dl.c e10 = materialCardView.getShapeAppearanceModel().e();
            e10.f3583a = Zl.b.p(0);
            e10.f3587e = new Tc.a(borderRadius);
            e10.f3584b = Zl.b.p(0);
            e10.f3588f = new Tc.a(borderRadius);
            e10.f3585c = Zl.b.p(0);
            e10.f3589g = new Tc.a(borderRadius);
            e10.f3586d = Zl.b.p(0);
            e10.f3590h = new Tc.a(BitmapDescriptorFactory.HUE_RED);
            materialCardView.setShapeAppearanceModel(e10.a());
            return;
        }
        MaterialCardView materialCardView2 = this.f40278c;
        Dl.c e11 = materialCardView2.getShapeAppearanceModel().e();
        e11.f3583a = Zl.b.p(0);
        e11.f3587e = new Tc.a(BitmapDescriptorFactory.HUE_RED);
        e11.f3584b = Zl.b.p(0);
        e11.f3588f = new Tc.a(borderRadius);
        e11.f3585c = Zl.b.p(0);
        e11.f3589g = new Tc.a(borderRadius);
        e11.f3586d = Zl.b.p(0);
        e11.f3590h = new Tc.a(BitmapDescriptorFactory.HUE_RED);
        materialCardView2.setShapeAppearanceModel(e11.a());
    }
}
