package h2;

import Em.X;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: classes.dex */
public final class l extends za.f {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ za.f f46096c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ThreadPoolExecutor f46097d;

    public l(za.f fVar, ThreadPoolExecutor threadPoolExecutor) {
        super(17);
        this.f46096c = fVar;
        this.f46097d = threadPoolExecutor;
    }

    @Override // za.f
    public final void o0(Throwable th2) {
        ThreadPoolExecutor threadPoolExecutor = this.f46097d;
        try {
            this.f46096c.o0(th2);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // za.f
    public final void p0(X x10) {
        ThreadPoolExecutor threadPoolExecutor = this.f46097d;
        try {
            this.f46096c.p0(x10);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
