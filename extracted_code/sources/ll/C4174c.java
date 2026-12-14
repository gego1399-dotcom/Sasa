package ll;

import Kj.n;
import Od.w;
import dl.Y;
import il.s;

/* renamed from: ll.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4174c {

    /* renamed from: a, reason: collision with root package name */
    public final Object f51536a;

    /* renamed from: b, reason: collision with root package name */
    public final n f51537b;

    /* renamed from: c, reason: collision with root package name */
    public final n f51538c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f51539d;

    /* renamed from: e, reason: collision with root package name */
    public final Cj.i f51540e;

    /* renamed from: f, reason: collision with root package name */
    public final n f51541f;

    /* renamed from: g, reason: collision with root package name */
    public Object f51542g;

    /* renamed from: h, reason: collision with root package name */
    public int f51543h = -1;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C4176e f51544i;

    public C4174c(C4176e c4176e, Object obj, n nVar, n nVar2, w wVar, Cj.i iVar, n nVar3) {
        this.f51544i = c4176e;
        this.f51536a = obj;
        this.f51537b = nVar;
        this.f51538c = nVar2;
        this.f51539d = wVar;
        this.f51540e = iVar;
        this.f51541f = nVar3;
    }

    public final void a() {
        Object obj = this.f51542g;
        if (obj instanceof s) {
            ((s) obj).h(this.f51543h, this.f51544i.f51549a);
            return;
        }
        Y y6 = obj instanceof Y ? (Y) obj : null;
        if (y6 != null) {
            y6.dispose();
        }
    }
}
