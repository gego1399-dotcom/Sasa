package com.shakebugs.shake.internal;

import android.view.View;
import android.widget.TextView;
import com.shakebugs.shake.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class d5 extends AbstractC2781q0 {

    /* renamed from: b, reason: collision with root package name */
    public e5 f40395b;

    /* renamed from: c, reason: collision with root package name */
    private final TextView f40396c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d5(View itemView) {
        super(itemView);
        Intrinsics.d(itemView, "itemView");
        View findViewById = itemView.findViewById(R.id.shake_sdk_notification_content);
        Intrinsics.c(findViewById, "itemView.findViewById(R.…sdk_notification_content)");
        this.f40396c = (TextView) findViewById;
    }

    public final void a(e5 e5Var) {
        Intrinsics.d(e5Var, "<set-?>");
        this.f40395b = e5Var;
    }

    public final e5 c() {
        e5 e5Var = this.f40395b;
        if (e5Var != null) {
            return e5Var;
        }
        Intrinsics.k("component");
        throw null;
    }

    @Override // com.shakebugs.shake.internal.AbstractC2781q0
    public void a() {
        View itemView = this.itemView;
        Intrinsics.c(itemView, "itemView");
        AbstractC2800v1.a(itemView, new D(2, this));
        this.f40396c.setText(c().e());
    }
}
