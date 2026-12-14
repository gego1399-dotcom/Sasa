package Jk;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class r extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f8589c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f8590d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r(s sVar, int i10) {
        super(0);
        this.f8589c = i10;
        this.f8590d = sVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f8589c) {
            case 0:
                Ok.j jVar = this.f8590d.f8592b;
                return CollectionsKt.listOf(Ck.n.i(jVar), Ck.n.j(jVar));
            default:
                return CollectionsKt.X(Ck.n.h(this.f8590d.f8592b));
        }
    }
}
