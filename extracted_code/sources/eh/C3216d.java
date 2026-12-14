package eh;

import B5.Y;
import He.r;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: eh.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3216d implements InterfaceC3213a {

    /* renamed from: f, reason: collision with root package name */
    public static final long f44096f = TimeUnit.DAYS.toMillis(91);

    /* renamed from: a, reason: collision with root package name */
    public final r f44097a;

    /* renamed from: b, reason: collision with root package name */
    public final C3215c f44098b;

    /* renamed from: c, reason: collision with root package name */
    public final Function0 f44099c;

    /* renamed from: d, reason: collision with root package name */
    public final Function1 f44100d;

    /* renamed from: e, reason: collision with root package name */
    public final h f44101e;

    public C3216d(r rVar, C3215c c3215c, h hVar) {
        com.deliveryhero.perseus.di.a aVar = new com.deliveryhero.perseus.di.a(7);
        com.deliveryhero.adtechsdk.di.b bVar = new com.deliveryhero.adtechsdk.di.b(22);
        this.f44097a = rVar;
        this.f44098b = c3215c;
        this.f44099c = aVar;
        this.f44100d = bVar;
        this.f44101e = hVar;
    }

    @Override // eh.InterfaceC3213a
    public final void start() {
        this.f44100d.invoke(new Y(24, this));
    }

    @Override // eh.InterfaceC3213a
    public final void stop() {
    }
}
