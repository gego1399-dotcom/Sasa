package Nl;

import java.io.IOException;

/* loaded from: classes4.dex */
public final class p extends Jl.a {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f10925e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f10926f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ EnumC0630b f10927g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(String str, r rVar, int i10, EnumC0630b enumC0630b) {
        super(str, true);
        this.f10925e = rVar;
        this.f10926f = i10;
        this.f10927g = enumC0630b;
    }

    @Override // Jl.a
    public final long a() {
        r rVar = this.f10925e;
        try {
            rVar.f10951w.g(this.f10926f, this.f10927g);
            return -1L;
        } catch (IOException e10) {
            rVar.b(e10);
            return -1L;
        }
    }
}
