package V2;

import java.util.concurrent.Executor;
import r.C4674a;

/* loaded from: classes.dex */
public final /* synthetic */ class w implements Executor {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16536a;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f16536a) {
            case 0:
                runnable.run();
                break;
            default:
                C4674a.Z().f54419b.f54422c.execute(runnable);
                break;
        }
    }
}
