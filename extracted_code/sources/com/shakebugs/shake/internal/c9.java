package com.shakebugs.shake.internal;

import android.view.View;
import android.widget.TextView;
import com.shakebugs.shake.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class c9 extends AbstractC2781q0 {

    /* renamed from: b, reason: collision with root package name */
    public a9 f40376b;

    /* renamed from: c, reason: collision with root package name */
    private final TextView f40377c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c9(View itemView) {
        super(itemView);
        Intrinsics.d(itemView, "itemView");
        View findViewById = itemView.findViewById(R.id.shake_sdk_system_event_content);
        Intrinsics.c(findViewById, "itemView.findViewById(R.…sdk_system_event_content)");
        this.f40377c = (TextView) findViewById;
    }

    public final void a(a9 a9Var) {
        Intrinsics.d(a9Var, "<set-?>");
        this.f40376b = a9Var;
    }

    public final a9 c() {
        a9 a9Var = this.f40376b;
        if (a9Var != null) {
            return a9Var;
        }
        Intrinsics.k("component");
        throw null;
    }

    @Override // com.shakebugs.shake.internal.AbstractC2781q0
    public void a() {
        View itemView = this.itemView;
        Intrinsics.c(itemView, "itemView");
        AbstractC2800v1.a(itemView, new D(0, this));
        this.f40377c.setText(c().e());
    }
}
