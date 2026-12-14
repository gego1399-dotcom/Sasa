package A2;

import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import java.util.Objects;
import z2.C5379e;

/* loaded from: classes3.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final int f547a;

    /* renamed from: b, reason: collision with root package name */
    public final AudioManager.OnAudioFocusChangeListener f548b;

    /* renamed from: c, reason: collision with root package name */
    public final Handler f549c;

    /* renamed from: d, reason: collision with root package name */
    public final C5379e f550d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f551e;

    /* renamed from: f, reason: collision with root package name */
    public final AudioFocusRequest f552f;

    public i(int i10, AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler, C5379e c5379e, boolean z5) {
        this.f547a = i10;
        this.f549c = handler;
        this.f550d = c5379e;
        this.f551e = z5;
        this.f548b = onAudioFocusChangeListener;
        this.f552f = new AudioFocusRequest.Builder(i10).setAudioAttributes(c5379e.a()).setWillPauseWhenDucked(z5).setOnAudioFocusChangeListener(onAudioFocusChangeListener, handler).build();
    }

    public final h a() {
        h hVar = new h();
        hVar.f542a = this.f547a;
        hVar.f543b = this.f548b;
        hVar.f544c = this.f549c;
        hVar.f545d = this.f550d;
        hVar.f546e = this.f551e;
        return hVar;
    }

    public final AudioFocusRequest b() {
        AudioFocusRequest audioFocusRequest = this.f552f;
        audioFocusRequest.getClass();
        return audioFocusRequest;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f547a == iVar.f547a && this.f551e == iVar.f551e && Objects.equals(this.f548b, iVar.f548b) && Objects.equals(this.f549c, iVar.f549c) && Objects.equals(this.f550d, iVar.f550d);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f547a), this.f548b, this.f549c, this.f550d, Boolean.valueOf(this.f551e));
    }
}
