package androidx.work.impl.workers;

import He.C0436q;
import O4.v;
import O4.y;
import P.C0655c;
import P4.w;
import W4.h;
import W4.k;
import W4.u;
import Z4.a;
import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/work/impl/workers/DiagnosticsWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "parameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class DiagnosticsWorker extends Worker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticsWorker(Context context, WorkerParameters parameters) {
        super(context, parameters);
        Intrinsics.d(context, "context");
        Intrinsics.d(parameters, "parameters");
    }

    @Override // androidx.work.Worker
    public final v a() {
        w a2 = w.a(getApplicationContext());
        WorkDatabase workDatabase = a2.f12332c;
        Intrinsics.c(workDatabase, "getWorkDatabase(...)");
        u g8 = workDatabase.g();
        k e10 = workDatabase.e();
        W4.w h6 = workDatabase.h();
        h d7 = workDatabase.d();
        a2.f12331b.f11102d.getClass();
        List list = (List) A2.k.O(g8.f17614a, true, false, new C0655c(System.currentTimeMillis() - TimeUnit.DAYS.toMillis(1L), 2));
        List list2 = (List) A2.k.O(g8.f17614a, true, false, new C0436q(3));
        List list3 = (List) A2.k.O(g8.f17614a, true, false, new C0436q(6));
        if (!list.isEmpty()) {
            y c2 = y.c();
            int i10 = a.f19148a;
            c2.getClass();
            y c4 = y.c();
            a.a(e10, h6, d7, list);
            c4.getClass();
        }
        if (!list2.isEmpty()) {
            y c10 = y.c();
            int i11 = a.f19148a;
            c10.getClass();
            y c11 = y.c();
            a.a(e10, h6, d7, list2);
            c11.getClass();
        }
        if (!list3.isEmpty()) {
            y c12 = y.c();
            int i12 = a.f19148a;
            c12.getClass();
            y c13 = y.c();
            a.a(e10, h6, d7, list3);
            c13.getClass();
        }
        return new v();
    }
}
