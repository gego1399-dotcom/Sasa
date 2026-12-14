package com.shakebugs.shake.internal;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.shakebugs.shake.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ga extends AbstractC2781q0 {

    /* renamed from: b, reason: collision with root package name */
    public fa f40567b;

    /* renamed from: c, reason: collision with root package name */
    private final TextView f40568c;

    /* renamed from: d, reason: collision with root package name */
    private ImageView f40569d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ga(View itemView) {
        super(itemView);
        Intrinsics.d(itemView, "itemView");
        View findViewById = itemView.findViewById(R.id.shake_sdk_user_actions_content);
        Intrinsics.c(findViewById, "itemView.findViewById(R.…sdk_user_actions_content)");
        this.f40568c = (TextView) findViewById;
        View findViewById2 = itemView.findViewById(R.id.shake_sdk_user_actions_icon);
        Intrinsics.c(findViewById2, "itemView.findViewById(R.…ke_sdk_user_actions_icon)");
        this.f40569d = (ImageView) findViewById2;
    }

    public final void a(fa faVar) {
        Intrinsics.d(faVar, "<set-?>");
        this.f40567b = faVar;
    }

    public final fa c() {
        fa faVar = this.f40567b;
        if (faVar != null) {
            return faVar;
        }
        Intrinsics.k("component");
        throw null;
    }

    @Override // com.shakebugs.shake.internal.AbstractC2781q0
    public void a() {
        View itemView = this.itemView;
        Intrinsics.c(itemView, "itemView");
        AbstractC2800v1.a(itemView, new D(4, this));
        this.f40568c.setText(c().e());
        this.f40569d.setImageResource(c().d());
    }
}
