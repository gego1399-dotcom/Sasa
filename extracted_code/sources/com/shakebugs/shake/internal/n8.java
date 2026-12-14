package com.shakebugs.shake.internal;

import android.content.Context;
import com.shakebugs.shake.internal.m8;

/* loaded from: classes4.dex */
public class n8 {

    /* renamed from: a, reason: collision with root package name */
    private final Context f40878a;

    public n8(Context context) {
        this.f40878a = context;
    }

    public m8 a(m8.a aVar) {
        Context context = this.f40878a;
        return new m8(context, context.getContentResolver(), aVar);
    }
}
