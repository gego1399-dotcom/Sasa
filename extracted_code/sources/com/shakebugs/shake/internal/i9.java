package com.shakebugs.shake.internal;

import a5.C1125a;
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
public final class i9 extends AbstractC2781q0 {

    /* renamed from: b, reason: collision with root package name */
    public g9 f40682b;

    /* renamed from: c, reason: collision with root package name */
    private final TextView f40683c;

    /* renamed from: d, reason: collision with root package name */
    private final TextView f40684d;

    /* renamed from: e, reason: collision with root package name */
    private final TextView f40685e;

    /* renamed from: f, reason: collision with root package name */
    private final ImageView f40686f;

    /* renamed from: g, reason: collision with root package name */
    private final ImageView f40687g;

    /* renamed from: h, reason: collision with root package name */
    private final String f40688h;

    /* renamed from: i, reason: collision with root package name */
    private final String f40689i;

    /* renamed from: j, reason: collision with root package name */
    private Drawable f40690j;

    public static final class a implements j5.i {
        public a(i9 i9Var, i9 i9Var2) {
        }

        @Override // j5.i
        public void onCancel(j5.j jVar) {
        }

        @Override // j5.i
        public void onError(j5.j jVar, C3925e c3925e) {
            i9.this.f40686f.setScaleType(ImageView.ScaleType.CENTER);
        }

        @Override // j5.i
        public void onStart(j5.j jVar) {
            i9.this.f40686f.setScaleType(ImageView.ScaleType.CENTER);
        }

        @Override // j5.i
        public void onSuccess(j5.j jVar, j5.q qVar) {
            i9.this.f40686f.setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i9(View itemView) {
        super(itemView);
        Intrinsics.d(itemView, "itemView");
        this.f40683c = (TextView) itemView.findViewById(R.id.shake_sdk_ticket_title);
        this.f40684d = (TextView) itemView.findViewById(R.id.shake_sdk_ticket_subtitle);
        this.f40685e = (TextView) itemView.findViewById(R.id.shake_sdk_ticket_time);
        ImageView imageView = (ImageView) itemView.findViewById(R.id.shake_sdk_ticket_screenshot);
        this.f40686f = imageView;
        this.f40687g = (ImageView) itemView.findViewById(R.id.shake_sdk_unread_message_indicator);
        String string = itemView.getContext().getString(R.string.shake_sdk_interval_now);
        Intrinsics.c(string, "itemView.context.getStri…g.shake_sdk_interval_now)");
        this.f40688h = string;
        String string2 = itemView.getContext().getString(R.string.shake_sdk_home_no_description);
        Intrinsics.c(string2, "itemView.context.getStri…_sdk_home_no_description)");
        this.f40689i = string2;
        this.f40690j = itemView.getContext().getDrawable(R.drawable.shake_sdk_ic_placeholder_empty_screenshot);
        imageView.setBackground(c());
        imageView.setClipToOutline(true);
        C2773o0 c2773o0 = C2773o0.f40882a;
        ShakeThemeLoader b7 = b();
        int a2 = C2773o0.a(c2773o0, b7 != null ? b7.getSecondaryTextColor() : 0, 0, 2, null);
        Drawable drawable = this.f40690j;
        if (drawable != null) {
            drawable.setTint(a2);
        }
    }

    public final g9 d() {
        g9 g9Var = this.f40682b;
        if (g9Var != null) {
            return g9Var;
        }
        Intrinsics.k("component");
        throw null;
    }

    private final Drawable c() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        ShakeThemeLoader b7 = b();
        gradientDrawable.setCornerRadius(b7 != null ? b7.getBorderRadius() : BitmapDescriptorFactory.HUE_RED);
        return gradientDrawable;
    }

    public final void a(g9 g9Var) {
        Intrinsics.d(g9Var, "<set-?>");
        this.f40682b = g9Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(i9 this$0, View view) {
        Intrinsics.d(this$0, "this$0");
        this$0.d().e().invoke(this$0.d().h());
    }

    @Override // com.shakebugs.shake.internal.AbstractC2781q0
    public void a() {
        this.itemView.setOnClickListener(new Na.Q(14, this));
        TextView textView = this.f40683c;
        String j10 = d().j();
        if (j10.length() == 0) {
            j10 = this.f40689i;
        }
        textView.setText(j10);
        this.f40684d.setText(AbstractC2800v1.a(d().g()));
        this.f40685e.setText(Intrinsics.areEqual(d().i(), "Now") ? this.f40688h : d().i());
        if (d().f()) {
            this.f40687g.setVisibility(4);
        } else {
            this.f40687g.setVisibility(0);
        }
        ImageView screenshot = this.f40686f;
        Intrinsics.c(screenshot, "screenshot");
        String d7 = d().d();
        a5.g a2 = C1125a.a(screenshot.getContext());
        j5.h hVar = new j5.h(screenshot.getContext());
        hVar.f49854c = d7;
        hVar.f49855d = new C4142a(screenshot);
        hVar.f49867r = null;
        hVar.f49868s = null;
        hVar.f49869t = 0;
        hVar.m = this.f40690j;
        hVar.f49863l = 0;
        hVar.f49866q = this.f40690j;
        hVar.f49865p = 0;
        hVar.f49864o = this.f40690j;
        hVar.n = 0;
        hVar.f49856e = new a(this, this);
        a2.b(hVar.a());
    }
}
