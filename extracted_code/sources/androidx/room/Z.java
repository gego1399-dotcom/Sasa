package androidx.room;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes.dex */
public final class Z extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public InterfaceC1417w f22410j;

    /* renamed from: k, reason: collision with root package name */
    public String f22411k;

    /* renamed from: l, reason: collision with root package name */
    public String[] f22412l;
    public int m;
    public int n;

    /* renamed from: o, reason: collision with root package name */
    public int f22413o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f22414p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ d0 f22415q;

    /* renamed from: r, reason: collision with root package name */
    public int f22416r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z(d0 d0Var, Cj.c cVar) {
        super(cVar);
        this.f22415q = d0Var;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f22414p = obj;
        this.f22416r |= LinearLayoutManager.INVALID_OFFSET;
        return d0.c(this.f22415q, null, 0, this);
    }
}
