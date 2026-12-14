package fh;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes.dex */
public final class n extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f44758j;

    /* renamed from: k, reason: collision with root package name */
    public int f44759k;

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f44758j = obj;
        this.f44759k |= LinearLayoutManager.INVALID_OFFSET;
        return p.d(this);
    }
}
