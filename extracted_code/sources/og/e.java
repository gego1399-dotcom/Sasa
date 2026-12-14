package og;

import android.media.MediaCodec;
import android.media.MediaFormat;
import f4.C3271a;
import java.nio.ByteBuffer;
import kg.C4044d;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.k;
import mg.InterfaceC4255b;
import q9.j;
import qg.C4663a;
import rg.C4720a;

/* loaded from: classes4.dex */
public final class e implements InterfaceC4519a {

    /* renamed from: a, reason: collision with root package name */
    public final MediaFormat f53521a;

    /* renamed from: b, reason: collision with root package name */
    public final C3271a f53522b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f53523c;

    /* renamed from: d, reason: collision with root package name */
    public final MediaCodec.BufferInfo f53524d;

    /* renamed from: e, reason: collision with root package name */
    public int f53525e;

    /* renamed from: f, reason: collision with root package name */
    public final InterfaceC4255b f53526f;

    /* renamed from: g, reason: collision with root package name */
    public final int f53527g;

    /* renamed from: h, reason: collision with root package name */
    public final int f53528h;

    /* renamed from: i, reason: collision with root package name */
    public long f53529i;

    public e(C4044d c4044d, k kVar, MediaFormat mediaFormat, C3271a c3271a) {
        Intrinsics.d(mediaFormat, "mediaFormat");
        this.f53521a = mediaFormat;
        this.f53522b = c3271a;
        this.f53524d = new MediaCodec.BufferInfo();
        this.f53525e = -1;
        this.f53526f = kVar.B(c4044d.f50684a);
        this.f53527g = mediaFormat.getInteger("x-frame-size-in-bytes");
        this.f53528h = mediaFormat.getInteger("sample-rate");
    }

    @Override // og.InterfaceC4519a
    public final void a() {
        if (this.f53523c) {
            this.f53523c = false;
            this.f53526f.stop();
        }
    }

    @Override // og.InterfaceC4519a
    public final void b(byte[] bArr) {
        if (this.f53523c) {
            ByteBuffer wrap = ByteBuffer.wrap(bArr);
            int remaining = wrap.remaining() / this.f53527g;
            int position = wrap.position();
            MediaCodec.BufferInfo bufferInfo = this.f53524d;
            bufferInfo.offset = position;
            bufferInfo.size = wrap.limit();
            bufferInfo.presentationTimeUs = (this.f53529i * 1000000) / this.f53528h;
            InterfaceC4255b interfaceC4255b = this.f53526f;
            if (interfaceC4255b.a()) {
                int i10 = this.f53525e;
                Intrinsics.checkNotNull(wrap);
                byte[] bytes = interfaceC4255b.g(i10, wrap, bufferInfo);
                Intrinsics.d(bytes, "bytes");
                C4720a c4720a = ((C4663a) this.f53522b.f44542c).f54394b;
                c4720a.getClass();
                c4720a.f54613b.post(new j(3, c4720a, bytes));
            } else {
                int i11 = this.f53525e;
                Intrinsics.checkNotNull(wrap);
                interfaceC4255b.e(i11, wrap, bufferInfo);
            }
            this.f53529i += remaining;
        }
    }

    @Override // og.InterfaceC4519a
    public final void c() {
        if (this.f53523c) {
            return;
        }
        MediaFormat mediaFormat = this.f53521a;
        InterfaceC4255b interfaceC4255b = this.f53526f;
        this.f53525e = interfaceC4255b.f(mediaFormat);
        interfaceC4255b.start();
        this.f53523c = true;
    }
}
