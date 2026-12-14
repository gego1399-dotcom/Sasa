package He;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: He.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0439u implements Je.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6493a;

    /* renamed from: b, reason: collision with root package name */
    public final Je.c f6494b;

    /* renamed from: c, reason: collision with root package name */
    public final Je.d f6495c;

    public /* synthetic */ C0439u(Je.c cVar, Je.d dVar, int i10) {
        this.f6493a = i10;
        this.f6494b = cVar;
        this.f6495c = dVar;
    }

    @Override // wj.InterfaceC5121a
    public final Object get() {
        switch (this.f6493a) {
            case 0:
                Context appContext = (Context) this.f6494b.f8487b;
                Aj.k blockingDispatcher = (Aj.k) this.f6495c.get();
                Intrinsics.d(appContext, "appContext");
                Intrinsics.d(blockingDispatcher, "blockingDispatcher");
                return C0437s.b(Ke.j.f9160a, new Zg.a(3, new C0436q(0)), dl.J.b(blockingDispatcher), new r(appContext, 0));
            case 1:
                return new E((Context) this.f6494b.f8487b, (k0) this.f6495c.get());
            default:
                return new Ke.f((C0421b) this.f6495c.get(), (Aj.k) this.f6494b.f8487b);
        }
    }

    public C0439u(Je.d dVar, Je.c cVar) {
        this.f6493a = 2;
        this.f6495c = dVar;
        this.f6494b = cVar;
    }
}
