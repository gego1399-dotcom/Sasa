package com.google.android.recaptcha.internal;

import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: com.google.android.recaptcha.internal.t3, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2547t3 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f32656j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C2574w3 f32657k;

    /* renamed from: l, reason: collision with root package name */
    public int f32658l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2547t3(C2574w3 c2574w3, Cj.c cVar) {
        super(cVar);
        this.f32657k = c2574w3;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f32656j = obj;
        this.f32658l |= LinearLayoutManager.INVALID_OFFSET;
        return this.f32657k.a(this);
    }
}
