package com.shakebugs.shake.internal;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.shakebugs.shake.internal.b0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C2721b0 extends AbstractC2777p0 {

    /* renamed from: e, reason: collision with root package name */
    private final String f40316e;

    /* renamed from: f, reason: collision with root package name */
    private final String f40317f;

    /* renamed from: g, reason: collision with root package name */
    private final String f40318g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f40319h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f40320i;

    /* renamed from: j, reason: collision with root package name */
    private Integer f40321j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f40322k;

    /* renamed from: l, reason: collision with root package name */
    private Function1 f40323l;

    public /* synthetic */ C2721b0(String str, String str2, String str3, boolean z5, boolean z6, Integer num, boolean z10, Function1 function1, int i10, String str4, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? "" : str2, (i11 & 4) != 0 ? "" : str3, (i11 & 8) != 0 ? false : z5, (i11 & 16) != 0 ? false : z6, (i11 & 32) != 0 ? null : num, (i11 & 64) != 0 ? false : z10, (i11 & 128) != 0 ? null : function1, (i11 & 256) != 0 ? -1 : i10, (i11 & 512) != 0 ? "" : str4);
    }

    public final void a(boolean z5) {
        this.f40322k = z5;
    }

    public final void b(boolean z5) {
        this.f40319h = z5;
    }

    public final String d() {
        return this.f40316e;
    }

    public final Function1 e() {
        return this.f40323l;
    }

    public final boolean f() {
        return this.f40322k;
    }

    public final boolean g() {
        return this.f40320i;
    }

    public final boolean h() {
        return this.f40319h;
    }

    public final Integer i() {
        return this.f40321j;
    }

    public final String j() {
        return this.f40317f;
    }

    public final String k() {
        return this.f40318g;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2721b0(String messageId, String text, String time, boolean z5, boolean z6, Integer num, boolean z10, Function1 function1, int i10, String tag) {
        super(i10, 12, tag);
        Intrinsics.d(messageId, "messageId");
        Intrinsics.d(text, "text");
        Intrinsics.d(time, "time");
        Intrinsics.d(tag, "tag");
        this.f40316e = messageId;
        this.f40317f = text;
        this.f40318g = time;
        this.f40319h = z5;
        this.f40320i = z6;
        this.f40321j = num;
        this.f40322k = z10;
        this.f40323l = function1;
    }
}
