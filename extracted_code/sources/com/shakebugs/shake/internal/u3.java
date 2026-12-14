package com.shakebugs.shake.internal;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class u3 extends AbstractC2791t {

    /* renamed from: c, reason: collision with root package name */
    private final Integer f41231c;

    /* renamed from: d, reason: collision with root package name */
    private final String f41232d;

    /* renamed from: e, reason: collision with root package name */
    private final List f41233e;

    /* renamed from: f, reason: collision with root package name */
    private Function1 f41234f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u3(Integer num, String str, List items) {
        super(null, 1, null);
        Intrinsics.d(items, "items");
        this.f41231c = num;
        this.f41232d = str;
        this.f41233e = items;
    }

    public final void a(Function1 function1) {
        this.f41234f = function1;
    }

    public final Function1 e() {
        return this.f41234f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0024, code lost:
    
        if (r1 == null) goto L6;
     */
    @Override // com.shakebugs.shake.internal.AbstractC2791t
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View a(android.view.LayoutInflater r4) {
        /*
            r3 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.Intrinsics.d(r4, r0)
            int r0 = com.shakebugs.shake.R.layout.shake_sdk_bottom_sheet_dialog_list
            r1 = 0
            android.view.View r4 = r4.inflate(r0, r1)
            int r0 = com.shakebugs.shake.R.id.shake_sdk_dialog_title
            android.view.View r0 = r4.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            java.lang.Integer r1 = r3.f41231c
            if (r1 == 0) goto L26
            int r1 = r1.intValue()
            android.content.Context r2 = r4.getContext()
            java.lang.String r1 = r2.getString(r1)
            if (r1 != 0) goto L2c
        L26:
            java.lang.String r1 = r3.f41232d
            if (r1 != 0) goto L2c
            java.lang.String r1 = ""
        L2c:
            r0.setText(r1)
            com.shakebugs.shake.internal.v3 r0 = new com.shakebugs.shake.internal.v3
            r0.<init>()
            com.shakebugs.shake.internal.D r1 = new com.shakebugs.shake.internal.D
            r2 = 12
            r1.<init>(r2, r3)
            r0.a(r1)
            java.util.List r1 = r3.f41233e
            r0.a(r1)
            int r1 = com.shakebugs.shake.R.id.shake_sdk_dialog_items
            android.view.View r1 = r4.findViewById(r1)
            androidx.recyclerview.widget.RecyclerView r1 = (androidx.recyclerview.widget.RecyclerView) r1
            androidx.recyclerview.widget.LinearLayoutManager r2 = new androidx.recyclerview.widget.LinearLayoutManager
            r4.getContext()
            r2.<init>()
            r1.setLayoutManager(r2)
            r1.setAdapter(r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shakebugs.shake.internal.u3.a(android.view.LayoutInflater):android.view.View");
    }
}
