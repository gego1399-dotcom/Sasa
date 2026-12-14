package r9;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import o2.C4479d;
import rk.C4745q;
import v.o;

/* renamed from: r9.i, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4711i {

    /* renamed from: a, reason: collision with root package name */
    public final Context f54544a;

    /* renamed from: b, reason: collision with root package name */
    public o f54545b;

    /* renamed from: c, reason: collision with root package name */
    public C4745q f54546c;

    /* renamed from: d, reason: collision with root package name */
    public C4709g f54547d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f54548e;

    /* renamed from: f, reason: collision with root package name */
    public volatile kotlin.jvm.internal.i f54549f;

    /* renamed from: g, reason: collision with root package name */
    public final C4710h f54550g;

    /* renamed from: h, reason: collision with root package name */
    public final C4479d f54551h;

    public C4711i(Context context) {
        Context applicationContext = context.getApplicationContext();
        Intrinsics.c(applicationContext, "getApplicationContext(...)");
        this.f54544a = applicationContext;
        this.f54550g = new C4710h(this);
        this.f54551h = new C4479d(12, this);
    }

    public final void a() {
        if (this.f54548e) {
            C4709g c4709g = this.f54547d;
            if (c4709g != null) {
                try {
                    this.f54544a.unbindService(c4709g);
                } catch (Exception unused) {
                }
            }
            this.f54545b = null;
            this.f54546c = null;
            this.f54547d = null;
            this.f54548e = false;
            this.f54549f = null;
        }
    }
}
