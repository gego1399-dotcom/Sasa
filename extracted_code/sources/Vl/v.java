package Vl;

import java.io.Closeable;
import java.io.RandomAccessFile;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;

/* loaded from: classes4.dex */
public final class v implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    public boolean f17192a;

    /* renamed from: b, reason: collision with root package name */
    public int f17193b;

    /* renamed from: c, reason: collision with root package name */
    public final ReentrantLock f17194c = new ReentrantLock();

    /* renamed from: d, reason: collision with root package name */
    public final RandomAccessFile f17195d;

    public v(RandomAccessFile randomAccessFile) {
        this.f17195d = randomAccessFile;
    }

    public final C1023n a(long j10) {
        ReentrantLock reentrantLock = this.f17194c;
        reentrantLock.lock();
        try {
            if (this.f17192a) {
                throw new IllegalStateException("closed");
            }
            this.f17193b++;
            reentrantLock.unlock();
            return new C1023n(this, j10);
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ReentrantLock reentrantLock = this.f17194c;
        reentrantLock.lock();
        try {
            if (this.f17192a) {
                return;
            }
            this.f17192a = true;
            if (this.f17193b != 0) {
                return;
            }
            Unit unit = Unit.INSTANCE;
            synchronized (this) {
                this.f17195d.close();
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final long size() {
        long length;
        ReentrantLock reentrantLock = this.f17194c;
        reentrantLock.lock();
        try {
            if (this.f17192a) {
                throw new IllegalStateException("closed");
            }
            Unit unit = Unit.INSTANCE;
            synchronized (this) {
                length = this.f17195d.length();
            }
            return length;
        } finally {
            reentrantLock.unlock();
        }
    }
}
