package com.google.android.recaptcha.internal;

import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: com.google.android.recaptcha.internal.f3, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2422f3 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f32310j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C2449i3 f32311k;

    /* renamed from: l, reason: collision with root package name */
    public int f32312l;
    public String m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2422f3(C2449i3 c2449i3, Cj.c cVar) {
        super(cVar);
        this.f32311k = c2449i3;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f32310j = obj;
        this.f32312l |= LinearLayoutManager.INVALID_OFFSET;
        return C2449i3.b(this.f32311k, null, this);
    }
}
