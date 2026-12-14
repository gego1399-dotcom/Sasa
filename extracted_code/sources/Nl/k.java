package Nl;

import java.io.IOException;

/* loaded from: classes4.dex */
public final class k extends Jl.a {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f10911e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z f10912f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(String str, r rVar, z zVar) {
        super(str, true);
        this.f10911e = rVar;
        this.f10912f = zVar;
    }

    @Override // Jl.a
    public final long a() {
        try {
            this.f10911e.f10932a.b(this.f10912f);
            return -1L;
        } catch (IOException e10) {
            Ol.n nVar = Ol.n.f11589a;
            Ol.n nVar2 = Ol.n.f11589a;
            String str = "Http2Connection.Listener failure for " + this.f10911e.f10934c;
            nVar2.getClass();
            Ol.n.i(str, e10, 4);
            try {
                this.f10912f.c(EnumC0630b.PROTOCOL_ERROR, e10);
                return -1L;
            } catch (IOException unused) {
                return -1L;
            }
        }
    }
}
