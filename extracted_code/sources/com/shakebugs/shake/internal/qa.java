package com.shakebugs.shake.internal;

import android.view.View;
import android.widget.TextView;
import com.shakebugs.shake.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class qa extends AbstractC2781q0 {

    /* renamed from: b, reason: collision with root package name */
    public pa f41014b;

    /* renamed from: c, reason: collision with root package name */
    private TextView f41015c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qa(View itemView) {
        super(itemView);
        Intrinsics.d(itemView, "itemView");
        View findViewById = itemView.findViewById(R.id.shake_sdk_input_error);
        Intrinsics.c(findViewById, "itemView.findViewById(R.id.shake_sdk_input_error)");
        this.f41015c = (TextView) findViewById;
        this.f41015c.setTextColor(itemView.getContext().getColor(R.color.shake_sdk_error_color));
    }

    public final void a(pa paVar) {
        Intrinsics.d(paVar, "<set-?>");
        this.f41014b = paVar;
    }

    public final pa c() {
        pa paVar = this.f41014b;
        if (paVar != null) {
            return paVar;
        }
        Intrinsics.k("component");
        throw null;
    }

    @Override // com.shakebugs.shake.internal.AbstractC2781q0
    public void a() {
        Integer d7 = c().d();
        if (d7 != null) {
            this.f41015c.setText(d7.intValue());
        }
        if (c().e()) {
            this.f41015c.setVisibility(0);
        } else {
            this.f41015c.setVisibility(8);
        }
    }
}
