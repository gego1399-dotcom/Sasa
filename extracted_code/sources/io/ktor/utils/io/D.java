package io.ktor.utils.io;

import androidx.recyclerview.widget.LinearLayoutManager;
import pl.C4601a;

/* loaded from: classes4.dex */
public final class D extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public InterfaceC3796t f47635j;

    /* renamed from: k, reason: collision with root package name */
    public Appendable f47636k;

    /* renamed from: l, reason: collision with root package name */
    public AutoCloseable f47637l;
    public C4601a m;
    public int n;

    /* renamed from: o, reason: collision with root package name */
    public int f47638o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f47639p;

    /* renamed from: q, reason: collision with root package name */
    public int f47640q;

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f47639p = obj;
        this.f47640q |= LinearLayoutManager.INVALID_OFFSET;
        return J.n(null, null, 0, 0, this);
    }
}
