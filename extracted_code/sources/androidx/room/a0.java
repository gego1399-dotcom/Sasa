package androidx.room;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes3.dex */
public final class a0 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public InterfaceC1417w f22436j;

    /* renamed from: k, reason: collision with root package name */
    public String f22437k;

    /* renamed from: l, reason: collision with root package name */
    public String[] f22438l;
    public int m;
    public int n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f22439o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ d0 f22440p;

    /* renamed from: q, reason: collision with root package name */
    public int f22441q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(d0 d0Var, Cj.c cVar) {
        super(cVar);
        this.f22440p = d0Var;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f22439o = obj;
        this.f22441q |= LinearLayoutManager.INVALID_OFFSET;
        return d0.d(this.f22440p, null, 0, this);
    }
}
