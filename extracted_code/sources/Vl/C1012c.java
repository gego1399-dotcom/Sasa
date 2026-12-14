package Vl;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;

/* renamed from: Vl.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1012c extends Thread {
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        ReentrantLock reentrantLock;
        C1015f d7;
        while (true) {
            try {
                ReentrantLock reentrantLock2 = C1015f.f17144h;
                reentrantLock = C1015f.f17144h;
                reentrantLock.lock();
                try {
                    d7 = x5.f.d();
                } finally {
                    reentrantLock.unlock();
                }
            } catch (InterruptedException unused) {
                continue;
            }
            if (d7 == C1015f.f17148l) {
                C1015f.f17148l = null;
                return;
            }
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
            if (d7 != null) {
                d7.k();
            }
        }
    }
}
