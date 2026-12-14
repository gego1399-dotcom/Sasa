package V2;

import java.util.concurrent.Executor;
import z2.C5398y;

/* loaded from: classes3.dex */
public abstract class x {

    /* renamed from: a, reason: collision with root package name */
    public final G2.e f16537a;

    /* renamed from: b, reason: collision with root package name */
    public final g3.r f16538b;

    /* renamed from: d, reason: collision with root package name */
    public long f16540d;

    /* renamed from: c, reason: collision with root package name */
    public Executor f16539c = new w(0);

    /* renamed from: e, reason: collision with root package name */
    public long f16541e = -9223372036854775807L;

    public x(G2.e eVar, g3.r rVar) {
        this.f16537a = eVar;
        this.f16538b = rVar;
    }

    public abstract B a(C5398y c5398y);

    public abstract x b(long j10);

    public abstract x c(Executor executor);

    public abstract x d(long j10);
}
