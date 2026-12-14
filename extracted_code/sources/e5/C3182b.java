package e5;

import a5.C1126b;
import a5.C1127c;
import androidx.recyclerview.widget.LinearLayoutManager;
import d5.n;
import j5.j;

/* renamed from: e5.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3182b extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public g f43941j;

    /* renamed from: k, reason: collision with root package name */
    public n f43942k;

    /* renamed from: l, reason: collision with root package name */
    public C1126b f43943l;
    public j m;
    public Object n;

    /* renamed from: o, reason: collision with root package name */
    public j5.n f43944o;

    /* renamed from: p, reason: collision with root package name */
    public C1127c f43945p;

    /* renamed from: q, reason: collision with root package name */
    public int f43946q;

    /* renamed from: r, reason: collision with root package name */
    public /* synthetic */ Object f43947r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ g f43948s;

    /* renamed from: t, reason: collision with root package name */
    public int f43949t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3182b(g gVar, Cj.c cVar) {
        super(cVar);
        this.f43948s = gVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f43947r = obj;
        this.f43949t |= LinearLayoutManager.INVALID_OFFSET;
        return g.a(this.f43948s, null, null, null, null, null, null, this);
    }
}
