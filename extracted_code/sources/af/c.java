package Af;

import java.util.concurrent.Executor;
import md.K;

/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f814a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f815b;

    /* renamed from: c, reason: collision with root package name */
    public final Executor f816c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f817d;

    public c(a aVar, e eVar, int i10) {
        this.f814a = i10;
        switch (i10) {
            case 1:
                this.f817d = new Object();
                this.f815b = eVar;
                this.f816c = aVar;
                break;
            default:
                this.f817d = new Object();
                this.f815b = eVar;
                this.f816c = aVar;
                break;
        }
    }

    public final void a(d dVar) {
        switch (this.f814a) {
            case 0:
                if (!dVar.c()) {
                    this.f816c.execute(new K(2, this, dVar, false));
                    break;
                }
                break;
            case 1:
                if (dVar.c()) {
                    this.f816c.execute(new K(3, this, dVar, false));
                    break;
                }
                break;
            default:
                this.f816c.execute(new K(1, this, dVar, false));
                break;
        }
    }

    public c(a aVar, zf.b bVar) {
        this.f814a = 2;
        this.f817d = new Object();
        this.f815b = bVar;
        this.f816c = aVar;
    }
}
