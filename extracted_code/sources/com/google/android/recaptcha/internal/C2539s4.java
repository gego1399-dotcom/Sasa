package com.google.android.recaptcha.internal;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* renamed from: com.google.android.recaptcha.internal.s4, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2539s4 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f32641j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C2548t4 f32642k;

    /* renamed from: l, reason: collision with root package name */
    public int f32643l;
    public C2504o4 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2539s4(C2548t4 c2548t4, Continuation continuation) {
        super(continuation);
        this.f32642k = c2548t4;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f32641j = obj;
        this.f32643l |= LinearLayoutManager.INVALID_OFFSET;
        return this.f32642k.a(null, this);
    }
}
