package com.shakebugs.shake.internal;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.shakebugs.shake.internal.y1, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C2809y1 implements sa {

    /* renamed from: a, reason: collision with root package name */
    private final Context f41432a;

    public C2809y1(Context context) {
        Intrinsics.d(context, "context");
        this.f41432a = context;
    }

    @Override // com.shakebugs.shake.internal.sa
    public /* bridge */ /* synthetic */ void a(Object obj) {
        a(((Number) obj).longValue());
    }

    @Override // com.shakebugs.shake.internal.sa
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Long b() {
        return Long.valueOf(a6.c(this.f41432a, "tickets_fetch_time"));
    }

    public void a(long j10) {
        a6.a(this.f41432a, "tickets_fetch_time", j10);
    }

    @Override // com.shakebugs.shake.internal.sa
    public void a() {
        a6.e(this.f41432a, "tickets_fetch_time");
    }
}
