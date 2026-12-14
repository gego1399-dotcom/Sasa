package com.shakebugs.shake.internal;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class l5 extends AbstractC2777p0 {

    /* renamed from: e, reason: collision with root package name */
    private final int f40804e;

    /* renamed from: f, reason: collision with root package name */
    private final Function0 f40805f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l5(int i10, Function0 onPressed, int i11, String tag) {
        super(i11, 6, tag);
        Intrinsics.d(onPressed, "onPressed");
        Intrinsics.d(tag, "tag");
        this.f40804e = i10;
        this.f40805f = onPressed;
    }

    public final Function0 d() {
        return this.f40805f;
    }

    public final int e() {
        return this.f40804e;
    }
}
