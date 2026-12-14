package com.shakebugs.shake.internal;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class S extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f40213c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C2743g2 f40214d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ S(C2743g2 c2743g2, int i10) {
        super(1);
        this.f40213c = i10;
        this.f40214d = c2743g2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function1 function1;
        Function1 function12;
        switch (this.f40213c) {
            case 0:
                View it = (View) obj;
                Intrinsics.d(it, "it");
                C2743g2 c2743g2 = this.f40214d;
                function1 = c2743g2.f40537a;
                if (function1 != null) {
                    function1.invoke(Integer.valueOf(c2743g2.getAdapterPosition()));
                }
                break;
            default:
                View it2 = (View) obj;
                Intrinsics.d(it2, "it");
                C2743g2 c2743g22 = this.f40214d;
                function12 = c2743g22.f40538b;
                if (function12 != null) {
                    function12.invoke(Integer.valueOf(c2743g22.getAdapterPosition()));
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
