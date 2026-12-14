package com.google.android.recaptcha.internal;

import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: com.google.android.recaptcha.internal.m3, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2485m3 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f32504j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C2538s3 f32505k;

    /* renamed from: l, reason: collision with root package name */
    public int f32506l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2485m3(C2538s3 c2538s3, Cj.c cVar) {
        super(cVar);
        this.f32505k = c2538s3;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f32504j = obj;
        this.f32506l |= LinearLayoutManager.INVALID_OFFSET;
        return C2538s3.h(this.f32505k, this);
    }
}
