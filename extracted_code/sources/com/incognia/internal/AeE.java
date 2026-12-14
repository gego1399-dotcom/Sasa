package com.incognia.internal;

import com.incognia.Callback;
import com.incognia.Incognia;
import com.incognia.RequestTokenWithStatus;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class AeE extends Lambda implements Function1 {

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ int f35159W;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f35160b;

    /* renamed from: f9, reason: collision with root package name */
    public final /* synthetic */ Callback f35161f9;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AeE(int i10, int i11, Callback callback) {
        super(1);
        this.f35160b = i10;
        this.f35159W = i11;
        this.f35161f9 = callback;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        pl2 pl2Var = mXi.f37696b;
        mXi.f9(this.f35160b);
        Incognia.INSTANCE.runOnMainThread(new sL(this.f35159W, this.f35161f9, (RequestTokenWithStatus) obj));
        return Unit.INSTANCE;
    }
}
