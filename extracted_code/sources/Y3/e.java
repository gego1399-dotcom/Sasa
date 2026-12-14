package Y3;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public final g f18603a;

    /* renamed from: b, reason: collision with root package name */
    public final List f18604b = CollectionsKt.emptyList();

    /* renamed from: c, reason: collision with root package name */
    public final List f18605c = CollectionsKt.emptyList();

    /* renamed from: d, reason: collision with root package name */
    public boolean f18606d;

    /* renamed from: e, reason: collision with root package name */
    public c f18607e;

    public e(g gVar, boolean z5) {
        this.f18603a = gVar;
        this.f18606d = z5;
    }

    public abstract void a();

    public abstract void b();

    public abstract void c(b bVar);

    public abstract void d(b bVar);

    public final void e() {
        c cVar = this.f18607e;
        if (cVar == null || !cVar.f18601c.remove(this)) {
            return;
        }
        i iVar = cVar.f18600b;
        iVar.getClass();
        if (Intrinsics.areEqual(this, iVar.f18617f)) {
            if (iVar.f18618g == -1) {
                a();
            }
            iVar.f18617f = null;
            iVar.f18618g = 0;
            iVar.f18619h = null;
        }
        iVar.f18615d.remove(this);
        iVar.f18616e.remove(this);
        this.f18607e = null;
        iVar.b();
    }

    public final void f(boolean z5) {
        i iVar;
        if (this.f18606d == z5) {
            return;
        }
        this.f18606d = z5;
        c cVar = this.f18607e;
        if (cVar == null || (iVar = cVar.f18600b) == null) {
            return;
        }
        iVar.b();
    }
}
