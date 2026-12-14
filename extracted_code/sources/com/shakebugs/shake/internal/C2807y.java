package com.shakebugs.shake.internal;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.shakebugs.shake.internal.y, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C2807y extends AbstractC2777p0 {

    /* renamed from: e, reason: collision with root package name */
    private final String f41426e;

    /* renamed from: f, reason: collision with root package name */
    private final String f41427f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f41428g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f41429h;

    public /* synthetic */ C2807y(String str, String str2, boolean z5, boolean z6, int i10, String str3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? "" : str2, (i11 & 4) != 0 ? false : z5, (i11 & 8) != 0 ? false : z6, (i11 & 16) != 0 ? -1 : i10, (i11 & 32) != 0 ? "" : str3);
    }

    public final void a(boolean z5) {
        this.f41429h = z5;
    }

    public final void b(boolean z5) {
        this.f41428g = z5;
    }

    public final boolean d() {
        return this.f41429h;
    }

    public final boolean e() {
        return this.f41428g;
    }

    public final String f() {
        return this.f41426e;
    }

    public final String g() {
        return this.f41427f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2807y(String text, String time, boolean z5, boolean z6, int i10, String tag) {
        super(i10, 13, tag);
        Intrinsics.d(text, "text");
        Intrinsics.d(time, "time");
        Intrinsics.d(tag, "tag");
        this.f41426e = text;
        this.f41427f = time;
        this.f41428g = z5;
        this.f41429h = z6;
    }
}
