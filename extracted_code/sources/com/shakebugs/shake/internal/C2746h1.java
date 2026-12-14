package com.shakebugs.shake.internal;

import android.view.View;
import android.widget.TextView;
import com.shakebugs.shake.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.shakebugs.shake.internal.h1, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C2746h1 extends AbstractC2781q0 {

    /* renamed from: b, reason: collision with root package name */
    public C2742g1 f40577b;

    /* renamed from: c, reason: collision with root package name */
    private final TextView f40578c;

    /* renamed from: d, reason: collision with root package name */
    private final TextView f40579d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2746h1(View itemView) {
        super(itemView);
        Intrinsics.d(itemView, "itemView");
        View findViewById = itemView.findViewById(R.id.shake_sdk_custom_log_content);
        Intrinsics.c(findViewById, "itemView.findViewById(R.…e_sdk_custom_log_content)");
        this.f40578c = (TextView) findViewById;
        View findViewById2 = itemView.findViewById(R.id.shake_sdk_custom_log_warning);
        Intrinsics.c(findViewById2, "itemView.findViewById(R.…e_sdk_custom_log_warning)");
        this.f40579d = (TextView) findViewById2;
    }

    public final void a(C2742g1 c2742g1) {
        Intrinsics.d(c2742g1, "<set-?>");
        this.f40577b = c2742g1;
    }

    public final C2742g1 c() {
        C2742g1 c2742g1 = this.f40577b;
        if (c2742g1 != null) {
            return c2742g1;
        }
        Intrinsics.k("component");
        throw null;
    }

    @Override // com.shakebugs.shake.internal.AbstractC2781q0
    public void a() {
        View itemView = this.itemView;
        Intrinsics.c(itemView, "itemView");
        AbstractC2800v1.a(itemView, new D(5, this));
        this.f40578c.setText(c().e());
        this.f40579d.setText(c().d());
    }
}
