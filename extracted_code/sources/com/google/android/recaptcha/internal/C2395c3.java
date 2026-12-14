package com.google.android.recaptcha.internal;

import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: com.google.android.recaptcha.internal.c3, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2395c3 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f32217j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C2449i3 f32218k;

    /* renamed from: l, reason: collision with root package name */
    public int f32219l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2395c3(C2449i3 c2449i3, Cj.c cVar) {
        super(cVar);
        this.f32218k = c2449i3;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f32217j = obj;
        this.f32219l |= LinearLayoutManager.INVALID_OFFSET;
        return C2449i3.a(this.f32218k, this);
    }
}
