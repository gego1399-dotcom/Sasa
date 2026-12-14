package com.shakebugs.shake.internal;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class fa extends AbstractC2777p0 {

    /* renamed from: e, reason: collision with root package name */
    private String f40525e;

    /* renamed from: f, reason: collision with root package name */
    private final int f40526f;

    /* renamed from: g, reason: collision with root package name */
    private final Function0 f40527g;

    public /* synthetic */ fa(String str, int i10, Function0 function0, int i11, String str2, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i10, function0, (i12 & 8) != 0 ? -1 : i11, (i12 & 16) != 0 ? "" : str2);
    }

    public final int d() {
        return this.f40526f;
    }

    public final String e() {
        return this.f40525e;
    }

    public final Function0 f() {
        return this.f40527g;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fa(String message, int i10, Function0 onPressed, int i11, String tag) {
        super(i11, 17, tag);
        Intrinsics.d(message, "message");
        Intrinsics.d(onPressed, "onPressed");
        Intrinsics.d(tag, "tag");
        this.f40525e = message;
        this.f40526f = i10;
        this.f40527g = onPressed;
    }
}
