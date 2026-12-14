package io.ktor.utils.io;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes4.dex */
public final class x extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public InterfaceC3796t f47727j;

    /* renamed from: k, reason: collision with root package name */
    public int f47728k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f47729l;
    public int m;

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f47729l = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return J.h(null, 0, this);
    }
}
