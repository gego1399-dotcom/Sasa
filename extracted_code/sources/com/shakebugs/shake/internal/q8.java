package com.shakebugs.shake.internal;

import A.C0038g;
import androidx.lifecycle.InterfaceC1349x;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class q8 extends androidx.lifecycle.J {

    /* renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f41013a = new AtomicBoolean(false);

    @Override // androidx.lifecycle.G
    public void observe(InterfaceC1349x owner, androidx.lifecycle.K observer) {
        Intrinsics.d(owner, "owner");
        Intrinsics.d(observer, "observer");
        if (hasActiveObservers()) {
            d4.a("Multiple observers registered but only one will be notified of changes.");
        }
        super.observe(owner, new I(24, new C0038g(20, this, observer)));
    }

    @Override // androidx.lifecycle.J, androidx.lifecycle.G
    public void setValue(Object obj) {
        this.f41013a.set(true);
        super.setValue(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(Function1 tmp0, Object obj) {
        Intrinsics.d(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }
}
