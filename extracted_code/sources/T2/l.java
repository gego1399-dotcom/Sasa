package T2;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import i3.C3674j;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public interface l {
    void a(int i10, H2.b bVar, long j10, int i11);

    void b(Bundle bundle);

    void c(int i10, int i11, int i12, long j10);

    MediaFormat d();

    void e();

    void f(int i10);

    void flush();

    ByteBuffer g(int i10);

    void h(Surface surface);

    default void i(p pVar) {
        pVar.run();
    }

    default boolean j(P2.u uVar) {
        return false;
    }

    void k(int i10);

    void l(C3674j c3674j, Handler handler);

    void m(int i10, long j10);

    int n();

    int o(MediaCodec.BufferInfo bufferInfo);

    ByteBuffer p(int i10);

    void q(ArrayList arrayList);

    void r(ArrayList arrayList);

    void release();
}
