package com.oppwa.mobile.connect.checkout.dialog;

import android.content.Context;
import android.text.style.URLSpan;
import android.view.View;

/* renamed from: com.oppwa.mobile.connect.checkout.dialog.j, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
class C2700j extends URLSpan {

    /* renamed from: a, reason: collision with root package name */
    Context f39187a;

    public C2700j(Context context, String str) {
        super(str);
        this.f39187a = context;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public void onClick(View view) {
        Utils.showCustomTabs(this.f39187a, getURL());
    }
}
