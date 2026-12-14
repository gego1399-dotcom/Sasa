package Nl;

import Vl.C1019j;
import java.io.IOException;

/* loaded from: classes4.dex */
public final class n extends Jl.a {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f10918e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f10919f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C1019j f10920g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f10921h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(String str, r rVar, int i10, C1019j c1019j, int i11, boolean z5) {
        super(str, true);
        this.f10918e = rVar;
        this.f10919f = i10;
        this.f10920g = c1019j;
        this.f10921h = i11;
    }

    @Override // Jl.a
    public final long a() {
        try {
            C c2 = this.f10918e.f10942k;
            C1019j c1019j = this.f10920g;
            int i10 = this.f10921h;
            c2.getClass();
            c1019j.skip(i10);
            this.f10918e.f10951w.g(this.f10919f, EnumC0630b.CANCEL);
            synchronized (this.f10918e) {
                this.f10918e.f10953y.remove(Integer.valueOf(this.f10919f));
            }
            return -1L;
        } catch (IOException unused) {
            return -1L;
        }
    }
}
