package A2;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes.dex */
public interface p {

    /* renamed from: a, reason: collision with root package name */
    public static final ByteBuffer f573a = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    void flush();

    boolean i();

    boolean j();

    ByteBuffer k();

    void l(ByteBuffer byteBuffer);

    m m(m mVar);

    void n();

    default long o(long j10) {
        return j10;
    }

    void reset();
}
