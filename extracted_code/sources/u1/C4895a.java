package u1;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* renamed from: u1.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4895a extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f55302c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f55303d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4895a(p pVar, int i10) {
        super(1);
        this.f55302c = i10;
        this.f55303d = pVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f55302c) {
            case 0:
                return new H9.k(9, this.f55303d);
            default:
                p pVar = this.f55303d;
                if (pVar.f55345f.f55338a) {
                    pVar.f55344e.invoke();
                }
                return Unit.INSTANCE;
        }
    }
}
