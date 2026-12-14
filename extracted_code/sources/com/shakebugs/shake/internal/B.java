package com.shakebugs.shake.internal;

import android.app.Activity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class B extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f40040c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C2722b1 f40041d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f40042e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ B(C2722b1 c2722b1, Activity activity, int i10) {
        super(0);
        this.f40040c = i10;
        this.f40041d = c2722b1;
        this.f40042e = activity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        p3 p3Var;
        p3 p3Var2;
        switch (this.f40040c) {
            case 0:
                C2722b1 c2722b1 = this.f40041d;
                c2722b1.c();
                p3Var = c2722b1.f40327d;
                p3Var.c(this.f40042e);
                break;
            default:
                C2722b1 c2722b12 = this.f40041d;
                c2722b12.e();
                p3Var2 = c2722b12.f40327d;
                p3Var2.c(this.f40042e);
                break;
        }
        return Unit.INSTANCE;
    }
}
