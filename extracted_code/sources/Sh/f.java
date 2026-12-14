package Sh;

import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public interface f {
    void a(String str, d dVar);

    default io.sentry.hints.j b() {
        return i(new m());
    }

    void c(String str, d dVar, io.sentry.hints.j jVar);

    void e(ByteBuffer byteBuffer, String str);

    void f(String str, ByteBuffer byteBuffer, e eVar);

    io.sentry.hints.j i(m mVar);
}
