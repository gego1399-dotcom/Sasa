package e0;

import com.google.android.gms.internal.measurement.AbstractC2205j0;
import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import p0.C4557b;

/* renamed from: e0.z, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3150z extends Lambda implements Function2 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f43851c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ I.b0 f43852d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C4557b f43853e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3150z(long j10, I.b0 b0Var, C4557b c4557b) {
        super(2);
        this.f43851c = j10;
        this.f43852d = b0Var;
        this.f43853e = c4557b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
        if ((((Number) obj2).intValue() & 3) == 2) {
            C3507s c3507s = (C3507s) interfaceC3500o;
            if (c3507s.z()) {
                c3507s.Q();
                return Unit.INSTANCE;
            }
        }
        AbstractC2205j0.d(this.f43851c, ((K1) ((C3507s) interfaceC3500o).j(L1.f43302a)).m, p0.h.d(1327513942, new Ck.b(8, this.f43852d, this.f43853e), interfaceC3500o), interfaceC3500o, 384);
        return Unit.INSTANCE;
    }
}
