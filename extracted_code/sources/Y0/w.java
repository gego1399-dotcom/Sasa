package y0;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* loaded from: classes3.dex */
public final class w extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f58027c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f58028d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(Ref.ObjectRef objectRef, x xVar) {
        super(0);
        this.f58027c = objectRef;
        this.f58028d = xVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f58027c.f50892a = this.f58028d.L0();
        return Unit.INSTANCE;
    }
}
