package A2;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes.dex */
public abstract class q implements p {

    /* renamed from: b, reason: collision with root package name */
    public m f574b;

    /* renamed from: c, reason: collision with root package name */
    public m f575c;

    /* renamed from: d, reason: collision with root package name */
    public m f576d;

    /* renamed from: e, reason: collision with root package name */
    public m f577e;

    /* renamed from: f, reason: collision with root package name */
    public ByteBuffer f578f;

    /* renamed from: g, reason: collision with root package name */
    public ByteBuffer f579g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f580h;

    public q() {
        ByteBuffer byteBuffer = p.f573a;
        this.f578f = byteBuffer;
        this.f579g = byteBuffer;
        m mVar = m.f566e;
        this.f576d = mVar;
        this.f577e = mVar;
        this.f574b = mVar;
        this.f575c = mVar;
    }

    public abstract m a(m mVar);

    public void b() {
    }

    public void c() {
    }

    public void d() {
    }

    public final ByteBuffer e(int i10) {
        if (this.f578f.capacity() < i10) {
            this.f578f = ByteBuffer.allocateDirect(i10).order(ByteOrder.nativeOrder());
        } else {
            this.f578f.clear();
        }
        ByteBuffer byteBuffer = this.f578f;
        this.f579g = byteBuffer;
        return byteBuffer;
    }

    @Override // A2.p
    public final void flush() {
        this.f579g = p.f573a;
        this.f580h = false;
        this.f574b = this.f576d;
        this.f575c = this.f577e;
        b();
    }

    @Override // A2.p
    public boolean i() {
        return this.f577e != m.f566e;
    }

    @Override // A2.p
    public boolean j() {
        return this.f580h && this.f579g == p.f573a;
    }

    @Override // A2.p
    public ByteBuffer k() {
        ByteBuffer byteBuffer = this.f579g;
        this.f579g = p.f573a;
        return byteBuffer;
    }

    @Override // A2.p
    public final m m(m mVar) {
        this.f576d = mVar;
        this.f577e = a(mVar);
        return i() ? this.f577e : m.f566e;
    }

    @Override // A2.p
    public final void n() {
        this.f580h = true;
        c();
    }

    @Override // A2.p
    public final void reset() {
        ByteBuffer byteBuffer = p.f573a;
        this.f579g = byteBuffer;
        this.f580h = false;
        this.f578f = byteBuffer;
        m mVar = m.f566e;
        this.f576d = mVar;
        this.f577e = mVar;
        this.f574b = mVar;
        this.f575c = mVar;
        d();
    }
}
