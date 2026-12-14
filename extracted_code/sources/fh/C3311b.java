package fh;

import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: fh.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3311b extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public io.flutter.plugin.common.a f44721j;

    /* renamed from: k, reason: collision with root package name */
    public io.flutter.plugin.common.a f44722k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f44723l;
    public final /* synthetic */ i m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3311b(i iVar, Cj.c cVar) {
        super(cVar);
        this.m = iVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f44723l = obj;
        this.n |= LinearLayoutManager.INVALID_OFFSET;
        return i.b(this.m, null, this);
    }
}
