package E6;

/* loaded from: classes3.dex */
public final class p implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4083a;

    /* renamed from: b, reason: collision with root package name */
    public final U6.g f4084b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ s f4085c;

    public /* synthetic */ p(s sVar, U6.g gVar, int i10) {
        this.f4083a = i10;
        this.f4085c = sVar;
        this.f4084b = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0290d c0290d;
        switch (this.f4083a) {
            case 0:
                U6.g gVar = this.f4084b;
                gVar.f16135a.a();
                synchronized (gVar.f16136b) {
                    synchronized (this.f4085c) {
                        try {
                            if (this.f4085c.f4090a.f4088a.contains(new q(this.f4084b, Y6.g.f18675b))) {
                                s sVar = this.f4085c;
                                U6.g gVar2 = this.f4084b;
                                sVar.getClass();
                                try {
                                    gVar2.e(sVar.f4105r, 5);
                                } finally {
                                }
                            }
                            this.f4085c.d();
                        } finally {
                        }
                    }
                }
                return;
            default:
                U6.g gVar3 = this.f4084b;
                gVar3.f16135a.a();
                synchronized (gVar3.f16136b) {
                    synchronized (this.f4085c) {
                        try {
                            if (this.f4085c.f4090a.f4088a.contains(new q(this.f4084b, Y6.g.f18675b))) {
                                this.f4085c.f4107t.a();
                                s sVar2 = this.f4085c;
                                U6.g gVar4 = this.f4084b;
                                sVar2.getClass();
                                try {
                                    gVar4.h(sVar2.f4107t, sVar2.f4103p, sVar2.f4109w);
                                    this.f4085c.h(this.f4084b);
                                } finally {
                                }
                            }
                            this.f4085c.d();
                        } finally {
                        }
                    }
                }
                return;
        }
    }
}
