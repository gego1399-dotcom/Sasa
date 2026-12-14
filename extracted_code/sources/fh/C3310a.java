package fh;

import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: fh.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3310a extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public io.flutter.plugin.common.a f44718j;

    /* renamed from: k, reason: collision with root package name */
    public io.flutter.plugin.common.a f44719k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f44720l;
    public final /* synthetic */ i m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3310a(i iVar, Cj.c cVar) {
        super(cVar);
        this.m = iVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f44720l = obj;
        this.n |= LinearLayoutManager.INVALID_OFFSET;
        return i.a(this.m, null, this);
    }
}
