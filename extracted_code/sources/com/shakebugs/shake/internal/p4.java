package com.shakebugs.shake.internal;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class p4 extends AbstractC2777p0 {

    /* renamed from: e, reason: collision with root package name */
    private String f40965e;

    /* renamed from: f, reason: collision with root package name */
    private String f40966f;

    /* renamed from: g, reason: collision with root package name */
    private int f40967g;

    /* renamed from: h, reason: collision with root package name */
    private float f40968h;

    /* renamed from: i, reason: collision with root package name */
    private final Function0 f40969i;

    public /* synthetic */ p4(String str, String str2, int i10, float f6, Function0 function0, int i11, String str3, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, i10, f6, function0, (i12 & 32) != 0 ? -1 : i11, (i12 & 64) != 0 ? "" : str3);
    }

    public final Function0 d() {
        return this.f40969i;
    }

    public final String e() {
        return this.f40966f;
    }

    public final int f() {
        return this.f40967g;
    }

    public final float g() {
        return this.f40968h;
    }

    public final String h() {
        return this.f40965e;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p4(String title, String statusCode, int i10, float f6, Function0 onPressed, int i11, String tag) {
        super(i11, 18, tag);
        Intrinsics.d(title, "title");
        Intrinsics.d(statusCode, "statusCode");
        Intrinsics.d(onPressed, "onPressed");
        Intrinsics.d(tag, "tag");
        this.f40965e = title;
        this.f40966f = statusCode;
        this.f40967g = i10;
        this.f40968h = f6;
        this.f40969i = onPressed;
    }
}
