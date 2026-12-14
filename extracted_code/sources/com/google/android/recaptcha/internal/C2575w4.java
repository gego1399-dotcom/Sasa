package com.google.android.recaptcha.internal;

import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: com.google.android.recaptcha.internal.w4, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2575w4 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f32717j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C2584x4 f32718k;

    /* renamed from: l, reason: collision with root package name */
    public int f32719l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2575w4(C2584x4 c2584x4, Cj.c cVar) {
        super(cVar);
        this.f32718k = c2584x4;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f32717j = obj;
        this.f32719l |= LinearLayoutManager.INVALID_OFFSET;
        return this.f32718k.a(null, this);
    }
}
