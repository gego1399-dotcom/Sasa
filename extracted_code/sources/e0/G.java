package e0;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes3.dex */
public final class G extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f43222c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f43223d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(Function1 function1, boolean z5) {
        super(0);
        this.f43222c = function1;
        this.f43223d = z5;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f43222c.invoke(Boolean.valueOf(!this.f43223d));
        return Unit.INSTANCE;
    }
}
