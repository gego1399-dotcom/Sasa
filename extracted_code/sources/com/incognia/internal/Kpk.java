package com.incognia.internal;

import com.incognia.RequestTokenWithStatus;
import java.util.concurrent.CountDownLatch;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* loaded from: classes4.dex */
public final class Kpk extends Lambda implements Function1 {

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f35813W;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f35814b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Kpk(Ref.ObjectRef objectRef, CountDownLatch countDownLatch) {
        super(1);
        this.f35814b = objectRef;
        this.f35813W = countDownLatch;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.f35814b.f50892a = (RequestTokenWithStatus) obj;
        this.f35813W.countDown();
        return Unit.INSTANCE;
    }
}
