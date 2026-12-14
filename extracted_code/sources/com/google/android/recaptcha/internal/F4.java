package com.google.android.recaptcha.internal;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.chromium.net.UrlRequest;

/* loaded from: classes3.dex */
public final class F4 implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ UrlRequest f31658a;

    public F4(UrlRequest urlRequest) {
        this.f31658a = urlRequest;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        this.f31658a.cancel();
        return Unit.INSTANCE;
    }
}
