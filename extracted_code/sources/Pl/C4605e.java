package pl;

import A.B;
import java.io.EOFException;

/* renamed from: pl.e, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4605e implements InterfaceC4609i {

    /* renamed from: a, reason: collision with root package name */
    public final C4603c f54042a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f54043b;

    /* renamed from: c, reason: collision with root package name */
    public final C4601a f54044c = new C4601a();

    public C4605e(C4603c c4603c) {
        this.f54042a = c4603c;
    }

    @Override // pl.InterfaceC4604d
    public final long U0(C4601a c4601a, long j10) {
        if (this.f54043b) {
            throw new IllegalStateException("Source is closed.");
        }
        if (j10 < 0) {
            throw new IllegalArgumentException(B.k(j10, "byteCount: ").toString());
        }
        C4601a c4601a2 = this.f54044c;
        if (c4601a2.f54034c == 0 && this.f54042a.U0(c4601a2, 8192L) == -1) {
            return -1L;
        }
        return c4601a2.U0(c4601a, Math.min(j10, c4601a2.f54034c));
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.f54043b) {
            return;
        }
        this.f54043b = true;
        this.f54042a.f54040e = true;
        C4601a c4601a = this.f54044c;
        c4601a.skip(c4601a.f54034c);
    }

    @Override // pl.InterfaceC4609i
    public final void n(long j10) {
        if (!request(j10)) {
            throw new EOFException(B.l("Source doesn't contain required number of bytes (", j10, ")."));
        }
    }

    @Override // pl.InterfaceC4609i
    public final boolean n1() {
        if (this.f54043b) {
            throw new IllegalStateException("Source is closed.");
        }
        C4601a c4601a = this.f54044c;
        return c4601a.n1() && this.f54042a.U0(c4601a, 8192L) == -1;
    }

    @Override // pl.InterfaceC4609i
    public final C4605e peek() {
        if (this.f54043b) {
            throw new IllegalStateException("Source is closed.");
        }
        return new C4605e(new C4603c(this));
    }

    @Override // pl.InterfaceC4609i
    public final byte readByte() {
        n(1L);
        return this.f54044c.readByte();
    }

    @Override // pl.InterfaceC4609i
    public final boolean request(long j10) {
        C4601a c4601a;
        if (this.f54043b) {
            throw new IllegalStateException("Source is closed.");
        }
        if (j10 < 0) {
            throw new IllegalArgumentException(B.k(j10, "byteCount: ").toString());
        }
        do {
            c4601a = this.f54044c;
            if (c4601a.f54034c >= j10) {
                return true;
            }
        } while (this.f54042a.U0(c4601a, 8192L) != -1);
        return false;
    }

    public final String toString() {
        return "buffered(" + this.f54042a + ')';
    }

    @Override // pl.InterfaceC4609i
    public final C4601a y() {
        return this.f54044c;
    }
}
