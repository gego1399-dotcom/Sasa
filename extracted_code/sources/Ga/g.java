package ga;

import G0.C0397f;
import W9.q;
import com.checkout.components.ui.utils.extensions.Utils;
import e0.AbstractC3105f0;
import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import t0.C4834o;

/* loaded from: classes3.dex */
public final /* synthetic */ class g implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45275a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f45276b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0397f f45277c;

    public /* synthetic */ g(q qVar, C0397f c0397f, int i10) {
        this.f45275a = i10;
        this.f45276b = qVar;
        this.f45277c = c0397f;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f45275a;
        InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
        int intValue = ((Integer) obj2).intValue();
        switch (i10) {
            case 0:
                C3507s c3507s = (C3507s) interfaceC3500o;
                if (c3507s.N(intValue & 1, (intValue & 3) != 2)) {
                    AbstractC3105f0.b(this.f45277c, "", androidx.compose.ui.platform.a.a(C4834o.f54997a, ""), Utils.INSTANCE.m15toComposeColorvNxB06k(this.f45276b.f17854d), c3507s, 0, 0);
                } else {
                    c3507s.Q();
                }
                break;
            default:
                C3507s c3507s2 = (C3507s) interfaceC3500o;
                if (c3507s2.N(intValue & 1, (intValue & 3) != 2)) {
                    AbstractC3105f0.b(this.f45277c, "", androidx.compose.ui.platform.a.a(C4834o.f54997a, ""), Utils.INSTANCE.m15toComposeColorvNxB06k(this.f45276b.f17855e), c3507s2, 0, 0);
                } else {
                    c3507s2.Q();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
