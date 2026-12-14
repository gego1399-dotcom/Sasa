package com.incognia.internal;

import java.util.concurrent.CountDownLatch;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class Cj0 extends Lambda implements Function0 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f35261b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Cj0(CountDownLatch countDownLatch) {
        super(0);
        this.f35261b = countDownLatch;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f35261b.countDown();
        return Unit.INSTANCE;
    }
}
