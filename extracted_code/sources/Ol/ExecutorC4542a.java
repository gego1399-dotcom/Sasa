package ol;

import java.util.concurrent.Executor;

/* renamed from: ol.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ExecutorC4542a implements Executor {

    /* renamed from: a, reason: collision with root package name */
    public static final ExecutorC4542a f53609a = new ExecutorC4542a();

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }
}
