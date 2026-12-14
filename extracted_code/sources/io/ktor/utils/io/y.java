package io.ktor.utils.io;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes4.dex */
public final class y extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public InterfaceC3796t f47730j;

    /* renamed from: k, reason: collision with root package name */
    public byte[] f47731k;

    /* renamed from: l, reason: collision with root package name */
    public int f47732l;
    public /* synthetic */ Object m;
    public int n;

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.n |= LinearLayoutManager.INVALID_OFFSET;
        return J.i(null, null, 0, this);
    }
}
