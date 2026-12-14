package Wi;

import ej.j;

/* loaded from: classes4.dex */
public final class e implements Xi.b, Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final Runnable f18030a;

    /* renamed from: b, reason: collision with root package name */
    public final f f18031b;

    /* renamed from: c, reason: collision with root package name */
    public Thread f18032c;

    public e(Runnable runnable, f fVar) {
        this.f18030a = runnable;
        this.f18031b = fVar;
    }

    @Override // Xi.b
    public final boolean a() {
        return this.f18031b.a();
    }

    @Override // Xi.b
    public final void dispose() {
        if (this.f18032c == Thread.currentThread()) {
            f fVar = this.f18031b;
            if (fVar instanceof j) {
                j jVar = (j) fVar;
                if (jVar.f44217b) {
                    return;
                }
                jVar.f44217b = true;
                jVar.f44216a.shutdown();
                return;
            }
        }
        this.f18031b.dispose();
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f18032c = Thread.currentThread();
        try {
            this.f18030a.run();
        } finally {
        }
    }
}
