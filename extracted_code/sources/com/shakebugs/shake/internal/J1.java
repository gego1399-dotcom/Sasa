package com.shakebugs.shake.internal;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class J1 extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f40117c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C2775o2 f40118d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ J1(C2775o2 c2775o2, int i10) {
        super(1);
        this.f40117c = i10;
        this.f40118d = c2775o2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function1 function1;
        Function1 function12;
        switch (this.f40117c) {
            case 0:
                View it = (View) obj;
                Intrinsics.d(it, "it");
                C2775o2 c2775o2 = this.f40118d;
                function1 = c2775o2.f40884a;
                if (function1 != null) {
                    function1.invoke(Integer.valueOf(c2775o2.getAdapterPosition()));
                }
                break;
            default:
                View it2 = (View) obj;
                Intrinsics.d(it2, "it");
                C2775o2 c2775o22 = this.f40118d;
                function12 = c2775o22.f40885b;
                if (function12 != null) {
                    function12.invoke(Integer.valueOf(c2775o22.getAdapterPosition()));
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
