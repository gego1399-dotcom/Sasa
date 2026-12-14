package F;

import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C4079a;
import p0.C4557b;

/* renamed from: F.u0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0361u0 extends C4079a implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4732a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0361u0(int i10, Object obj, Class cls, String str, String str2, int i11, int i12) {
        super(i10, i11, cls, obj, str, str2);
        this.f4732a = i12;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f4732a) {
            case 0:
                long j10 = ((q1.y) obj).f54267a;
                y0 y0Var = (y0) this.receiver;
                dl.J.x(y0Var.f4767B.c(), null, null, new C0363v0(y0Var, j10, null, 2), 3);
                break;
            default:
                int intValue = ((Number) obj2).intValue();
                ((C4557b) this.receiver).a((InterfaceC3500o) obj, intValue);
                break;
        }
        return Unit.INSTANCE;
    }
}
