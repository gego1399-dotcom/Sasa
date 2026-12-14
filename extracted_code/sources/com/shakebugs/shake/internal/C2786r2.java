package com.shakebugs.shake.internal;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: com.shakebugs.shake.internal.r2, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C2786r2 implements sa {

    /* renamed from: a, reason: collision with root package name */
    private final Context f41021a;

    public C2786r2(Context context) {
        Intrinsics.d(context, "context");
        this.f41021a = context;
    }

    @Override // com.shakebugs.shake.internal.sa
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public String b() {
        String d7 = a6.d(this.f41021a, "user_token");
        if (d7 == null || StringsKt.G1(d7)) {
            return null;
        }
        return d7;
    }

    @Override // com.shakebugs.shake.internal.sa
    public void a(String str) {
        a6.a(this.f41021a, "user_token", str);
    }

    @Override // com.shakebugs.shake.internal.sa
    public void a() {
        a6.e(this.f41021a, "user_token");
    }
}
