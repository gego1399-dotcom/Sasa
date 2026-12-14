package com.shakebugs.shake.internal;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes4.dex */
public final class pa extends AbstractC2777p0 {

    /* renamed from: e, reason: collision with root package name */
    private Integer f40987e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f40988f;

    public /* synthetic */ pa(Integer num, boolean z5, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : num, (i11 & 2) != 0 ? false : z5, (i11 & 4) != 0 ? -1 : i10);
    }

    public final Integer d() {
        return this.f40987e;
    }

    public final boolean e() {
        return this.f40988f;
    }

    public pa(Integer num, boolean z5, int i10) {
        super(i10, 5, "");
        this.f40987e = num;
        this.f40988f = z5;
    }
}
