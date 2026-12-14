package com.shakebugs.shake.internal;

import android.view.View;
import android.widget.TextView;
import com.shakebugs.shake.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.shakebugs.shake.internal.x0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C2805x0 extends AbstractC2781q0 {

    /* renamed from: b, reason: collision with root package name */
    public C2802w0 f41390b;

    /* renamed from: c, reason: collision with root package name */
    private final TextView f41391c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2805x0(View itemView) {
        super(itemView);
        Intrinsics.d(itemView, "itemView");
        View findViewById = itemView.findViewById(R.id.shake_sdk_console_log_content);
        Intrinsics.c(findViewById, "itemView.findViewById(R.…_sdk_console_log_content)");
        this.f41391c = (TextView) findViewById;
    }

    public final void a(C2802w0 c2802w0) {
        Intrinsics.d(c2802w0, "<set-?>");
        this.f41390b = c2802w0;
    }

    public final C2802w0 c() {
        C2802w0 c2802w0 = this.f41390b;
        if (c2802w0 != null) {
            return c2802w0;
        }
        Intrinsics.k("component");
        throw null;
    }

    @Override // com.shakebugs.shake.internal.AbstractC2781q0
    public void a() {
        View itemView = this.itemView;
        Intrinsics.c(itemView, "itemView");
        AbstractC2800v1.a(itemView, new D(13, this));
        this.f41391c.setText(c().d());
    }
}
