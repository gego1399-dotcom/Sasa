package K2;

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;

/* renamed from: K2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0538c extends AudioDeviceCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0540e f8973a;

    public C0538c(C0540e c0540e) {
        this.f8973a = c0540e;
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        C0540e c0540e = this.f8973a;
        c0540e.a(C0537b.c(c0540e.f8977a, c0540e.f8985i, c0540e.f8984h));
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        C0540e c0540e = this.f8973a;
        if (C2.P.m(audioDeviceInfoArr, c0540e.f8984h)) {
            c0540e.f8984h = null;
        }
        c0540e.a(C0537b.c(c0540e.f8977a, c0540e.f8985i, c0540e.f8984h));
    }
}
