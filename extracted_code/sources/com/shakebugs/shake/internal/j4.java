package com.shakebugs.shake.internal;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.material.button.MaterialButton;
import com.shakebugs.shake.R;
import com.shakebugs.shake.internal.view.ShakeLogoView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class j4 extends AbstractC2791t {

    /* renamed from: c, reason: collision with root package name */
    private final String f40728c;

    /* renamed from: d, reason: collision with root package name */
    private final String f40729d;

    /* renamed from: e, reason: collision with root package name */
    private final String f40730e;

    /* renamed from: f, reason: collision with root package name */
    private final Function0 f40731f;

    /* renamed from: g, reason: collision with root package name */
    private final Integer f40732g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f40733h;

    public /* synthetic */ j4(String str, String str2, String str3, Function0 function0, Function0 function02, Integer num, boolean z5, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : function0, (i10 & 16) != 0 ? null : function02, (i10 & 32) != 0 ? null : num, (i10 & 64) != 0 ? false : z5);
    }

    public j4(String str, String str2, String str3, Function0 function0, Function0 function02, Integer num, boolean z5) {
        super(function02);
        this.f40728c = str;
        this.f40729d = str2;
        this.f40730e = str3;
        this.f40731f = function0;
        this.f40732g = num;
        this.f40733h = z5;
    }

    @Override // com.shakebugs.shake.internal.AbstractC2791t
    public View a(LayoutInflater inflater) {
        Intrinsics.d(inflater, "inflater");
        View inflate = inflater.inflate(R.layout.shake_sdk_bottom_sheet_dialog_message, (ViewGroup) null);
        View findViewById = inflate.findViewById(R.id.shake_sdk_dialog_image);
        Intrinsics.c(findViewById, "view.findViewById(R.id.shake_sdk_dialog_image)");
        ImageView imageView = (ImageView) findViewById;
        if (this.f40732g == null) {
            imageView.setVisibility(8);
        }
        Integer num = this.f40732g;
        if (num != null) {
            imageView.setImageResource(num.intValue());
        }
        View findViewById2 = inflate.findViewById(R.id.shake_sdk_dialog_title);
        Intrinsics.c(findViewById2, "view.findViewById(R.id.shake_sdk_dialog_title)");
        TextView textView = (TextView) findViewById2;
        if (this.f40728c == null) {
            textView.setVisibility(8);
        }
        String str = this.f40728c;
        if (str != null) {
            textView.setText(str);
        }
        View findViewById3 = inflate.findViewById(R.id.shake_sdk_dialog_message);
        Intrinsics.c(findViewById3, "view.findViewById(R.id.shake_sdk_dialog_message)");
        TextView textView2 = (TextView) findViewById3;
        if (this.f40729d == null) {
            textView2.setVisibility(8);
        }
        String str2 = this.f40729d;
        if (str2 != null) {
            textView2.setText(str2);
        }
        View findViewById4 = inflate.findViewById(R.id.shake_sdk_dialog_button);
        Intrinsics.c(findViewById4, "view.findViewById(R.id.shake_sdk_dialog_button)");
        MaterialButton materialButton = (MaterialButton) findViewById4;
        if (this.f40730e == null) {
            materialButton.setVisibility(8);
        }
        String str3 = this.f40730e;
        if (str3 != null) {
            materialButton.setText(str3);
        }
        AbstractC2800v1.a(materialButton, new D(6, this));
        View findViewById5 = inflate.findViewById(R.id.shake_sdk_dialog_logo);
        Intrinsics.c(findViewById5, "view.findViewById(R.id.shake_sdk_dialog_logo)");
        ShakeLogoView shakeLogoView = (ShakeLogoView) findViewById5;
        if (!this.f40733h) {
            shakeLogoView.setVisibility(8);
        }
        return inflate;
    }
}
