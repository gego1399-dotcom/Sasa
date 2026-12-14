package I2;

import java.util.Locale;

/* renamed from: I2.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0486d {

    /* renamed from: a, reason: collision with root package name */
    public int f7173a;

    /* renamed from: b, reason: collision with root package name */
    public int f7174b;

    /* renamed from: c, reason: collision with root package name */
    public int f7175c;

    /* renamed from: d, reason: collision with root package name */
    public int f7176d;

    /* renamed from: e, reason: collision with root package name */
    public int f7177e;

    /* renamed from: f, reason: collision with root package name */
    public int f7178f;

    /* renamed from: g, reason: collision with root package name */
    public int f7179g;

    /* renamed from: h, reason: collision with root package name */
    public int f7180h;

    /* renamed from: i, reason: collision with root package name */
    public int f7181i;

    /* renamed from: j, reason: collision with root package name */
    public int f7182j;

    /* renamed from: k, reason: collision with root package name */
    public long f7183k;

    /* renamed from: l, reason: collision with root package name */
    public int f7184l;

    public final String toString() {
        int i10 = this.f7173a;
        int i11 = this.f7174b;
        int i12 = this.f7175c;
        int i13 = this.f7176d;
        int i14 = this.f7177e;
        int i15 = this.f7178f;
        int i16 = this.f7179g;
        int i17 = this.f7180h;
        int i18 = this.f7181i;
        int i19 = this.f7182j;
        long j10 = this.f7183k;
        int i20 = this.f7184l;
        String str = C2.P.f2293a;
        Locale locale = Locale.US;
        StringBuilder k10 = j0.f.k(i10, i11, "DecoderCounters {\n decoderInits=", ",\n decoderReleases=", "\n queuedInputBuffers=");
        A.B.w(k10, i12, "\n skippedInputBuffers=", i13, "\n renderedOutputBuffers=");
        A.B.w(k10, i14, "\n skippedOutputBuffers=", i15, "\n droppedBuffers=");
        A.B.w(k10, i16, "\n droppedInputBuffers=", i17, "\n maxConsecutiveDroppedBuffers=");
        A.B.w(k10, i18, "\n droppedToKeyframeEvents=", i19, "\n totalVideoFrameProcessingOffsetUs=");
        k10.append(j10);
        k10.append("\n videoFrameProcessingOffsetCount=");
        k10.append(i20);
        k10.append("\n}");
        return k10.toString();
    }
}
