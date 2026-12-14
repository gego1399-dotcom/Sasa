package A2;

import android.media.AudioManager;
import android.os.Handler;
import z2.C5379e;

/* loaded from: classes3.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public int f542a;

    /* renamed from: b, reason: collision with root package name */
    public AudioManager.OnAudioFocusChangeListener f543b;

    /* renamed from: c, reason: collision with root package name */
    public Handler f544c;

    /* renamed from: d, reason: collision with root package name */
    public C5379e f545d = C5379e.f58880c;

    /* renamed from: e, reason: collision with root package name */
    public boolean f546e;

    public h(int i10) {
        this.f542a = i10;
    }

    public final i a() {
        AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = this.f543b;
        if (onAudioFocusChangeListener == null) {
            throw new IllegalStateException("Can't build an AudioFocusRequestCompat instance without a listener");
        }
        int i10 = this.f542a;
        Handler handler = this.f544c;
        handler.getClass();
        return new i(i10, onAudioFocusChangeListener, handler, this.f545d, this.f546e);
    }

    public final void b(C5379e c5379e) {
        c5379e.getClass();
        this.f545d = c5379e;
    }

    public final void c(e eVar, Handler handler) {
        handler.getClass();
        this.f543b = eVar;
        this.f544c = handler;
    }

    public final void d(boolean z5) {
        this.f546e = z5;
    }
}
