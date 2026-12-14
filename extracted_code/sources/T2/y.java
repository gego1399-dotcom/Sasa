package T2;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import i3.C3674j;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class y implements l {

    /* renamed from: a, reason: collision with root package name */
    public final MediaCodec f15642a;

    /* renamed from: b, reason: collision with root package name */
    public final j f15643b;

    public y(MediaCodec mediaCodec, j jVar) {
        this.f15642a = mediaCodec;
        this.f15643b = jVar;
        if (Build.VERSION.SDK_INT < 35 || jVar == null) {
            return;
        }
        jVar.a(mediaCodec);
    }

    @Override // T2.l
    public final void a(int i10, H2.b bVar, long j10, int i11) {
        this.f15642a.queueSecureInputBuffer(i10, 0, bVar.f6100i, j10, i11);
    }

    @Override // T2.l
    public final void b(Bundle bundle) {
        this.f15642a.setParameters(bundle);
    }

    @Override // T2.l
    public final void c(int i10, int i11, int i12, long j10) {
        this.f15642a.queueInputBuffer(i10, 0, i11, j10, i12);
    }

    @Override // T2.l
    public final MediaFormat d() {
        return this.f15642a.getOutputFormat();
    }

    @Override // T2.l
    public final void e() {
        this.f15642a.detachOutputSurface();
    }

    @Override // T2.l
    public final void f(int i10) {
        this.f15642a.setVideoScalingMode(i10);
    }

    @Override // T2.l
    public final void flush() {
        this.f15642a.flush();
    }

    @Override // T2.l
    public final ByteBuffer g(int i10) {
        return this.f15642a.getInputBuffer(i10);
    }

    @Override // T2.l
    public final void h(Surface surface) {
        this.f15642a.setOutputSurface(surface);
    }

    @Override // T2.l
    public final void k(int i10) {
        this.f15642a.releaseOutputBuffer(i10, false);
    }

    @Override // T2.l
    public final void l(C3674j c3674j, Handler handler) {
        this.f15642a.setOnFrameRenderedListener(new a(this, c3674j, 1), handler);
    }

    @Override // T2.l
    public final void m(int i10, long j10) {
        this.f15642a.releaseOutputBuffer(i10, j10);
    }

    @Override // T2.l
    public final int n() {
        return this.f15642a.dequeueInputBuffer(0L);
    }

    @Override // T2.l
    public final int o(MediaCodec.BufferInfo bufferInfo) {
        int dequeueOutputBuffer;
        do {
            dequeueOutputBuffer = this.f15642a.dequeueOutputBuffer(bufferInfo, 0L);
        } while (dequeueOutputBuffer == -3);
        return dequeueOutputBuffer;
    }

    @Override // T2.l
    public final ByteBuffer p(int i10) {
        return this.f15642a.getOutputBuffer(i10);
    }

    @Override // T2.l
    public final void q(ArrayList arrayList) {
        this.f15642a.subscribeToVendorParameters(arrayList);
    }

    @Override // T2.l
    public final void r(ArrayList arrayList) {
        this.f15642a.unsubscribeFromVendorParameters(arrayList);
    }

    @Override // T2.l
    public final void release() {
        j jVar = this.f15643b;
        MediaCodec mediaCodec = this.f15642a;
        try {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 30 && i10 < 33) {
                mediaCodec.stop();
            }
            if (i10 >= 35 && jVar != null) {
                jVar.c(mediaCodec);
            }
            mediaCodec.release();
        } catch (Throwable th2) {
            if (Build.VERSION.SDK_INT >= 35 && jVar != null) {
                jVar.c(mediaCodec);
            }
            mediaCodec.release();
            throw th2;
        }
    }
}
