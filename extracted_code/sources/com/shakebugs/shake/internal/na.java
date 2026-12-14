package com.shakebugs.shake.internal;

import android.view.View;
import android.widget.TextView;
import com.shakebugs.shake.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class na extends AbstractC2781q0 {

    /* renamed from: b, reason: collision with root package name */
    public ma f40879b;

    /* renamed from: c, reason: collision with root package name */
    private final TextView f40880c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public na(View itemView) {
        super(itemView);
        Intrinsics.d(itemView, "itemView");
        View findViewById = itemView.findViewById(R.id.shake_sdk_user_view_content);
        Intrinsics.c(findViewById, "itemView.findViewById(R.…ke_sdk_user_view_content)");
        this.f40880c = (TextView) findViewById;
    }

    public final void a(ma maVar) {
        Intrinsics.d(maVar, "<set-?>");
        this.f40879b = maVar;
    }

    public final ma c() {
        ma maVar = this.f40879b;
        if (maVar != null) {
            return maVar;
        }
        Intrinsics.k("component");
        throw null;
    }

    @Override // com.shakebugs.shake.internal.AbstractC2781q0
    public void a() {
        View itemView = this.itemView;
        Intrinsics.c(itemView, "itemView");
        AbstractC2800v1.a(itemView, new D(9, this));
        this.f40880c.setText(c().e());
    }
}
