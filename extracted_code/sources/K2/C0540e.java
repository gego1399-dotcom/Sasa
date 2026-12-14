package K2;

import C2.C0223p;
import android.content.Context;
import android.media.AudioDeviceInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.provider.Settings;
import z2.C5379e;

/* renamed from: K2.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0540e {

    /* renamed from: a, reason: collision with root package name */
    public final Context f8977a;

    /* renamed from: b, reason: collision with root package name */
    public final B5.K f8978b;

    /* renamed from: c, reason: collision with root package name */
    public final Handler f8979c;

    /* renamed from: d, reason: collision with root package name */
    public final C0538c f8980d;

    /* renamed from: e, reason: collision with root package name */
    public final C2.v f8981e;

    /* renamed from: f, reason: collision with root package name */
    public final C0539d f8982f;

    /* renamed from: g, reason: collision with root package name */
    public C0537b f8983g;

    /* renamed from: h, reason: collision with root package name */
    public AudioDeviceInfo f8984h;

    /* renamed from: i, reason: collision with root package name */
    public C5379e f8985i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f8986j;

    public C0540e(Context context, B5.K k10, C5379e c5379e, AudioDeviceInfo audioDeviceInfo) {
        Context applicationContext = context.getApplicationContext();
        this.f8977a = applicationContext;
        this.f8978b = k10;
        this.f8985i = c5379e;
        this.f8984h = audioDeviceInfo;
        Handler r5 = C2.P.r(null);
        this.f8979c = r5;
        this.f8980d = new C0538c(this);
        this.f8981e = new C2.v(1, this);
        C0537b c0537b = C0537b.f8968c;
        String str = Build.MANUFACTURER;
        Uri uriFor = (str.equals("Amazon") || str.equals("Xiaomi")) ? Settings.Global.getUriFor("external_surround_sound_enabled") : null;
        this.f8982f = uriFor != null ? new C0539d(this, r5, applicationContext.getContentResolver(), uriFor) : null;
    }

    public final void a(C0537b c0537b) {
        if (!this.f8986j || c0537b.equals(this.f8983g)) {
            return;
        }
        this.f8983g = c0537b;
        I i10 = (I) this.f8978b.f1509b;
        i10.f();
        C0537b c0537b2 = i10.f8837g;
        if (c0537b2 == null || c0537b.equals(c0537b2)) {
            return;
        }
        i10.f8837g = c0537b;
        C0223p c0223p = i10.f8835e;
        if (c0223p != null) {
            c0223p.e(-1, new D(4));
        }
    }
}
