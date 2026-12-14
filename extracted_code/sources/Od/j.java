package Od;

import android.util.Log;
import androidx.room.I;
import de.C2951b;
import de.C2957h;
import de.F;
import de.M;
import ee.C3205c;
import ee.C3207e;
import ee.C3208f;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import tc.C4874j;

/* loaded from: classes3.dex */
public final class j implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11315a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f11316b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f11317c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f11318d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f11319e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f11320f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f11321g;

    public /* synthetic */ j(F f6, boolean z5, C2957h c2957h, Iterable iterable, long j10, Iterable iterable2, int i10) {
        this.f11315a = i10;
        this.f11321g = f6;
        this.f11316b = z5;
        this.f11318d = c2957h;
        this.f11319e = iterable;
        this.f11317c = j10;
        this.f11320f = iterable2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Ud.c cVar;
        String str;
        switch (this.f11315a) {
            case 0:
                Wd.d dVar = (Wd.d) this.f11320f;
                long j10 = this.f11317c;
                long j11 = j10 / 1000;
                l lVar = (l) this.f11321g;
                String e10 = lVar.e();
                if (e10 == null) {
                    Log.e("FirebaseCrashlytics", "Tried to write a fatal exception while no session was open.", null);
                    return I.Y0(null);
                }
                lVar.f11327c.o();
                Ud.c cVar2 = lVar.m;
                Throwable th2 = (Throwable) this.f11318d;
                Thread thread = (Thread) this.f11319e;
                cVar2.getClass();
                Log.isLoggable("FirebaseCrashlytics", 2);
                cVar2.q(th2, thread, "crash", new Qd.c(kotlin.collections.t.f50853a, e10, j11), true);
                try {
                    cVar = lVar.f11331g;
                    str = ".ae" + j10;
                    cVar.getClass();
                } catch (IOException e11) {
                    Log.w("FirebaseCrashlytics", "Could not create app exception marker file.", e11);
                }
                if (!new File((File) cVar.f16225d, str).createNewFile()) {
                    throw new IOException("Create new file failed.");
                }
                lVar.b(false, dVar, false);
                lVar.c(new e().f11303a, Boolean.valueOf(this.f11316b));
                return !lVar.f11326b.h() ? I.Y0(null) : ((C4874j) ((AtomicReference) dVar.f17994i).get()).f55147a.n(lVar.f11329e.f12446a, new Y.i(this, e10));
            case 1:
                le.r rVar = (le.r) this.f11320f;
                C2957h c2957h = (C2957h) this.f11318d;
                F f6 = (F) this.f11321g;
                boolean z5 = this.f11316b;
                long j12 = this.f11317c;
                if (z5) {
                    f6.f42346g.b(j12, c2957h, (le.r) this.f11319e);
                }
                M m = f6.f42341b;
                Long valueOf = Long.valueOf(j12);
                m.getClass();
                ge.k.c(j12 > ((Long) m.f42363c).longValue());
                ((ArrayList) m.f42362b).add(new de.I(j12, c2957h, rVar));
                m.f42361a = ((C2951b) m.f42361a).f(c2957h, rVar);
                m.f42363c = valueOf;
                return F.a(f6, new C3208f(C3207e.f44072d, c2957h, rVar));
            default:
                C2951b c2951b = (C2951b) this.f11320f;
                C2957h c2957h2 = (C2957h) this.f11318d;
                F f10 = (F) this.f11321g;
                boolean z6 = this.f11316b;
                long j13 = this.f11317c;
                if (z6) {
                    f10.f42346g.h(j13, (C2951b) this.f11319e, c2957h2);
                }
                M m6 = f10.f42341b;
                Long valueOf2 = Long.valueOf(j13);
                m6.getClass();
                ge.k.c(j13 > ((Long) m6.f42363c).longValue());
                ((ArrayList) m6.f42362b).add(new de.I(j13, c2951b, c2957h2));
                m6.f42361a = ((C2951b) m6.f42361a).n(c2957h2, c2951b);
                m6.f42363c = valueOf2;
                return F.a(f10, new C3205c(C3207e.f44072d, c2957h2, c2951b));
        }
    }

    public j(l lVar, long j10, Throwable th2, Thread thread, Wd.d dVar, boolean z5) {
        this.f11315a = 0;
        this.f11321g = lVar;
        this.f11317c = j10;
        this.f11318d = th2;
        this.f11319e = thread;
        this.f11320f = dVar;
        this.f11316b = z5;
    }
}
