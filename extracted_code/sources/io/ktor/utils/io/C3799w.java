package io.ktor.utils.io;

import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: io.ktor.utils.io.w, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3799w extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public InterfaceC3796t f47724j;

    /* renamed from: k, reason: collision with root package name */
    public long f47725k;

    /* renamed from: l, reason: collision with root package name */
    public long f47726l;
    public /* synthetic */ Object m;
    public int n;

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.n |= LinearLayoutManager.INVALID_OFFSET;
        return J.f(null, 0L, this);
    }
}
