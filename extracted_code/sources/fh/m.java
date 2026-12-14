package fh;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes.dex */
public final class m extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f44756j;

    /* renamed from: k, reason: collision with root package name */
    public int f44757k;

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f44756j = obj;
        this.f44757k |= LinearLayoutManager.INVALID_OFFSET;
        return p.c(this);
    }
}
