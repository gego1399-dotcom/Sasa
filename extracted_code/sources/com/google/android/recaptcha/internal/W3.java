package com.google.android.recaptcha.internal;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes3.dex */
public final class W3 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f32113j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C2378a4 f32114k;

    /* renamed from: l, reason: collision with root package name */
    public int f32115l;
    public C2446i0 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W3(C2378a4 c2378a4, Cj.c cVar) {
        super(cVar);
        this.f32114k = c2378a4;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f32113j = obj;
        this.f32115l |= LinearLayoutManager.INVALID_OFFSET;
        return C2378a4.d(this.f32114k, null, this);
    }
}
