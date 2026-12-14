package com.google.android.recaptcha.internal;

import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: com.google.android.recaptcha.internal.r4, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2530r4 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f32613j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C2446i0 f32614k;

    /* renamed from: l, reason: collision with root package name */
    public int f32615l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2530r4(C2446i0 c2446i0, Cj.c cVar) {
        super(cVar);
        this.f32614k = c2446i0;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f32613j = obj;
        this.f32615l |= LinearLayoutManager.INVALID_OFFSET;
        return this.f32614k.g(null, this);
    }
}
