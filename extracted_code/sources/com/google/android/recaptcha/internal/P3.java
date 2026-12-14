package com.google.android.recaptcha.internal;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Result;

/* loaded from: classes3.dex */
public final class P3 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f31911j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ S3 f31912k;

    /* renamed from: l, reason: collision with root package name */
    public int f31913l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P3(S3 s32, Cj.c cVar) {
        super(cVar);
        this.f31912k = s32;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f31911j = obj;
        this.f31913l |= LinearLayoutManager.INVALID_OFFSET;
        Object c2 = this.f31912k.c(null, 0L, this);
        return c2 == Bj.h.getCOROUTINE_SUSPENDED() ? c2 : Result.m65boximpl(c2);
    }
}
