package K2;

import android.media.AudioTrack;

/* loaded from: classes3.dex */
public final class C {

    /* renamed from: a, reason: collision with root package name */
    public final B f8800a;

    /* renamed from: b, reason: collision with root package name */
    public final int f8801b;

    /* renamed from: c, reason: collision with root package name */
    public final Fi.N f8802c;

    /* renamed from: d, reason: collision with root package name */
    public int f8803d;

    /* renamed from: e, reason: collision with root package name */
    public long f8804e;

    /* renamed from: f, reason: collision with root package name */
    public long f8805f;

    /* renamed from: g, reason: collision with root package name */
    public long f8806g;

    /* renamed from: h, reason: collision with root package name */
    public long f8807h;

    /* renamed from: i, reason: collision with root package name */
    public long f8808i;

    public C(AudioTrack audioTrack, Fi.N n) {
        this.f8800a = new B(audioTrack);
        this.f8801b = audioTrack.getSampleRate();
        this.f8802c = n;
        a(0);
    }

    public final void a(int i10) {
        this.f8803d = i10;
        if (i10 == 0) {
            this.f8806g = 0L;
            this.f8807h = -1L;
            this.f8808i = -9223372036854775807L;
            this.f8804e = System.nanoTime() / 1000;
            this.f8805f = 10000L;
            return;
        }
        if (i10 == 1) {
            this.f8805f = 10000L;
            return;
        }
        if (i10 == 2 || i10 == 3) {
            this.f8805f = 10000000L;
        } else {
            if (i10 != 4) {
                throw new IllegalStateException();
            }
            this.f8805f = 500000L;
        }
    }
}
