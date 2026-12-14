package io.ktor.utils.io;

import androidx.recyclerview.widget.LinearLayoutManager;
import pl.InterfaceC4609i;

/* loaded from: classes4.dex */
public final class I extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public C3790m f47646j;

    /* renamed from: k, reason: collision with root package name */
    public InterfaceC4609i f47647k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f47648l;
    public int m;

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f47648l = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return J.t(null, null, this);
    }
}
