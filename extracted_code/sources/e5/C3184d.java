package e5;

import a5.C1126b;
import a5.C1127c;
import androidx.recyclerview.widget.LinearLayoutManager;
import j5.j;
import j5.n;

/* renamed from: e5.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3184d extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public g f43959j;

    /* renamed from: k, reason: collision with root package name */
    public C1126b f43960k;

    /* renamed from: l, reason: collision with root package name */
    public j f43961l;
    public Object m;
    public n n;

    /* renamed from: o, reason: collision with root package name */
    public C1127c f43962o;

    /* renamed from: p, reason: collision with root package name */
    public int f43963p;

    /* renamed from: q, reason: collision with root package name */
    public /* synthetic */ Object f43964q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ g f43965r;

    /* renamed from: s, reason: collision with root package name */
    public int f43966s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3184d(g gVar, Cj.c cVar) {
        super(cVar);
        this.f43965r = gVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f43964q = obj;
        this.f43966s |= LinearLayoutManager.INVALID_OFFSET;
        return this.f43965r.c(null, null, null, null, null, this);
    }
}
