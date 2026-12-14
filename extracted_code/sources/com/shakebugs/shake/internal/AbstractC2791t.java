package com.shakebugs.shake.internal;

import android.content.Context;
import android.content.DialogInterface;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.card.MaterialCardView;
import com.shakebugs.shake.R;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.shakebugs.shake.internal.t, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC2791t {

    /* renamed from: a, reason: collision with root package name */
    private Function0 f41111a;

    /* renamed from: b, reason: collision with root package name */
    private Dc.m f41112b;

    public AbstractC2791t(Function0 function0) {
        this.f41111a = function0;
    }

    public abstract View a(LayoutInflater layoutInflater);

    public final AbstractC2791t a(Context context) {
        if (this.f41112b == null && context != null) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, R.style.shake_sdk_AppTheme);
            LayoutInflater inflater = LayoutInflater.from(contextThemeWrapper);
            int i10 = R.layout.shake_sdk_bottom_sheet_dialog;
            Intrinsics.c(inflater, "inflater");
            View a2 = a(inflater);
            View inflate = inflater.inflate(i10, (ViewGroup) null);
            Intrinsics.b(inflate, "null cannot be cast to non-null type com.google.android.material.card.MaterialCardView");
            MaterialCardView materialCardView = (MaterialCardView) inflate;
            materialCardView.addView(a2);
            Dc.m mVar = new Dc.m(contextThemeWrapper, R.style.shake_sdk_BottomSheetDialog);
            mVar.setContentView(materialCardView);
            mVar.setOnDismissListener(new com.oppwa.mobile.connect.core.nfc.ui.b(1, this));
            if (mVar.f3518g == null) {
                mVar.e();
            }
            mVar.f3518g.J(3);
            if (mVar.f3518g == null) {
                mVar.e();
            }
            mVar.f3518g.f31152J = true;
            this.f41112b = mVar;
        }
        return this;
    }

    public final void c() {
        Dc.m mVar = this.f41112b;
        if (mVar != null) {
            mVar.show();
        }
    }

    public final void d() {
        Dc.m mVar = this.f41112b;
        if (mVar != null) {
            this.f41111a = null;
            mVar.dismiss();
        }
    }

    public /* synthetic */ AbstractC2791t(Function0 function0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : function0);
    }

    public final boolean b() {
        Dc.m mVar = this.f41112b;
        if (mVar != null) {
            return mVar.isShowing();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(AbstractC2791t this$0, DialogInterface dialogInterface) {
        Intrinsics.d(this$0, "this$0");
        Function0 function0 = this$0.f41111a;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void a() {
        Dc.m mVar = this.f41112b;
        if (mVar != null) {
            mVar.dismiss();
        }
    }
}
