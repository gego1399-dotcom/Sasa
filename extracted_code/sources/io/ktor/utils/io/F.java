package io.ktor.utils.io;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes4.dex */
public final class F extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f47644j;

    /* renamed from: k, reason: collision with root package name */
    public int f47645k;

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f47644j = obj;
        this.f47645k |= LinearLayoutManager.INVALID_OFFSET;
        return J.q(null, this);
    }
}
