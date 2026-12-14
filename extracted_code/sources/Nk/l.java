package nk;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import zk.C5435f;

/* loaded from: classes4.dex */
public final class l extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f53253c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f53254d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l(o oVar, int i10) {
        super(1);
        this.f53253c = i10;
        this.f53254d = oVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f53253c) {
            case 0:
                C5435f it = (C5435f) obj;
                Intrinsics.d(it, "it");
                return o.v(this.f53254d, it);
            default:
                C5435f it2 = (C5435f) obj;
                Intrinsics.d(it2, "it");
                return o.w(this.f53254d, it2);
        }
    }
}
