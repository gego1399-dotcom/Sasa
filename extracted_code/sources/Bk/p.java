package Bk;

import A.AbstractC0032a;
import Qk.AbstractC0744z;
import Qk.U;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class p extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f2116c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f2117d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p(t tVar, int i10) {
        super(1);
        this.f2116c = i10;
        this.f2117d = tVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f2116c) {
            case 0:
                U it = (U) obj;
                Intrinsics.d(it, "it");
                if (it.c()) {
                    return "*";
                }
                AbstractC0744z b7 = it.b();
                Intrinsics.c(b7, "it.type");
                String Y10 = this.f2117d.Y(b7);
                if (it.a() == 1) {
                    return Y10;
                }
                return AbstractC0032a.p(it.a()) + ' ' + Y10;
            case 1:
                Ek.g it2 = (Ek.g) obj;
                Intrinsics.d(it2, "it");
                return this.f2117d.B(it2);
            default:
                AbstractC0744z it3 = (AbstractC0744z) obj;
                Intrinsics.c(it3, "it");
                return this.f2117d.Y(it3);
        }
    }
}
