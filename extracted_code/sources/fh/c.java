package fh;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes.dex */
public final class c extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public io.flutter.plugin.common.a f44724j;

    /* renamed from: k, reason: collision with root package name */
    public io.flutter.plugin.common.a f44725k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f44726l;
    public final /* synthetic */ i m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(i iVar, Cj.c cVar) {
        super(cVar);
        this.m = iVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f44726l = obj;
        this.n |= LinearLayoutManager.INVALID_OFFSET;
        return i.c(this.m, null, this);
    }
}
