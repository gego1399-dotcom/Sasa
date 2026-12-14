package fh;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes.dex */
public final class l extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f44754j;

    /* renamed from: k, reason: collision with root package name */
    public int f44755k;

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f44754j = obj;
        this.f44755k |= LinearLayoutManager.INVALID_OFFSET;
        return p.b(this);
    }
}
