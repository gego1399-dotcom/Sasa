package Sh;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class h implements g {

    /* renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f15094a = new AtomicBoolean(false);

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Bd.o f15095b;

    public h(Bd.o oVar) {
        this.f15095b = oVar;
    }

    @Override // Sh.g
    public final void a() {
        if (this.f15094a.getAndSet(true)) {
            return;
        }
        Bd.o oVar = this.f15095b;
        if (((AtomicReference) oVar.f1974c).get() != this) {
            return;
        }
        j jVar = (j) oVar.f1975d;
        jVar.f15096a.e(null, jVar.f15097b);
    }

    @Override // Sh.g
    public final void error(String str, String str2, Object obj) {
        if (this.f15094a.get()) {
            return;
        }
        Bd.o oVar = this.f15095b;
        if (((AtomicReference) oVar.f1974c).get() != this) {
            return;
        }
        j jVar = (j) oVar.f1975d;
        jVar.f15096a.e(jVar.f15098c.f(str, str2, obj), jVar.f15097b);
    }

    @Override // Sh.g
    public final void success(Object obj) {
        if (this.f15094a.get()) {
            return;
        }
        Bd.o oVar = this.f15095b;
        if (((AtomicReference) oVar.f1974c).get() != this) {
            return;
        }
        j jVar = (j) oVar.f1975d;
        jVar.f15096a.e(jVar.f15098c.b(obj), jVar.f15097b);
    }
}
