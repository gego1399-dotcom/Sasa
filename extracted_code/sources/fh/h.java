package fh;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes.dex */
public final class h extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public io.flutter.plugin.common.a f44739j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f44740k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ i f44741l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, Cj.c cVar) {
        super(cVar);
        this.f44741l = iVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f44740k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return i.d(this.f44741l, null, null, this);
    }
}
