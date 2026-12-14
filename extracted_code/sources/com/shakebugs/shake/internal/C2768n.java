package com.shakebugs.shake.internal;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.shakebugs.shake.internal.n, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C2768n implements sa {

    /* renamed from: a, reason: collision with root package name */
    private final Context f40853a;

    public C2768n(Context context) {
        Intrinsics.d(context, "context");
        this.f40853a = context;
    }

    @Override // com.shakebugs.shake.internal.sa
    public /* bridge */ /* synthetic */ void a(Object obj) {
        a(((Boolean) obj).booleanValue());
    }

    @Override // com.shakebugs.shake.internal.sa
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Boolean b() {
        return Boolean.valueOf(a6.a(this.f40853a, "is_archived"));
    }

    public void a(boolean z5) {
        a6.a(this.f40853a, "is_archived", z5);
    }

    @Override // com.shakebugs.shake.internal.sa
    public void a() {
        a6.e(this.f40853a, "is_archived");
    }
}
