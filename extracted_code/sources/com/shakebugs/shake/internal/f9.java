package com.shakebugs.shake.internal;

import android.view.View;
import android.widget.TextView;
import com.shakebugs.shake.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class f9 extends AbstractC2781q0 {

    /* renamed from: b, reason: collision with root package name */
    public d9 f40523b;

    /* renamed from: c, reason: collision with root package name */
    private final TextView f40524c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f9(View itemView) {
        super(itemView);
        Intrinsics.d(itemView, "itemView");
        View findViewById = itemView.findViewById(R.id.shake_sdk_text_view);
        Intrinsics.c(findViewById, "itemView.findViewById(R.id.shake_sdk_text_view)");
        this.f40524c = (TextView) findViewById;
    }

    public final void a(d9 d9Var) {
        Intrinsics.d(d9Var, "<set-?>");
        this.f40523b = d9Var;
    }

    public final d9 c() {
        d9 d9Var = this.f40523b;
        if (d9Var != null) {
            return d9Var;
        }
        Intrinsics.k("component");
        throw null;
    }

    @Override // com.shakebugs.shake.internal.AbstractC2781q0
    public void a() {
        TextView textView = this.f40524c;
        CharSequence d7 = c().d();
        if (d7 == null) {
            Integer e10 = c().e();
            if (e10 != null) {
                d7 = this.itemView.getContext().getText(e10.intValue());
            } else {
                d7 = null;
            }
            if (d7 == null) {
                d7 = "";
            }
        }
        textView.setText(d7);
    }
}
