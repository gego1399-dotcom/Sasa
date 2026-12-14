package com.shakebugs.shake.internal;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.shakebugs.shake.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class q4 extends AbstractC2781q0 {

    /* renamed from: b, reason: collision with root package name */
    private final Context f40997b;

    /* renamed from: c, reason: collision with root package name */
    public p4 f40998c;

    /* renamed from: d, reason: collision with root package name */
    private final TextView f40999d;

    /* renamed from: e, reason: collision with root package name */
    private final TextView f41000e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q4(View itemView, Context context) {
        super(itemView);
        Intrinsics.d(itemView, "itemView");
        Intrinsics.d(context, "context");
        this.f40997b = context;
        View findViewById = itemView.findViewById(R.id.shake_sdk_network_traffic_content);
        Intrinsics.c(findViewById, "itemView.findViewById(R.…_network_traffic_content)");
        this.f40999d = (TextView) findViewById;
        View findViewById2 = itemView.findViewById(R.id.shake_sdk_network_traffic_status_code);
        Intrinsics.c(findViewById2, "itemView.findViewById(R.…work_traffic_status_code)");
        this.f41000e = (TextView) findViewById2;
    }

    public final void a(p4 p4Var) {
        Intrinsics.d(p4Var, "<set-?>");
        this.f40998c = p4Var;
    }

    public final p4 c() {
        p4 p4Var = this.f40998c;
        if (p4Var != null) {
            return p4Var;
        }
        Intrinsics.k("component");
        throw null;
    }

    @Override // com.shakebugs.shake.internal.AbstractC2781q0
    public void a() {
        View itemView = this.itemView;
        Intrinsics.c(itemView, "itemView");
        AbstractC2800v1.a(itemView, new D(10, this));
        this.f40999d.setText(c().h());
        this.f41000e.setText(c().e());
        this.f40999d.setTextColor(this.f40997b.getColor(c().f()));
        this.f41000e.setTextColor(this.f40997b.getColor(c().f()));
        this.f41000e.setTextSize(2, c().g());
    }
}
