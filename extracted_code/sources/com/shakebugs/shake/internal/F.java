package com.shakebugs.shake.internal;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import z0.C5364b;

/* loaded from: classes4.dex */
public final class F extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f40079c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f40080d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ F(int i10, Function0 function0) {
        super(1);
        this.f40079c = i10;
        this.f40080d = function0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f40079c) {
            case 0:
                View it = (View) obj;
                Intrinsics.d(it, "it");
                Function0 function0 = this.f40080d;
                if (function0 != null) {
                    function0.invoke();
                }
                break;
            case 1:
                this.f40080d.invoke();
                break;
            default:
                long j10 = ((C5364b) obj).f58658a;
                this.f40080d.invoke();
                break;
        }
        return Unit.INSTANCE;
    }
}
