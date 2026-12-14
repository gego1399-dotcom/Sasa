package com.google.android.recaptcha.internal;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Result;

/* loaded from: classes3.dex */
public final class O3 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f31887j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ S3 f31888k;

    /* renamed from: l, reason: collision with root package name */
    public int f31889l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O3(S3 s32, Cj.c cVar) {
        super(cVar);
        this.f31888k = s32;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f31887j = obj;
        this.f31889l |= LinearLayoutManager.INVALID_OFFSET;
        Object b7 = this.f31888k.b(null, this);
        return b7 == Bj.h.getCOROUTINE_SUSPENDED() ? b7 : Result.m65boximpl(b7);
    }
}
