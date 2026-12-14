package com.shakebugs.shake.internal;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.shakebugs.shake.internal.g1, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C2742g1 extends AbstractC2777p0 {

    /* renamed from: e, reason: collision with root package name */
    private final String f40534e;

    /* renamed from: f, reason: collision with root package name */
    private final String f40535f;

    /* renamed from: g, reason: collision with root package name */
    private final Function0 f40536g;

    public /* synthetic */ C2742g1(String str, String str2, Function0 function0, int i10, String str3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, function0, (i11 & 8) != 0 ? -1 : i10, (i11 & 16) != 0 ? "" : str3);
    }

    public final String d() {
        return this.f40535f;
    }

    public final String e() {
        return this.f40534e;
    }

    public final Function0 f() {
        return this.f40536g;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2742g1(String message, String logLevel, Function0 onPressed, int i10, String tag) {
        super(i10, 21, tag);
        Intrinsics.d(message, "message");
        Intrinsics.d(logLevel, "logLevel");
        Intrinsics.d(onPressed, "onPressed");
        Intrinsics.d(tag, "tag");
        this.f40534e = message;
        this.f40535f = logLevel;
        this.f40536g = onPressed;
    }
}
