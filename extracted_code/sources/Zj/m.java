package Zj;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import zk.C5435f;

/* loaded from: classes4.dex */
public final class m extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f19370c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C5435f f19371d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m(C5435f c5435f, int i10) {
        super(1);
        this.f19370c = i10;
        this.f19371d = c5435f;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f19370c) {
            case 0:
                Jk.o it = (Jk.o) obj;
                Intrinsics.d(it, "it");
                return it.d(this.f19371d, ik.b.f47203a);
            default:
                Jk.o it2 = (Jk.o) obj;
                Intrinsics.d(it2, "it");
                return it2.c(this.f19371d, ik.b.f47207e);
        }
    }
}
