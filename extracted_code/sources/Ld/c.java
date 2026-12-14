package Ld;

import B5.K;
import Id.r;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: c, reason: collision with root package name */
    public static final b f9825c = new b();

    /* renamed from: a, reason: collision with root package name */
    public final r f9826a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicReference f9827b = new AtomicReference(null);

    public c(r rVar) {
        this.f9826a = rVar;
        rVar.a(new K(9, this));
    }

    public final b a(String str) {
        c cVar = (c) this.f9827b.get();
        return cVar == null ? f9825c : cVar.a(str);
    }

    public final boolean b() {
        c cVar = (c) this.f9827b.get();
        return cVar != null && cVar.b();
    }

    public final boolean c(String str) {
        c cVar = (c) this.f9827b.get();
        return cVar != null && cVar.c(str);
    }
}
