package Lm;

import Km.k;
import android.media.MediaPlayer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class b implements c {

    /* renamed from: a, reason: collision with root package name */
    public final a f9913a;

    public b(byte[] bArr) {
        this.f9913a = new a(bArr);
    }

    @Override // Lm.c
    public final void a(MediaPlayer mediaPlayer) {
        Intrinsics.d(mediaPlayer, "mediaPlayer");
        mediaPlayer.setDataSource(this.f9913a);
    }

    @Override // Lm.c
    public final void b(k kVar) {
        throw new IllegalStateException("Bytes sources are not supported on LOW_LATENCY mode yet.");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && Intrinsics.areEqual(this.f9913a, ((b) obj).f9913a);
    }

    public final int hashCode() {
        return this.f9913a.hashCode();
    }

    public final String toString() {
        return "BytesSource(dataSource=" + this.f9913a + ')';
    }
}
