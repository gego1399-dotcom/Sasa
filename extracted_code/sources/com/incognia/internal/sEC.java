package com.incognia.internal;

import com.incognia.Callback;
import com.incognia.Incognia;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class sEC extends Lambda implements Function0 {

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ int f38071W;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Long f38072b;

    /* renamed from: f9, reason: collision with root package name */
    public final /* synthetic */ Callback f38073f9;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sEC(Long l10, int i10, Callback callback) {
        super(0);
        this.f38072b = l10;
        this.f38071W = i10;
        this.f38073f9 = callback;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Incognia.INSTANCE.runOnIncogniaThread(new ay(this.f38072b, this.f38071W, this.f38073f9));
        return Unit.INSTANCE;
    }
}
