package com.shakebugs.shake.internal;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class a9 extends AbstractC2777p0 {

    /* renamed from: e, reason: collision with root package name */
    private String f40309e;

    /* renamed from: f, reason: collision with root package name */
    private final Function0 f40310f;

    public /* synthetic */ a9(String str, Function0 function0, int i10, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, function0, (i11 & 4) != 0 ? -1 : i10, (i11 & 8) != 0 ? "" : str2);
    }

    public final Function0 d() {
        return this.f40310f;
    }

    public final String e() {
        return this.f40309e;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a9(String title, Function0 onPressed, int i10, String tag) {
        super(i10, 19, tag);
        Intrinsics.d(title, "title");
        Intrinsics.d(onPressed, "onPressed");
        Intrinsics.d(tag, "tag");
        this.f40309e = title;
        this.f40310f = onPressed;
    }
}
