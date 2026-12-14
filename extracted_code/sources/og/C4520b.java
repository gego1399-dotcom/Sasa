package og;

import android.media.MediaCodec;
import android.media.MediaFormat;
import f4.C3271a;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;
import mg.InterfaceC4255b;
import q9.j;
import qg.C4663a;
import rg.C4720a;

/* renamed from: og.b, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4520b extends MediaCodec.Callback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HandlerThreadC4522d f53505a;

    public C4520b(HandlerThreadC4522d handlerThreadC4522d) {
        this.f53505a = handlerThreadC4522d;
    }

    @Override // android.media.MediaCodec.Callback
    public final void onError(MediaCodec codec, MediaCodec.CodecException e10) {
        Intrinsics.d(codec, "codec");
        Intrinsics.d(e10, "e");
        this.f53505a.d(e10);
    }

    @Override // android.media.MediaCodec.Callback
    public final void onInputBufferAvailable(MediaCodec codec, int i10) {
        Intrinsics.d(codec, "codec");
        HandlerThreadC4522d handlerThreadC4522d = this.f53505a;
        handlerThreadC4522d.f53519l = i10;
        handlerThreadC4522d.e();
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputBufferAvailable(MediaCodec codec, int i10, MediaCodec.BufferInfo info) {
        ByteBuffer outputBuffer;
        Intrinsics.d(codec, "codec");
        Intrinsics.d(info, "info");
        HandlerThreadC4522d handlerThreadC4522d = this.f53505a;
        try {
            InterfaceC4255b interfaceC4255b = handlerThreadC4522d.f53515h;
            if (interfaceC4255b != null && info.size != 0 && ((!interfaceC4255b.d() || (info.flags & 2) == 0) && (outputBuffer = codec.getOutputBuffer(i10)) != null)) {
                if (interfaceC4255b.a()) {
                    C3271a c3271a = handlerThreadC4522d.f53511d;
                    byte[] bytes = interfaceC4255b.g(handlerThreadC4522d.m, outputBuffer, info);
                    c3271a.getClass();
                    Intrinsics.d(bytes, "bytes");
                    C4720a c4720a = ((C4663a) c3271a.f44542c).f54394b;
                    c4720a.getClass();
                    c4720a.f54613b.post(new j(3, c4720a, bytes));
                } else {
                    interfaceC4255b.e(handlerThreadC4522d.m, outputBuffer, info);
                }
            }
            codec.releaseOutputBuffer(i10, false);
            if ((info.flags & 4) != 0) {
                handlerThreadC4522d.f();
            }
        } catch (Exception e10) {
            handlerThreadC4522d.d(e10);
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputFormatChanged(MediaCodec codec, MediaFormat format) {
        Intrinsics.d(codec, "codec");
        Intrinsics.d(format, "format");
        HandlerThreadC4522d handlerThreadC4522d = this.f53505a;
        InterfaceC4255b interfaceC4255b = handlerThreadC4522d.f53515h;
        handlerThreadC4522d.m = interfaceC4255b != null ? interfaceC4255b.f(format) : -1;
        InterfaceC4255b interfaceC4255b2 = handlerThreadC4522d.f53515h;
        if (interfaceC4255b2 != null) {
            interfaceC4255b2.start();
        }
        format.toString();
    }
}
