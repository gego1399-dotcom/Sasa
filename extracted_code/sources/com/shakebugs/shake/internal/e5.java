package com.shakebugs.shake.internal;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class e5 extends AbstractC2777p0 {

    /* renamed from: e, reason: collision with root package name */
    private String f40471e;

    /* renamed from: f, reason: collision with root package name */
    private final Function0 f40472f;

    public /* synthetic */ e5(String str, Function0 function0, int i10, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, function0, (i11 & 4) != 0 ? -1 : i10, (i11 & 8) != 0 ? "" : str2);
    }

    public final Function0 d() {
        return this.f40472f;
    }

    public final String e() {
        return this.f40471e;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e5(String title, Function0 onPressed, int i10, String tag) {
        super(i10, 20, tag);
        Intrinsics.d(title, "title");
        Intrinsics.d(onPressed, "onPressed");
        Intrinsics.d(tag, "tag");
        this.f40471e = title;
        this.f40472f = onPressed;
    }
}
