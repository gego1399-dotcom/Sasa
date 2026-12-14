package v1;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class n implements Executor {

    /* renamed from: a, reason: collision with root package name */
    public static final n f56606a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ n[] f56607b;

    static {
        n nVar = new n("INSTANCE", 0);
        f56606a = nVar;
        f56607b = new n[]{nVar};
    }

    public static n valueOf(String str) {
        return (n) Enum.valueOf(n.class, str);
    }

    public static n[] values() {
        return (n[]) f56607b.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "DirectExecutor";
    }
}
