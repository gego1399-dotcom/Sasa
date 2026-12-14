package Em;

import Vl.AbstractC1011b;
import Vl.InterfaceC1021l;
import java.io.IOException;

/* loaded from: classes.dex */
public final class A extends Gl.L {

    /* renamed from: b, reason: collision with root package name */
    public final Gl.L f4315b;

    /* renamed from: c, reason: collision with root package name */
    public final Vl.E f4316c;

    /* renamed from: d, reason: collision with root package name */
    public IOException f4317d;

    public A(Gl.L l10) {
        this.f4315b = l10;
        this.f4316c = AbstractC1011b.c(new C0320z(this, l10.c()));
    }

    @Override // Gl.L
    public final long a() {
        return this.f4315b.a();
    }

    @Override // Gl.L
    public final Gl.w b() {
        return this.f4315b.b();
    }

    @Override // Gl.L
    public final InterfaceC1021l c() {
        return this.f4316c;
    }

    @Override // Gl.L, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f4315b.close();
    }
}
