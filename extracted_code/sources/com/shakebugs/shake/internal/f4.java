package com.shakebugs.shake.internal;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class f4 extends AbstractC2777p0 {

    /* renamed from: e, reason: collision with root package name */
    private final int f40508e;

    /* renamed from: f, reason: collision with root package name */
    private final int f40509f;

    /* renamed from: g, reason: collision with root package name */
    private final Function0 f40510g;

    public /* synthetic */ f4(int i10, int i11, Function0 function0, int i12, String str, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, i11, function0, (i13 & 8) != 0 ? -1 : i12, (i13 & 16) != 0 ? "" : str);
    }

    public final int d() {
        return this.f40509f;
    }

    public final Function0 e() {
        return this.f40510g;
    }

    public final int f() {
        return this.f40508e;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f4(int i10, int i11, Function0 onPressed, int i12, String tag) {
        super(i12, 3, tag);
        Intrinsics.d(onPressed, "onPressed");
        Intrinsics.d(tag, "tag");
        this.f40508e = i10;
        this.f40509f = i11;
        this.f40510g = onPressed;
    }
}
