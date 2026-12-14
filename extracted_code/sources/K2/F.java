package K2;

import android.media.AudioTrack;
import android.media.AudioTrack$StreamEventCallback;

/* loaded from: classes3.dex */
public final class F extends AudioTrack$StreamEventCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ G f8811a;

    public F(G g8) {
        this.f8811a = g8;
    }

    public final void onDataRequest(AudioTrack audioTrack, int i10) {
        this.f8811a.f8814c.f8826i.e(-1, new D(2));
    }

    public final void onPresentationEnded(AudioTrack audioTrack) {
        this.f8811a.f8814c.f8826i.e(-1, new D(3));
    }

    public final void onTearDown(AudioTrack audioTrack) {
        this.f8811a.f8814c.f8826i.e(-1, new D(2));
    }
}
