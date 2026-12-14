package com.shakebugs.shake.internal;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.shakebugs.shake.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class w2 extends AbstractC2781q0 {

    /* renamed from: b, reason: collision with root package name */
    public v2 f41368b;

    /* renamed from: c, reason: collision with root package name */
    private final TextView f41369c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w2(View itemView) {
        super(itemView);
        Intrinsics.d(itemView, "itemView");
        View findViewById = itemView.findViewById(R.id.shake_sdk_text_heading);
        Intrinsics.c(findViewById, "itemView.findViewById(R.id.shake_sdk_text_heading)");
        this.f41369c = (TextView) findViewById;
    }

    public final void a(v2 v2Var) {
        Intrinsics.d(v2Var, "<set-?>");
        this.f41368b = v2Var;
    }

    public final v2 c() {
        v2 v2Var = this.f41368b;
        if (v2Var != null) {
            return v2Var;
        }
        Intrinsics.k("component");
        throw null;
    }

    @Override // com.shakebugs.shake.internal.AbstractC2781q0
    public void a() {
        String d7;
        TextView textView = this.f41369c;
        if (c().e() != null) {
            Context context = this.itemView.getContext();
            Integer e10 = c().e();
            Intrinsics.checkNotNull(e10);
            d7 = context.getString(e10.intValue());
        } else {
            d7 = c().d();
        }
        textView.setText(d7);
    }
}
