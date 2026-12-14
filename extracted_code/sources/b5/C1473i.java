package b5;

import Vl.A;
import Vl.AbstractC1011b;
import Vl.E;
import Vl.InterfaceC1021l;
import Vl.p;
import com.google.android.gms.internal.auth.AbstractC2093y;
import java.io.Closeable;

/* renamed from: b5.i, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1473i extends AbstractC1474j {

    /* renamed from: a, reason: collision with root package name */
    public final A f22838a;

    /* renamed from: b, reason: collision with root package name */
    public final p f22839b;

    /* renamed from: c, reason: collision with root package name */
    public final String f22840c;

    /* renamed from: d, reason: collision with root package name */
    public final Closeable f22841d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f22842e;

    /* renamed from: f, reason: collision with root package name */
    public E f22843f;

    public C1473i(A a2, p pVar, String str, Closeable closeable) {
        this.f22838a = a2;
        this.f22839b = pVar;
        this.f22840c = str;
        this.f22841d = closeable;
    }

    @Override // b5.AbstractC1474j
    public final AbstractC2093y a() {
        return null;
    }

    @Override // b5.AbstractC1474j
    public final synchronized InterfaceC1021l b() {
        if (this.f22842e) {
            throw new IllegalStateException("closed");
        }
        E e10 = this.f22843f;
        if (e10 != null) {
            return e10;
        }
        E c2 = AbstractC1011b.c(this.f22839b.l(this.f22838a));
        this.f22843f = c2;
        return c2;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.f22842e = true;
        E e10 = this.f22843f;
        if (e10 != null) {
            n5.f.a(e10);
        }
        Closeable closeable = this.f22841d;
        if (closeable != null) {
            n5.f.a(closeable);
        }
    }
}
