package kh;

import Na.C0612h;
import Na.EnumC0611g;
import Na.InterfaceC0610f;
import Va.p;
import android.content.Intent;
import io.sentry.util.g;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final p f50706a;

    /* renamed from: b, reason: collision with root package name */
    public final c f50707b;

    public b() {
        g gVar = p.f16974c;
        if (p.f16977f == null) {
            synchronized (gVar) {
                p.f16977f = new p();
                Unit unit = Unit.INSTANCE;
            }
        }
        final p pVar = p.f16977f;
        if (pVar == null) {
            Intrinsics.k("instance");
            throw null;
        }
        this.f50706a = pVar;
        C0612h c0612h = new C0612h();
        final c cVar = new c(c0612h);
        this.f50707b = cVar;
        int a2 = EnumC0611g.Login.a();
        c0612h.f10664a.put(Integer.valueOf(a2), new InterfaceC0610f() { // from class: Va.m
            @Override // Na.InterfaceC0610f
            public final void a(int i10, Intent intent) {
                p this$0 = p.this;
                Intrinsics.d(this$0, "this$0");
                this$0.c(i10, intent, cVar);
            }
        });
    }
}
