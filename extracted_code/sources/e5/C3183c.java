package e5;

import androidx.recyclerview.widget.LinearLayoutManager;
import j5.j;
import kotlin.jvm.internal.Ref;

/* renamed from: e5.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3183c extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public g f43950j;

    /* renamed from: k, reason: collision with root package name */
    public j f43951k;

    /* renamed from: l, reason: collision with root package name */
    public Object f43952l;
    public Object m;
    public Ref.ObjectRef n;

    /* renamed from: o, reason: collision with root package name */
    public Ref.ObjectRef f43953o;

    /* renamed from: p, reason: collision with root package name */
    public Ref.ObjectRef f43954p;

    /* renamed from: q, reason: collision with root package name */
    public Ref.ObjectRef f43955q;

    /* renamed from: r, reason: collision with root package name */
    public /* synthetic */ Object f43956r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ g f43957s;

    /* renamed from: t, reason: collision with root package name */
    public int f43958t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3183c(g gVar, Cj.c cVar) {
        super(cVar);
        this.f43957s = gVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f43956r = obj;
        this.f43958t |= LinearLayoutManager.INVALID_OFFSET;
        return g.b(this.f43957s, null, null, null, null, this);
    }
}
