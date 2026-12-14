package T2;

import android.media.MediaCodec;

/* loaded from: classes3.dex */
public class q extends Exception {

    /* renamed from: a, reason: collision with root package name */
    public final String f15563a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f15564b;

    /* renamed from: c, reason: collision with root package name */
    public final o f15565c;

    /* renamed from: d, reason: collision with root package name */
    public final String f15566d;

    public q(androidx.media3.common.b bVar, v vVar, boolean z5, int i10) {
        this("Decoder init failed: [" + i10 + "], " + bVar, vVar, bVar.n, z5, null, "androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_" + (i10 < 0 ? "neg_" : "") + Math.abs(i10));
    }

    public static q a(q qVar) {
        return new q(qVar.getMessage(), qVar.getCause(), qVar.f15563a, qVar.f15564b, qVar.f15565c, qVar.f15566d);
    }

    public q(androidx.media3.common.b bVar, Exception exc, boolean z5, o oVar) {
        this("Decoder init failed: " + oVar.f15548a + ", " + bVar, exc, bVar.n, z5, oVar, exc instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) exc).getDiagnosticInfo() : null);
    }

    public q(String str, Throwable th2, String str2, boolean z5, o oVar, String str3) {
        super(str, th2);
        this.f15563a = str2;
        this.f15564b = z5;
        this.f15565c = oVar;
        this.f15566d = str3;
    }
}
