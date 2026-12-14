package T2;

import android.media.LoudnessCodecController$OnLoudnessCodecUpdateListener;
import android.media.MediaCodec;
import android.os.Bundle;

/* loaded from: classes.dex */
public final class h implements LoudnessCodecController$OnLoudnessCodecUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f15541a;

    public h(j jVar) {
        this.f15541a = jVar;
    }

    public final Bundle onLoudnessCodecUpdate(MediaCodec mediaCodec, Bundle bundle) {
        this.f15541a.f15545b.getClass();
        return bundle;
    }
}
