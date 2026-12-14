package io.ktor.utils.io;

import androidx.recyclerview.widget.LinearLayoutManager;
import ql.C4673a;

/* loaded from: classes4.dex */
public final class E extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public InterfaceC3796t f47641j;

    /* renamed from: k, reason: collision with root package name */
    public C4673a f47642k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f47643l;
    public int m;

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f47643l = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return J.p(null, null, this);
    }
}
