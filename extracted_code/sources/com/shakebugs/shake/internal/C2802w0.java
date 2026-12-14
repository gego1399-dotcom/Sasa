package com.shakebugs.shake.internal;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.shakebugs.shake.internal.w0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C2802w0 extends AbstractC2777p0 {

    /* renamed from: e, reason: collision with root package name */
    private final String f41366e;

    /* renamed from: f, reason: collision with root package name */
    private final Function0 f41367f;

    public /* synthetic */ C2802w0(String str, Function0 function0, int i10, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, function0, (i11 & 4) != 0 ? -1 : i10, (i11 & 8) != 0 ? "" : str2);
    }

    public final String d() {
        return this.f41366e;
    }

    public final Function0 e() {
        return this.f41367f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2802w0(String list, Function0 onPressed, int i10, String tag) {
        super(i10, 22, tag);
        Intrinsics.d(list, "list");
        Intrinsics.d(onPressed, "onPressed");
        Intrinsics.d(tag, "tag");
        this.f41366e = list;
        this.f41367f = onPressed;
    }
}
