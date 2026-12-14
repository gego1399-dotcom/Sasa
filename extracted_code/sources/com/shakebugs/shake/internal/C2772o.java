package com.shakebugs.shake.internal;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.shakebugs.shake.internal.o, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C2772o implements sa {

    /* renamed from: a, reason: collision with root package name */
    private final Context f40881a;

    public C2772o(Context context) {
        Intrinsics.d(context, "context");
        this.f40881a = context;
    }

    @Override // com.shakebugs.shake.internal.sa
    public /* bridge */ /* synthetic */ void a(Object obj) {
        a(((Boolean) obj).booleanValue());
    }

    @Override // com.shakebugs.shake.internal.sa
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Boolean b() {
        return Boolean.valueOf(a6.a(this.f40881a, "app_is_registered"));
    }

    public void a(boolean z5) {
        a6.a(this.f40881a, "app_is_registered", z5);
    }

    @Override // com.shakebugs.shake.internal.sa
    public void a() {
        a6.e(this.f40881a, "app_is_registered");
    }
}
