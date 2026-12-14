package com.shakebugs.shake.internal;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.material.card.MaterialCardView;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.shakebugs.shake.R;
import com.shakebugs.shake.internal.shake.theme.ShakeThemeLoader;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.shakebugs.shake.internal.d0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C2729d0 extends AbstractC2781q0 {

    /* renamed from: b, reason: collision with root package name */
    public C2721b0 f40383b;

    /* renamed from: c, reason: collision with root package name */
    private final MaterialCardView f40384c;

    /* renamed from: d, reason: collision with root package name */
    private final TextView f40385d;

    /* renamed from: e, reason: collision with root package name */
    private final TextView f40386e;

    /* renamed from: f, reason: collision with root package name */
    private final TextView f40387f;

    /* renamed from: g, reason: collision with root package name */
    private final TextView f40388g;

    /* renamed from: h, reason: collision with root package name */
    private final ImageView f40389h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2729d0(View itemView) {
        super(itemView);
        Intrinsics.d(itemView, "itemView");
        View findViewById = itemView.findViewById(R.id.shake_sdk_chat_bubble_sender_bg);
        Intrinsics.c(findViewById, "itemView.findViewById(R.…dk_chat_bubble_sender_bg)");
        MaterialCardView materialCardView = (MaterialCardView) findViewById;
        this.f40384c = materialCardView;
        View findViewById2 = itemView.findViewById(R.id.shake_sdk_chat_bubble_sender_text);
        Intrinsics.c(findViewById2, "itemView.findViewById(R.…_chat_bubble_sender_text)");
        this.f40385d = (TextView) findViewById2;
        View findViewById3 = itemView.findViewById(R.id.shake_sdk_chat_bubble_sender_time);
        Intrinsics.c(findViewById3, "itemView.findViewById(R.…_chat_bubble_sender_time)");
        this.f40386e = (TextView) findViewById3;
        View findViewById4 = itemView.findViewById(R.id.shake_sdk_chat_bubble_sender_status);
        Intrinsics.c(findViewById4, "itemView.findViewById(R.…hat_bubble_sender_status)");
        this.f40387f = (TextView) findViewById4;
        View findViewById5 = itemView.findViewById(R.id.shake_sdk_chat_bubble_sender_error);
        Intrinsics.c(findViewById5, "itemView.findViewById(R.…chat_bubble_sender_error)");
        this.f40388g = (TextView) findViewById5;
        View findViewById6 = itemView.findViewById(R.id.shake_sdk_chat_bubble_sender_error_icon);
        Intrinsics.c(findViewById6, "itemView.findViewById(R.…bubble_sender_error_icon)");
        this.f40389h = (ImageView) findViewById6;
        ShakeThemeLoader b7 = b();
        materialCardView.setCardBackgroundColor(b7 != null ? b7.getAccentColor() : 0);
    }

    public final void a(C2721b0 c2721b0) {
        Intrinsics.d(c2721b0, "<set-?>");
        this.f40383b = c2721b0;
    }

    public final C2721b0 c() {
        C2721b0 c2721b0 = this.f40383b;
        if (c2721b0 != null) {
            return c2721b0;
        }
        Intrinsics.k("component");
        throw null;
    }

    @Override // com.shakebugs.shake.internal.AbstractC2781q0
    public void a() {
        View itemView = this.itemView;
        Intrinsics.c(itemView, "itemView");
        AbstractC2800v1.a(itemView, new D(1, this));
        this.f40385d.setText(c().j());
        Integer i10 = c().i();
        if (i10 != null) {
            this.f40387f.setText(this.itemView.getContext().getString(i10.intValue()));
        }
        this.f40386e.setText(C2762l1.b(c().k()));
        if (c().i() != null) {
            this.f40386e.setVisibility(8);
            this.f40387f.setVisibility(0);
            this.f40388g.setVisibility(8);
            this.f40389h.setVisibility(8);
        } else if (c().g()) {
            this.f40386e.setVisibility(8);
            this.f40387f.setVisibility(8);
            this.f40388g.setVisibility(0);
            this.f40389h.setVisibility(0);
        } else if (c().h()) {
            this.f40386e.setVisibility(0);
            this.f40387f.setVisibility(8);
            this.f40388g.setVisibility(8);
            this.f40389h.setVisibility(8);
        } else {
            this.f40386e.setVisibility(8);
            this.f40387f.setVisibility(8);
            this.f40388g.setVisibility(8);
            this.f40389h.setVisibility(8);
        }
        ShakeThemeLoader b7 = b();
        float borderRadius = b7 != null ? b7.getBorderRadius() : 0.0f;
        if (c().f()) {
            MaterialCardView materialCardView = this.f40384c;
            Dl.c e10 = materialCardView.getShapeAppearanceModel().e();
            e10.f3583a = Zl.b.p(0);
            e10.f3587e = new Tc.a(borderRadius);
            e10.f3584b = Zl.b.p(0);
            e10.f3588f = new Tc.a(borderRadius);
            e10.f3585c = Zl.b.p(0);
            e10.f3589g = new Tc.a(BitmapDescriptorFactory.HUE_RED);
            e10.f3586d = Zl.b.p(0);
            e10.f3590h = new Tc.a(borderRadius);
            materialCardView.setShapeAppearanceModel(e10.a());
            return;
        }
        MaterialCardView materialCardView2 = this.f40384c;
        Dl.c e11 = materialCardView2.getShapeAppearanceModel().e();
        e11.f3583a = Zl.b.p(0);
        e11.f3587e = new Tc.a(borderRadius);
        e11.f3584b = Zl.b.p(0);
        e11.f3588f = new Tc.a(BitmapDescriptorFactory.HUE_RED);
        e11.f3585c = Zl.b.p(0);
        e11.f3589g = new Tc.a(BitmapDescriptorFactory.HUE_RED);
        e11.f3586d = Zl.b.p(0);
        e11.f3590h = new Tc.a(borderRadius);
        materialCardView2.setShapeAppearanceModel(e11.a());
    }
}
