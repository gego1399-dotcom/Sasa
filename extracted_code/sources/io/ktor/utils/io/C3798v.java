package io.ktor.utils.io;

import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: io.ktor.utils.io.v, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3798v extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public Object f47720j;

    /* renamed from: k, reason: collision with root package name */
    public G f47721k;

    /* renamed from: l, reason: collision with root package name */
    public long f47722l;
    public long m;
    public /* synthetic */ Object n;

    /* renamed from: o, reason: collision with root package name */
    public int f47723o;

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.n = obj;
        this.f47723o |= LinearLayoutManager.INVALID_OFFSET;
        return J.d(null, null, 0L, this);
    }
}
