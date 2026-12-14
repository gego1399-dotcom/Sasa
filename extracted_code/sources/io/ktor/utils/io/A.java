package io.ktor.utils.io;

import androidx.recyclerview.widget.LinearLayoutManager;
import pl.C4601a;

/* loaded from: classes4.dex */
public final class A extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public InterfaceC3796t f47626j;

    /* renamed from: k, reason: collision with root package name */
    public C4601a f47627k;

    /* renamed from: l, reason: collision with root package name */
    public int f47628l;
    public /* synthetic */ Object m;
    public int n;

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.n |= LinearLayoutManager.INVALID_OFFSET;
        return J.k(null, 0, this);
    }
}
