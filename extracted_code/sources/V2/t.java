package V2;

import C2.P;
import F2.InterfaceC0374g;
import android.net.Uri;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import z2.C5395v;
import z2.C5398y;

/* loaded from: classes3.dex */
public final class t implements p {

    /* renamed from: a, reason: collision with root package name */
    public final Executor f16523a;

    /* renamed from: b, reason: collision with root package name */
    public final F2.l f16524b;

    /* renamed from: c, reason: collision with root package name */
    public final G2.f f16525c;

    /* renamed from: d, reason: collision with root package name */
    public final G2.l f16526d;

    /* renamed from: e, reason: collision with root package name */
    public m f16527e;

    /* renamed from: f, reason: collision with root package name */
    public volatile s f16528f;

    /* renamed from: g, reason: collision with root package name */
    public volatile boolean f16529g;

    public t(C5398y c5398y, G2.e eVar, Executor executor, long j10, long j11) {
        this.f16523a = executor;
        C5395v c5395v = c5398y.f58972b;
        c5395v.getClass();
        Map map = Collections.EMPTY_MAP;
        Uri uri = c5395v.f58964a;
        String str = c5395v.f58967d;
        P4.y.s(uri, "The uri must be set.");
        F2.l lVar = new F2.l(uri, 0L, 1, null, map, j10, j11, str, 4);
        this.f16524b = lVar;
        InterfaceC0374g interfaceC0374g = eVar.f5476d;
        G2.f b7 = eVar.b(interfaceC0374g != null ? interfaceC0374g.a() : null, 1);
        this.f16525c = b7;
        this.f16526d = new G2.l(b7, lVar, null, new Ch.d(29, this));
    }

    @Override // V2.p
    public final void a(m mVar) {
        this.f16527e = mVar;
        try {
            if (!this.f16529g) {
                this.f16528f = new s(this);
                this.f16523a.execute(this.f16528f);
                try {
                    this.f16528f.get();
                } catch (ExecutionException e10) {
                    Throwable cause = e10.getCause();
                    cause.getClass();
                    if (cause instanceof IOException) {
                        throw ((IOException) cause);
                    }
                    String str = P.f2293a;
                    throw cause;
                }
            }
        } finally {
            s sVar = this.f16528f;
            sVar.getClass();
            sVar.a();
        }
    }

    @Override // V2.p
    public final void cancel() {
        this.f16529g = true;
        s sVar = this.f16528f;
        if (sVar != null) {
            sVar.cancel(true);
        }
    }

    @Override // V2.p
    public final void remove() {
        G2.f fVar = this.f16525c;
        ((G2.w) fVar.f5477a).m(fVar.f5481e.a(this.f16524b));
    }
}
