package X4;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class k implements Executor {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18281a;

    /* renamed from: b, reason: collision with root package name */
    public final Executor f18282b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayDeque f18283c;

    /* renamed from: d, reason: collision with root package name */
    public Runnable f18284d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f18285e;

    public k(Executor executor, int i10) {
        this.f18281a = i10;
        switch (i10) {
            case 1:
                Intrinsics.d(executor, "executor");
                this.f18282b = executor;
                this.f18283c = new ArrayDeque();
                this.f18285e = new Object();
                break;
            default:
                this.f18282b = executor;
                this.f18283c = new ArrayDeque();
                this.f18285e = new Object();
                break;
        }
    }

    public final void a() {
        switch (this.f18281a) {
            case 0:
                Runnable runnable = (Runnable) this.f18283c.poll();
                this.f18284d = runnable;
                if (runnable != null) {
                    this.f18282b.execute(runnable);
                    return;
                }
                return;
            default:
                synchronized (this.f18285e) {
                    try {
                        Object poll = this.f18283c.poll();
                        Runnable runnable2 = (Runnable) poll;
                        this.f18284d = runnable2;
                        if (poll != null) {
                            this.f18282b.execute(runnable2);
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return;
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable command) {
        switch (this.f18281a) {
            case 0:
                synchronized (this.f18285e) {
                    try {
                        this.f18283c.add(new Eb.h(5, this, command));
                        if (this.f18284d == null) {
                            a();
                        }
                    } finally {
                    }
                }
                return;
            default:
                Intrinsics.d(command, "command");
                synchronized (this.f18285e) {
                    try {
                        this.f18283c.offer(new A2.j(19, command, this));
                        if (this.f18284d == null) {
                            a();
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return;
        }
    }
}
