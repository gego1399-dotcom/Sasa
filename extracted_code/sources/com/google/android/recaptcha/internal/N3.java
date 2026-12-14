package com.google.android.recaptcha.internal;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Result;

/* loaded from: classes3.dex */
public final class N3 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f31866j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ S3 f31867k;

    /* renamed from: l, reason: collision with root package name */
    public int f31868l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N3(S3 s32, Cj.c cVar) {
        super(cVar);
        this.f31867k = s32;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f31866j = obj;
        this.f31868l |= LinearLayoutManager.INVALID_OFFSET;
        Object a2 = this.f31867k.a(null, 0L, this);
        return a2 == Bj.h.getCOROUTINE_SUSPENDED() ? a2 : Result.m65boximpl(a2);
    }
}
