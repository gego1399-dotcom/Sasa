package com.incognia.internal;

import com.incognia.Callback;
import com.incognia.Incognia;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class Ncr extends Lambda implements Function0 {

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ int f36030W;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Long f36031b;

    /* renamed from: f9, reason: collision with root package name */
    public final /* synthetic */ Callback f36032f9;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ncr(Long l10, int i10, Callback callback) {
        super(0);
        this.f36031b = l10;
        this.f36030W = i10;
        this.f36032f9 = callback;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Incognia.INSTANCE.runOnIncogniaThread(new ok(this.f36031b, this.f36030W, this.f36032f9));
        return Unit.INSTANCE;
    }
}
