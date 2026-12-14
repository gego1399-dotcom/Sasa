package com.google.android.recaptcha.internal;

import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: com.google.android.recaptcha.internal.y4, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2593y4 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f32829j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C2602z4 f32830k;

    /* renamed from: l, reason: collision with root package name */
    public int f32831l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2593y4(C2602z4 c2602z4, Cj.c cVar) {
        super(cVar);
        this.f32830k = c2602z4;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f32829j = obj;
        this.f32831l |= LinearLayoutManager.INVALID_OFFSET;
        return this.f32830k.c(null, null, this);
    }
}
