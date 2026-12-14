package Ok;

import Qk.AbstractC0729j;
import java.util.Collection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class e extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f11489c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f11490d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(g gVar, int i10) {
        super(0);
        this.f11489c = i10;
        this.f11490d = gVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f11489c) {
            case 0:
                Jk.f fVar = Jk.f.m;
                Jk.o.f8588a.getClass();
                return this.f11490d.i(fVar, Jk.m.f8586b);
            default:
                g gVar = this.f11490d;
                Rk.f fVar2 = gVar.f11493g;
                j classDescriptor = gVar.f11496j;
                fVar2.getClass();
                Intrinsics.d(classDescriptor, "classDescriptor");
                Collection k10 = ((AbstractC0729j) classDescriptor.v()).k();
                Intrinsics.c(k10, "classDescriptor.typeConstructor.supertypes");
                return k10;
        }
    }
}
