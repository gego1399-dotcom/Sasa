package H2;

import android.media.MediaCodec;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public byte[] f6092a;

    /* renamed from: b, reason: collision with root package name */
    public byte[] f6093b;

    /* renamed from: c, reason: collision with root package name */
    public int f6094c;

    /* renamed from: d, reason: collision with root package name */
    public int[] f6095d;

    /* renamed from: e, reason: collision with root package name */
    public int[] f6096e;

    /* renamed from: f, reason: collision with root package name */
    public int f6097f;

    /* renamed from: g, reason: collision with root package name */
    public int f6098g;

    /* renamed from: h, reason: collision with root package name */
    public int f6099h;

    /* renamed from: i, reason: collision with root package name */
    public final MediaCodec.CryptoInfo f6100i;

    /* renamed from: j, reason: collision with root package name */
    public final Ae.d f6101j;

    public b() {
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.f6100i = cryptoInfo;
        Ae.d dVar = new Ae.d();
        dVar.f803a = cryptoInfo;
        dVar.f804b = new MediaCodec.CryptoInfo.Pattern(0, 0);
        this.f6101j = dVar;
    }
}
