package i2;

import java.nio.ByteBuffer;
import java.util.ConcurrentModificationException;
import kotlin.jvm.internal.Intrinsics;
import xe.C5200d;
import xj.C5222f;

/* renamed from: i2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3656c {

    /* renamed from: a, reason: collision with root package name */
    public int f46659a;

    /* renamed from: b, reason: collision with root package name */
    public int f46660b;

    /* renamed from: c, reason: collision with root package name */
    public int f46661c;

    /* renamed from: d, reason: collision with root package name */
    public Object f46662d;

    public AbstractC3656c() {
        if (C5200d.f57517b == null) {
            C5200d.f57517b = new C5200d(13);
        }
    }

    public int a(int i10) {
        if (i10 < this.f46661c) {
            return ((ByteBuffer) this.f46662d).getShort(this.f46660b + i10);
        }
        return 0;
    }

    public void b() {
        if (((C5222f) this.f46662d).f57675h != this.f46661c) {
            throw new ConcurrentModificationException();
        }
    }

    public void c() {
        while (true) {
            int i10 = this.f46659a;
            C5222f c5222f = (C5222f) this.f46662d;
            if (i10 >= c5222f.f57673f || c5222f.f57670c[i10] >= 0) {
                return;
            } else {
                this.f46659a = i10 + 1;
            }
        }
    }

    public boolean hasNext() {
        return this.f46659a < ((C5222f) this.f46662d).f57673f;
    }

    public void remove() {
        C5222f c5222f = (C5222f) this.f46662d;
        b();
        if (this.f46660b == -1) {
            throw new IllegalStateException("Call next() before removing element from the iterator.");
        }
        c5222f.c();
        c5222f.l(this.f46660b);
        this.f46660b = -1;
        this.f46661c = c5222f.f57675h;
    }

    public AbstractC3656c(C5222f map) {
        Intrinsics.d(map, "map");
        this.f46662d = map;
        this.f46660b = -1;
        this.f46661c = map.f57675h;
        c();
    }
}
