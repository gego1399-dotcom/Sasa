package ai;

import Ig.J;
import P.RunnableC0674s;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.internal.identity.C2111q;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import de.C2957h;
import he.AbstractC3595b;
import java.util.concurrent.CountDownLatch;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.y;
import kotlin.jvm.internal.Ref;

/* loaded from: classes4.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f19966a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f19967b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Xh.c f19968c;

    public l(m mVar, s sVar, Xh.c cVar) {
        this.f19966a = mVar;
        this.f19967b = sVar;
        this.f19968c = cVar;
    }

    public final Dc.c a(Yd.k kVar) {
        C2111q c2111q = kVar.f18735a;
        C2957h c2957h = kVar.f18736b;
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        new Handler(Looper.getMainLooper()).post(new RunnableC0674s(this.f19966a, this.f19967b, kVar, countDownLatch, objectRef, 3));
        countDownLatch.await();
        r rVar = (r) objectRef.f50892a;
        if (rVar == null) {
            return new Dc.c(false, (le.r) null);
        }
        if (rVar.f19987b || rVar.f19988c) {
            return new Dc.c(false, (le.r) null);
        }
        Object obj = rVar.f19986a;
        new J(c2957h).i(obj);
        Object a2 = AbstractC3595b.a(obj);
        ge.l.e(a2);
        c2111q.f29522b = ((le.r) c2111q.f29522b).o(c2957h, kotlin.jvm.internal.k.f(a2, le.j.f51404e));
        return new Dc.c(true, ((le.r) c2111q.f29522b).p0(c2957h));
    }

    public final void b(Yd.c cVar, boolean z5, Yd.b bVar) {
        this.f19966a.f19975f.put(Long.valueOf(this.f19967b.f19990b), y.q(new Pair("committed", Boolean.valueOf(z5)), new Pair("snapshot", y.q(new Pair(AppMeasurementSdk.ConditionalUserProperty.VALUE, bVar != null ? bVar.f18716a.f51406a.getValue() : null), new Pair("key", bVar != null ? bVar.f18717b.X() : null), new Pair("exists", bVar != null ? Boolean.valueOf(!bVar.f18716a.f51406a.isEmpty()) : null)))));
        Xh.c cVar2 = this.f19968c;
        if (cVar == null) {
            Result.Companion companion = Result.INSTANCE;
            cVar2.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
        } else {
            int i10 = p.f19980c;
            p s6 = jc.g.s(cVar);
            Result.Companion companion2 = Result.INSTANCE;
            cVar2.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new o("firebase_database", s6.getMessage(), s6.f19982b)))));
        }
    }
}
