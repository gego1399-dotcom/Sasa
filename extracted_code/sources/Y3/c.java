package Y3;

import B5.K;
import gl.l0;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final K f18599a;

    /* renamed from: b, reason: collision with root package name */
    public final i f18600b = new i();

    /* renamed from: c, reason: collision with root package name */
    public final LinkedHashSet f18601c;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedHashSet f18602d;

    public c(K k10) {
        this.f18599a = k10;
        new LinkedHashSet();
        this.f18601c = new LinkedHashSet();
        this.f18602d = new LinkedHashSet();
    }

    public static void a(c cVar, e handler) {
        cVar.getClass();
        Intrinsics.d(handler, "handler");
        if (cVar.f18601c.add(handler)) {
            i iVar = cVar.f18600b;
            iVar.getClass();
            if (handler.f18607e == null) {
                iVar.f18616e.addFirst(handler);
                handler.f18607e = cVar;
                iVar.b();
            } else {
                throw new IllegalArgumentException(("Handler '" + handler + "' is already registered with a dispatcher").toString());
            }
        }
    }

    public final void b(h hVar) {
        if (this.f18602d.add(hVar)) {
            this.f18600b.a(this, hVar, -1);
        }
    }

    public final void c(o oVar, int i10) {
        if (i10 != 1 && i10 != 0) {
            throw new IllegalArgumentException(j0.f.f(i10, "Unsupported priority value: ").toString());
        }
        if (this.f18602d.add(oVar)) {
            this.f18600b.a(this, oVar, i10);
        }
    }

    public final void d(h hVar, b bVar) {
        i iVar = this.f18600b;
        iVar.getClass();
        if (iVar.f18618g != 0) {
            return;
        }
        e c2 = iVar.c(-1);
        iVar.f18617f = c2;
        iVar.f18618g = -1;
        iVar.f18619h = hVar;
        if (bVar != null) {
            if (c2 != null) {
                c2.d(bVar);
            }
            l0 l0Var = iVar.f18612a;
            k kVar = new k(bVar);
            l0Var.getClass();
            l0Var.j(null, kVar);
        }
    }
}
