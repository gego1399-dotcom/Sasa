package Tl;

import Rh.C;
import Vl.C1022m;
import java.io.IOException;
import java.net.SocketTimeoutException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class f extends Jl.a {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f15850e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f15851f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(String str, g gVar, long j10) {
        super(str, true);
        this.f15850e = gVar;
        this.f15851f = j10;
    }

    @Override // Jl.a
    public final long a() {
        g gVar = this.f15850e;
        synchronized (gVar) {
            try {
                if (!gVar.u) {
                    k kVar = gVar.f15863k;
                    if (kVar != null) {
                        int i10 = gVar.f15872w ? gVar.f15871v : -1;
                        gVar.f15871v++;
                        gVar.f15872w = true;
                        Unit unit = Unit.INSTANCE;
                        if (i10 != -1) {
                            StringBuilder sb2 = new StringBuilder("sent ping but didn't receive pong within ");
                            sb2.append(gVar.f15856d);
                            sb2.append("ms (after ");
                            gVar.d(new SocketTimeoutException(C.k(i10 - 1, " successful ping/pongs)", sb2)), null);
                        } else {
                            try {
                                C1022m payload = C1022m.f17163d;
                                Intrinsics.d(payload, "payload");
                                kVar.a(9, payload);
                            } catch (IOException e10) {
                                gVar.d(e10, null);
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return this.f15851f;
    }
}
