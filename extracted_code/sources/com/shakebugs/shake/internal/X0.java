package com.shakebugs.shake.internal;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class X0 extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f40255c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C2763l2 f40256d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ X0(C2763l2 c2763l2, int i10) {
        super(1);
        this.f40255c = i10;
        this.f40256d = c2763l2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function1 function1;
        Function1 function12;
        switch (this.f40255c) {
            case 0:
                View it = (View) obj;
                Intrinsics.d(it, "it");
                C2763l2 c2763l2 = this.f40256d;
                function1 = c2763l2.f40788a;
                if (function1 != null) {
                    function1.invoke(Integer.valueOf(c2763l2.getAdapterPosition()));
                }
                break;
            default:
                View it2 = (View) obj;
                Intrinsics.d(it2, "it");
                C2763l2 c2763l22 = this.f40256d;
                function12 = c2763l22.f40789b;
                if (function12 != null) {
                    function12.invoke(Integer.valueOf(c2763l22.getAdapterPosition()));
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
