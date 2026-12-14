package q9;

import D.C0230c;
import D.I;
import kotlin.jvm.internal.Intrinsics;
import nf.C4430a;
import r9.C4711i;
import u8.C4910c;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: k, reason: collision with root package name */
    public static final c f54319k = new c("Payment authentication cancelled by user", "Payment authentication challenge dismissed", "3DS challenge requires an Activity context. Ensure the SDK is initialised with an Activity or a context that wraps an Activity (e.g. Fragment's requireContext()), not Application or Service context.", "Payment authentication could not be started. Please try again. If the problem persists, contact support.");

    /* renamed from: l, reason: collision with root package name */
    public static final c f54320l = new c("User cancelled the redirect flow.", "Redirect flow was dismissed before completion.", "Redirect requires an Activity Context — wrap your call in an Activity-scoped context.", "The payment redirect could not be started. Please try again. If the problem persists, contact support.");

    /* renamed from: a, reason: collision with root package name */
    public final I f54321a;

    /* renamed from: b, reason: collision with root package name */
    public final K8.c f54322b;

    /* renamed from: c, reason: collision with root package name */
    public final C0230c f54323c;

    /* renamed from: d, reason: collision with root package name */
    public final m9.g f54324d;

    /* renamed from: e, reason: collision with root package name */
    public final C4430a f54325e;

    /* renamed from: f, reason: collision with root package name */
    public final C4430a f54326f;

    /* renamed from: g, reason: collision with root package name */
    public final C4430a f54327g;

    /* renamed from: h, reason: collision with root package name */
    public final C4711i f54328h;

    /* renamed from: i, reason: collision with root package name */
    public final int f54329i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f54330j;

    public d(I i10, C4910c logger, C0230c c0230c, C4711i c4711i, int i11, boolean z5) {
        m9.g gVar = new m9.g(logger);
        C4430a c4430a = new C4430a(22);
        C4430a c4430a2 = new C4430a(23);
        C4430a c4430a3 = new C4430a(26);
        Intrinsics.d(logger, "logger");
        this.f54321a = i10;
        this.f54322b = logger;
        this.f54323c = c0230c;
        this.f54324d = gVar;
        this.f54325e = c4430a;
        this.f54326f = c4430a2;
        this.f54327g = c4430a3;
        this.f54328h = c4711i;
        this.f54329i = i11;
        this.f54330j = z5;
    }
}
