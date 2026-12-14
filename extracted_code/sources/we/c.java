package We;

import Ye.q;
import android.content.Context;
import android.os.AsyncTask;
import ci.C1624g;
import ci.C1632k;
import com.google.android.gms.maps.model.CameraPosition;
import dc.C2914i0;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import jc.d;
import lc.f;

/* loaded from: classes3.dex */
public final class c implements jc.a, d, jc.b {

    /* renamed from: a, reason: collision with root package name */
    public final Ze.b f18006a;

    /* renamed from: b, reason: collision with root package name */
    public final Ze.a f18007b;

    /* renamed from: c, reason: collision with root package name */
    public final Ze.a f18008c;

    /* renamed from: d, reason: collision with root package name */
    public final Xe.d f18009d;

    /* renamed from: e, reason: collision with root package name */
    public Ye.a f18010e;

    /* renamed from: f, reason: collision with root package name */
    public final C2914i0 f18011f;

    /* renamed from: g, reason: collision with root package name */
    public CameraPosition f18012g;

    /* renamed from: h, reason: collision with root package name */
    public b f18013h;

    /* renamed from: i, reason: collision with root package name */
    public final ReentrantReadWriteLock f18014i = new ReentrantReadWriteLock();

    /* renamed from: j, reason: collision with root package name */
    public C1632k f18015j;

    /* renamed from: k, reason: collision with root package name */
    public C1632k f18016k;

    /* renamed from: l, reason: collision with root package name */
    public C1624g f18017l;

    public c(Context context, C2914i0 c2914i0, Ze.b bVar) {
        this.f18011f = c2914i0;
        this.f18006a = bVar;
        bVar.getClass();
        this.f18008c = new Ze.a(bVar);
        this.f18007b = new Ze.a(bVar);
        this.f18010e = new q(context, c2914i0, this);
        Xe.c cVar = new Xe.c(new Xe.b());
        Xe.d dVar = new Xe.d(5);
        dVar.f18325b = cVar;
        this.f18009d = dVar;
        this.f18013h = new b(this);
        this.f18010e.a();
    }

    public final void a() {
        ReentrantReadWriteLock reentrantReadWriteLock = this.f18014i;
        reentrantReadWriteLock.writeLock().lock();
        try {
            this.f18013h.cancel(true);
            b bVar = new b(this);
            this.f18013h = bVar;
            bVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, Float.valueOf(this.f18011f.k().f30692b));
        } finally {
            reentrantReadWriteLock.writeLock().unlock();
        }
    }

    @Override // jc.d
    public final boolean d(f fVar) {
        return this.f18006a.d(fVar);
    }

    @Override // jc.b
    public final void i(f fVar) {
        this.f18006a.i(fVar);
    }

    @Override // jc.a
    public final void onCameraIdle() {
        Ye.a aVar = this.f18010e;
        if (aVar instanceof jc.a) {
            ((jc.a) aVar).onCameraIdle();
        }
        C2914i0 c2914i0 = this.f18011f;
        c2914i0.k();
        Xe.d dVar = this.f18009d;
        dVar.getClass();
        dVar.getClass();
        CameraPosition cameraPosition = this.f18012g;
        if (cameraPosition == null || cameraPosition.f30692b != c2914i0.k().f30692b) {
            this.f18012g = c2914i0.k();
            a();
        }
    }
}
