package Kl;

import A.B;
import Gl.C0404a;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final long f9346a;

    /* renamed from: b, reason: collision with root package name */
    public final Jl.c f9347b;

    /* renamed from: c, reason: collision with root package name */
    public final Jl.b f9348c;

    /* renamed from: d, reason: collision with root package name */
    public final ConcurrentLinkedQueue f9349d;

    public o(Jl.e taskRunner) {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        Intrinsics.d(taskRunner, "taskRunner");
        Intrinsics.d(timeUnit, "timeUnit");
        this.f9346a = timeUnit.toNanos(5L);
        this.f9347b = taskRunner.e();
        this.f9348c = new Jl.b(this, B.q(new StringBuilder(), Hl.b.f6709g, " ConnectionPool"));
        this.f9349d = new ConcurrentLinkedQueue();
    }

    public final boolean a(C0404a c0404a, j jVar, ArrayList arrayList, boolean z5) {
        Iterator it = this.f9349d.iterator();
        while (true) {
            if (!it.hasNext()) {
                return false;
            }
            n connection = (n) it.next();
            Intrinsics.c(connection, "connection");
            synchronized (connection) {
                if (z5) {
                    try {
                        if (connection.f9337g != null) {
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (connection.h(c0404a, arrayList)) {
                    jVar.b(connection);
                    return true;
                }
                Unit unit2 = Unit.INSTANCE;
            }
        }
    }

    public final int b(n nVar, long j10) {
        byte[] bArr = Hl.b.f6703a;
        ArrayList arrayList = nVar.f9344p;
        int i10 = 0;
        while (i10 < arrayList.size()) {
            Reference reference = (Reference) arrayList.get(i10);
            if (reference.get() != null) {
                i10++;
            } else {
                String str = "A connection to " + nVar.f9332b.f5873a.f5890h + " was leaked. Did you forget to close a response body?";
                Ol.n nVar2 = Ol.n.f11589a;
                Ol.n.f11589a.k(((h) reference).f9308a, str);
                arrayList.remove(i10);
                nVar.f9340j = true;
                if (arrayList.isEmpty()) {
                    nVar.f9345q = j10 - this.f9346a;
                    return 0;
                }
            }
        }
        return arrayList.size();
    }
}
