package Nl;

import java.io.IOException;

/* loaded from: classes4.dex */
public final class q extends Jl.a {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f10928e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f10929f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f10930g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(String str, r rVar, int i10, long j10) {
        super(str, true);
        this.f10928e = rVar;
        this.f10929f = i10;
        this.f10930g = j10;
    }

    @Override // Jl.a
    public final long a() {
        r rVar = this.f10928e;
        try {
            rVar.f10951w.h(this.f10929f, this.f10930g);
            return -1L;
        } catch (IOException e10) {
            rVar.b(e10);
            return -1L;
        }
    }
}
