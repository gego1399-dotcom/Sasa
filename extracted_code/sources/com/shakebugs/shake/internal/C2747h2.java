package com.shakebugs.shake.internal;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.shakebugs.shake.internal.h2, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public class C2747h2 {

    /* renamed from: a, reason: collision with root package name */
    private final String f40580a;

    /* renamed from: b, reason: collision with root package name */
    private final int f40581b;

    public C2747h2(String id2, int i10) {
        Intrinsics.d(id2, "id");
        this.f40580a = id2;
        this.f40581b = i10;
    }

    public final String a() {
        return this.f40580a;
    }

    public final int b() {
        return this.f40581b;
    }

    public /* synthetic */ C2747h2(String str, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? -1 : i10);
    }
}
