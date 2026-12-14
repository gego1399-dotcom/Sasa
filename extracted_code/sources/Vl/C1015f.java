package Vl;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: Vl.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1015f extends M {

    /* renamed from: h, reason: collision with root package name */
    public static final ReentrantLock f17144h;

    /* renamed from: i, reason: collision with root package name */
    public static final Condition f17145i;

    /* renamed from: j, reason: collision with root package name */
    public static final long f17146j;

    /* renamed from: k, reason: collision with root package name */
    public static final long f17147k;

    /* renamed from: l, reason: collision with root package name */
    public static C1015f f17148l;

    /* renamed from: e, reason: collision with root package name */
    public int f17149e;

    /* renamed from: f, reason: collision with root package name */
    public C1015f f17150f;

    /* renamed from: g, reason: collision with root package name */
    public long f17151g;

    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        f17144h = reentrantLock;
        Condition newCondition = reentrantLock.newCondition();
        Intrinsics.c(newCondition, "newCondition(...)");
        f17145i = newCondition;
        long millis = TimeUnit.SECONDS.toMillis(60L);
        f17146j = millis;
        f17147k = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    public final void i() {
        long j10 = this.f17131c;
        boolean z5 = this.f17129a;
        if (j10 != 0 || z5) {
            ReentrantLock reentrantLock = f17144h;
            reentrantLock.lock();
            try {
                if (this.f17149e != 0) {
                    throw new IllegalStateException("Unbalanced enter/exit");
                }
                this.f17149e = 1;
                x5.f.c(this, j10, z5);
                Unit unit = Unit.INSTANCE;
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    public final boolean j() {
        ReentrantLock reentrantLock = f17144h;
        reentrantLock.lock();
        try {
            int i10 = this.f17149e;
            this.f17149e = 0;
            if (i10 != 1) {
                return i10 == 2;
            }
            C1015f c1015f = f17148l;
            while (c1015f != null) {
                C1015f c1015f2 = c1015f.f17150f;
                if (c1015f2 == this) {
                    c1015f.f17150f = this.f17150f;
                    this.f17150f = null;
                    return false;
                }
                c1015f = c1015f2;
            }
            throw new IllegalStateException("node was not found in the queue");
        } finally {
            reentrantLock.unlock();
        }
    }

    public void k() {
    }
}
