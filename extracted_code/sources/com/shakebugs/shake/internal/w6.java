package com.shakebugs.shake.internal;

import android.os.SystemClock;
import android.view.View;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class w6 implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    private int f41375a;

    /* renamed from: b, reason: collision with root package name */
    private final Function1 f41376b;

    /* renamed from: c, reason: collision with root package name */
    private long f41377c;

    public w6(int i10, Function1 onSafeCLick) {
        Intrinsics.d(onSafeCLick, "onSafeCLick");
        this.f41375a = i10;
        this.f41376b = onSafeCLick;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        Intrinsics.d(v10, "v");
        if (SystemClock.elapsedRealtime() - this.f41377c < this.f41375a) {
            return;
        }
        this.f41377c = SystemClock.elapsedRealtime();
        this.f41376b.invoke(v10);
    }

    public /* synthetic */ w6(int i10, Function1 function1, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 1000 : i10, function1);
    }
}
