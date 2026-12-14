package com.shakebugs.shake.internal;

import a5.C1125a;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.shakebugs.shake.R;
import com.shakebugs.shake.internal.shake.theme.ShakeThemeLoader;
import j5.C3925e;
import kotlin.jvm.internal.Intrinsics;
import l5.C4142a;

/* loaded from: classes4.dex */
public final class v5 extends AbstractC2781q0 {

    /* renamed from: b, reason: collision with root package name */
    public t5 f41273b;

    /* renamed from: c, reason: collision with root package name */
    private final TextView f41274c;

    /* renamed from: d, reason: collision with root package name */
    private final TextView f41275d;

    /* renamed from: e, reason: collision with root package name */
    private final TextView f41276e;

    /* renamed from: f, reason: collision with root package name */
    private final ImageView f41277f;

    /* renamed from: g, reason: collision with root package name */
    private final String f41278g;

    /* renamed from: h, reason: collision with root package name */
    private final String f41279h;

    /* renamed from: i, reason: collision with root package name */
    private final String f41280i;

    /* renamed from: j, reason: collision with root package name */
    private Drawable f41281j;

    public static final class a implements j5.i {
        public a(v5 v5Var, v5 v5Var2) {
        }

        @Override // j5.i
        public void onCancel(j5.j jVar) {
        }

        @Override // j5.i
        public void onError(j5.j jVar, C3925e c3925e) {
            v5.this.f41277f.setScaleType(ImageView.ScaleType.CENTER);
        }

        @Override // j5.i
        public void onStart(j5.j jVar) {
            v5.this.f41277f.setScaleType(ImageView.ScaleType.CENTER);
        }

        @Override // j5.i
        public void onSuccess(j5.j jVar, j5.q qVar) {
            v5.this.f41277f.setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v5(View itemView) {
        super(itemView);
        Intrinsics.d(itemView, "itemView");
        this.f41274c = (TextView) itemView.findViewById(R.id.shake_sdk_ticket_title);
        this.f41275d = (TextView) itemView.findViewById(R.id.shake_sdk_ticket_subtitle);
        this.f41276e = (TextView) itemView.findViewById(R.id.shake_sdk_ticket_time);
        ImageView imageView = (ImageView) itemView.findViewById(R.id.shake_sdk_ticket_screenshot);
        this.f41277f = imageView;
        String string = itemView.getContext().getString(R.string.shake_sdk_interval_now);
        Intrinsics.c(string, "itemView.context.getStri…g.shake_sdk_interval_now)");
        this.f41278g = string;
        String string2 = itemView.getContext().getString(R.string.shake_sdk_home_pending_upload);
        Intrinsics.c(string2, "itemView.context.getStri…_sdk_home_pending_upload)");
        this.f41279h = string2;
        String string3 = itemView.getContext().getString(R.string.shake_sdk_home_no_description);
        Intrinsics.c(string3, "itemView.context.getStri…_sdk_home_no_description)");
        this.f41280i = string3;
        this.f41281j = itemView.getContext().getDrawable(R.drawable.shake_sdk_ic_placeholder_empty_screenshot);
        imageView.setBackground(c());
        imageView.setClipToOutline(true);
        C2773o0 c2773o0 = C2773o0.f40882a;
        ShakeThemeLoader b7 = b();
        int a2 = C2773o0.a(c2773o0, b7 != null ? b7.getSecondaryTextColor() : 0, 0, 2, null);
        Drawable drawable = this.f41281j;
        if (drawable != null) {
            drawable.setTint(a2);
        }
    }

    private final Drawable c() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        ShakeThemeLoader b7 = b();
        gradientDrawable.setCornerRadius(b7 != null ? b7.getBorderRadius() : BitmapDescriptorFactory.HUE_RED);
        return gradientDrawable;
    }

    public final t5 d() {
        t5 t5Var = this.f41273b;
        if (t5Var != null) {
            return t5Var;
        }
        Intrinsics.k("component");
        throw null;
    }

    public final void a(t5 t5Var) {
        Intrinsics.d(t5Var, "<set-?>");
        this.f41273b = t5Var;
    }

    @Override // com.shakebugs.shake.internal.AbstractC2781q0
    public void a() {
        TextView textView = this.f41274c;
        String f6 = d().f();
        if (f6.length() == 0) {
            f6 = this.f41280i;
        }
        textView.setText(f6);
        this.f41275d.setText(this.f41279h);
        this.f41276e.setText(Intrinsics.areEqual(d().e(), "Now") ? this.f41278g : d().e());
        ImageView screenshot = this.f41277f;
        Intrinsics.c(screenshot, "screenshot");
        Bitmap a2 = C2723b2.a(d().d());
        a5.g a10 = C1125a.a(screenshot.getContext());
        j5.h hVar = new j5.h(screenshot.getContext());
        hVar.f49854c = a2;
        hVar.f49855d = new C4142a(screenshot);
        hVar.f49867r = null;
        hVar.f49868s = null;
        hVar.f49869t = 0;
        hVar.m = this.f41281j;
        hVar.f49863l = 0;
        hVar.f49866q = this.f41281j;
        hVar.f49865p = 0;
        hVar.f49864o = this.f41281j;
        hVar.n = 0;
        hVar.f49856e = new a(this, this);
        a10.b(hVar.a());
    }
}
