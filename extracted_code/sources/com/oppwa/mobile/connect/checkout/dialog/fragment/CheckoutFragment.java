package com.oppwa.mobile.connect.checkout.dialog.fragment;

import Ag.c;
import B4.a;
import androidx.fragment.app.I;
import java.util.Optional;

/* loaded from: classes4.dex */
public class CheckoutFragment<T extends B4.a> extends I {

    /* renamed from: a, reason: collision with root package name */
    protected T f39126a;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IllegalStateException a() {
        return new IllegalStateException("Missing binding.");
    }

    public T b() {
        return (T) Optional.ofNullable(this.f39126a).orElseThrow(new c(12));
    }
}
