package androidx.appcompat.widget;

import h2.AbstractC3541g;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public final class W0 extends AbstractC3541g {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f20462a;

    public W0(SwitchCompat switchCompat) {
        this.f20462a = new WeakReference(switchCompat);
    }

    @Override // h2.AbstractC3541g
    public final void a() {
        SwitchCompat switchCompat = (SwitchCompat) this.f20462a.get();
        if (switchCompat != null) {
            switchCompat.onEmojiCompatInitializedForSwitchText();
        }
    }

    @Override // h2.AbstractC3541g
    public final void b() {
        SwitchCompat switchCompat = (SwitchCompat) this.f20462a.get();
        if (switchCompat != null) {
            switchCompat.onEmojiCompatInitializedForSwitchText();
        }
    }
}
