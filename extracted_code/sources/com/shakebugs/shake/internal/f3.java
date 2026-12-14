package com.shakebugs.shake.internal;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.InputFilter;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.shakebugs.shake.R;
import com.shakebugs.shake.internal.shake.theme.ShakeThemeLoader;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes4.dex */
public final class f3 extends AbstractC2781q0 {

    /* renamed from: b, reason: collision with root package name */
    public e3 f40499b;

    /* renamed from: c, reason: collision with root package name */
    private LinearLayout f40500c;

    /* renamed from: d, reason: collision with root package name */
    private TextView f40501d;

    /* renamed from: e, reason: collision with root package name */
    private EditText f40502e;

    /* renamed from: f, reason: collision with root package name */
    private ImageView f40503f;

    /* renamed from: g, reason: collision with root package name */
    private Drawable f40504g;

    /* renamed from: h, reason: collision with root package name */
    private Drawable f40505h;

    /* renamed from: i, reason: collision with root package name */
    private Drawable f40506i;

    public static final class a extends AbstractC2793t1 {
        public a() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s6, int i10, int i11, int i12) {
            Intrinsics.d(s6, "s");
            Function1 l10 = f3.this.e().l();
            if (l10 != null) {
                l10.invoke(s6.toString());
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f3(View itemView) {
        super(itemView);
        Intrinsics.d(itemView, "itemView");
        View findViewById = itemView.findViewById(R.id.shake_sdk_input_root);
        Intrinsics.c(findViewById, "itemView.findViewById(R.id.shake_sdk_input_root)");
        this.f40500c = (LinearLayout) findViewById;
        View findViewById2 = itemView.findViewById(R.id.shake_sdk_input_title);
        Intrinsics.c(findViewById2, "itemView.findViewById(R.id.shake_sdk_input_title)");
        this.f40501d = (TextView) findViewById2;
        View findViewById3 = itemView.findViewById(R.id.shake_sdk_input_edit_text);
        Intrinsics.c(findViewById3, "itemView.findViewById(R.…hake_sdk_input_edit_text)");
        this.f40502e = (EditText) findViewById3;
        View findViewById4 = itemView.findViewById(R.id.shake_sdk_input_required_dot);
        Intrinsics.c(findViewById4, "itemView.findViewById(R.…e_sdk_input_required_dot)");
        this.f40503f = (ImageView) findViewById4;
        ShakeThemeLoader b7 = b();
        this.f40504g = a(b7 != null ? b7.getSecondaryBackgroundColor() : 0);
        ShakeThemeLoader b8 = b();
        this.f40505h = a(b8 != null ? b8.getOutlineColor() : 0);
        this.f40506i = a(itemView.getContext().getColor(R.color.shake_sdk_error_color));
        LinearLayout linearLayout = this.f40500c;
        ShakeThemeLoader b10 = b();
        linearLayout.setElevation(b10 != null ? b10.getElevation() : BitmapDescriptorFactory.HUE_RED);
        this.f40502e.addTextChangedListener(new a());
        this.f40502e.setOnFocusChangeListener(new Wc.a(2, this));
    }

    private final void d() {
        this.f40500c.setBackground(this.f40504g);
    }

    private final void f() {
        this.f40500c.setBackground(this.f40504g);
    }

    private final boolean g() {
        String obj = this.f40502e.getText().toString();
        Function1 p10 = e().p();
        return p10 == null || ((Boolean) p10.invoke(obj)).booleanValue() || StringsKt.G1(obj);
    }

    private final void h() {
        this.f40500c.setBackground(this.f40505h);
    }

    private final void i() {
        this.f40500c.setBackground(this.f40506i);
    }

    public final void a(e3 e3Var) {
        Intrinsics.d(e3Var, "<set-?>");
        this.f40499b = e3Var;
    }

    public final e3 e() {
        e3 e3Var = this.f40499b;
        if (e3Var != null) {
            return e3Var;
        }
        Intrinsics.k("component");
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(f3 this$0, View view, boolean z5) {
        Intrinsics.d(this$0, "this$0");
        if (!this$0.g()) {
            Function1 o3 = this$0.e().o();
            if (o3 != null) {
                o3.invoke(Boolean.FALSE);
            }
            this$0.i();
            return;
        }
        Function1 o10 = this$0.e().o();
        if (o10 != null) {
            o10.invoke(Boolean.TRUE);
        }
        this$0.f();
        if (z5) {
            this$0.h();
        } else {
            this$0.d();
        }
    }

    private final void c() {
        if (g()) {
            Function1 o3 = e().o();
            if (o3 != null) {
                o3.invoke(Boolean.TRUE);
            }
            f();
            return;
        }
        Function1 o10 = e().o();
        if (o10 != null) {
            o10.invoke(Boolean.FALSE);
        }
        i();
    }

    @Override // com.shakebugs.shake.internal.AbstractC2781q0
    public void a() {
        TextView textView = this.f40501d;
        CharSequence m = e().m();
        if (m == null) {
            Integer n = e().n();
            if (n != null) {
                m = this.itemView.getContext().getText(n.intValue());
            } else {
                m = null;
            }
            if (m == null) {
                m = "";
            }
        }
        textView.setText(m);
        Integer i10 = e().i();
        if (i10 != null) {
            this.f40502e.setMinLines(i10.intValue());
        }
        Integer h6 = e().h();
        if (h6 != null) {
            this.f40502e.setMaxLines(h6.intValue());
        }
        Integer g8 = e().g();
        if (g8 != null) {
            this.f40502e.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(g8.intValue())});
        }
        this.f40502e.setInputType(e().e());
        this.f40502e.setEnabled(e().d());
        this.f40502e.setText(e().k());
        if (e().j()) {
            this.f40503f.setVisibility(0);
        } else {
            this.f40503f.setVisibility(8);
        }
        c();
    }

    private final Drawable a(int i10) {
        int a2 = (int) ua.a(this.itemView.getContext(), 2.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        ShakeThemeLoader b7 = b();
        gradientDrawable.setColor(b7 != null ? b7.getSecondaryBackgroundColor() : 0);
        gradientDrawable.setStroke(a2, i10);
        ShakeThemeLoader b8 = b();
        gradientDrawable.setCornerRadius(b8 != null ? b8.getBorderRadius() : BitmapDescriptorFactory.HUE_RED);
        return gradientDrawable;
    }
}
