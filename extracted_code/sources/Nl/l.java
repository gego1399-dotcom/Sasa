package Nl;

import java.io.IOException;

/* loaded from: classes4.dex */
public final class l extends Jl.a {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f10913e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f10914f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f10915g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(String str, r rVar, int i10, int i11) {
        super(str, true);
        this.f10913e = rVar;
        this.f10914f = i10;
        this.f10915g = i11;
    }

    @Override // Jl.a
    public final long a() {
        r rVar = this.f10913e;
        try {
            rVar.f10951w.f(this.f10914f, this.f10915g, true);
            return -1L;
        } catch (IOException e10) {
            rVar.b(e10);
            return -1L;
        }
    }
}
