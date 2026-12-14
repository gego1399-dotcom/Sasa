package com.shakebugs.shake.internal;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes4.dex */
public final class d9 extends AbstractC2777p0 {

    /* renamed from: e, reason: collision with root package name */
    private final Integer f40417e;

    /* renamed from: f, reason: collision with root package name */
    private String f40418f;

    public /* synthetic */ d9(Integer num, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : str);
    }

    public final String d() {
        return this.f40418f;
    }

    public final Integer e() {
        return this.f40417e;
    }

    public d9(Integer num, String str) {
        super(-1, 0, "");
        this.f40417e = num;
        this.f40418f = str;
    }
}
