package Jl;

import Kl.n;
import Kl.o;
import Nl.m;
import java.net.Socket;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class b extends a {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f8607e = 1;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f8608f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(o oVar, String str) {
        super(str, true);
        this.f8608f = oVar;
    }

    @Override // Jl.a
    public final long a() {
        switch (this.f8607e) {
            case 0:
                ((Function0) this.f8608f).invoke();
                return -1L;
            default:
                o oVar = (o) this.f8608f;
                long nanoTime = System.nanoTime();
                Iterator it = oVar.f9349d.iterator();
                int i10 = 0;
                long j10 = Long.MIN_VALUE;
                n nVar = null;
                int i11 = 0;
                while (it.hasNext()) {
                    n connection = (n) it.next();
                    Intrinsics.c(connection, "connection");
                    synchronized (connection) {
                        if (oVar.b(connection, nanoTime) > 0) {
                            i11++;
                        } else {
                            i10++;
                            long j11 = nanoTime - connection.f9345q;
                            if (j11 > j10) {
                                nVar = connection;
                                j10 = j11;
                            }
                            Unit unit = Unit.INSTANCE;
                        }
                    }
                }
                long j12 = oVar.f9346a;
                if (j10 < j12 && i10 <= 5) {
                    if (i10 > 0) {
                        return j12 - j10;
                    }
                    if (i11 > 0) {
                        return j12;
                    }
                    return -1L;
                }
                Intrinsics.checkNotNull(nVar);
                synchronized (nVar) {
                    if (nVar.f9344p.isEmpty()) {
                        if (nVar.f9345q + j10 == nanoTime) {
                            nVar.f9340j = true;
                            oVar.f9349d.remove(nVar);
                            Socket socket = nVar.f9334d;
                            Intrinsics.checkNotNull(socket);
                            Hl.b.e(socket);
                            if (oVar.f9349d.isEmpty()) {
                                oVar.f9347b.a();
                            }
                        }
                    }
                }
                return 0L;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(String str, m mVar) {
        super(str, true);
        this.f8608f = mVar;
    }
}
