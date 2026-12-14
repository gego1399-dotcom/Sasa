package Gl;

import Vl.InterfaceC1021l;
import java.io.Closeable;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public abstract class L implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    public J f5872a;

    public abstract long a();

    public abstract w b();

    public abstract InterfaceC1021l c();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Hl.b.d(c());
    }

    public final String d() {
        Charset charset;
        InterfaceC1021l c2 = c();
        try {
            w b7 = b();
            if (b7 == null || (charset = b7.a(kotlin.text.a.f50919a)) == null) {
                charset = kotlin.text.a.f50919a;
            }
            String H12 = c2.H1(Hl.b.s(c2, charset));
            c2.close();
            return H12;
        } finally {
        }
    }
}
