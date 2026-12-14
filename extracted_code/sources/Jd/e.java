package Jd;

import Fi.N;
import java.util.concurrent.ExecutorService;

/* loaded from: classes3.dex */
public final /* synthetic */ class e implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8462a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f8463b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Runnable f8464c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ N f8465d;

    public /* synthetic */ e(g gVar, Runnable runnable, N n, int i10) {
        this.f8462a = i10;
        this.f8463b = gVar;
        this.f8464c = runnable;
        this.f8465d = n;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8462a) {
            case 0:
                ExecutorService executorService = this.f8463b.f8469a;
                final int i10 = 0;
                final Runnable runnable = this.f8464c;
                final N n = this.f8465d;
                executorService.execute(new Runnable() { // from class: Jd.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i10) {
                            case 0:
                                try {
                                    runnable.run();
                                    return;
                                } catch (Exception e10) {
                                    n.H(e10);
                                    throw e10;
                                }
                            case 1:
                                try {
                                    runnable.run();
                                    return;
                                } catch (Exception e11) {
                                    n.H(e11);
                                    return;
                                }
                            default:
                                Runnable runnable2 = runnable;
                                N n3 = n;
                                try {
                                    runnable2.run();
                                    n3.G(null);
                                    return;
                                } catch (Exception e12) {
                                    n3.H(e12);
                                    return;
                                }
                        }
                    }
                });
                break;
            case 1:
                ExecutorService executorService2 = this.f8463b.f8469a;
                final int i11 = 2;
                final Runnable runnable2 = this.f8464c;
                final N n3 = this.f8465d;
                executorService2.execute(new Runnable() { // from class: Jd.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i11) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e10) {
                                    n3.H(e10);
                                    throw e10;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e11) {
                                    n3.H(e11);
                                    return;
                                }
                            default:
                                Runnable runnable22 = runnable2;
                                N n32 = n3;
                                try {
                                    runnable22.run();
                                    n32.G(null);
                                    return;
                                } catch (Exception e12) {
                                    n32.H(e12);
                                    return;
                                }
                        }
                    }
                });
                break;
            default:
                ExecutorService executorService3 = this.f8463b.f8469a;
                final int i12 = 1;
                final Runnable runnable3 = this.f8464c;
                final N n10 = this.f8465d;
                executorService3.execute(new Runnable() { // from class: Jd.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i12) {
                            case 0:
                                try {
                                    runnable3.run();
                                    return;
                                } catch (Exception e10) {
                                    n10.H(e10);
                                    throw e10;
                                }
                            case 1:
                                try {
                                    runnable3.run();
                                    return;
                                } catch (Exception e11) {
                                    n10.H(e11);
                                    return;
                                }
                            default:
                                Runnable runnable22 = runnable3;
                                N n32 = n10;
                                try {
                                    runnable22.run();
                                    n32.G(null);
                                    return;
                                } catch (Exception e12) {
                                    n32.H(e12);
                                    return;
                                }
                        }
                    }
                });
                break;
        }
    }
}
