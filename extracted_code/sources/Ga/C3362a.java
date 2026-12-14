package ga;

import aa.C1138d;
import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* renamed from: ga.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3362a implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45232a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1138d f45233b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Y9.d f45234c;

    public /* synthetic */ C3362a(C1138d c1138d, Y9.d dVar, int i10) {
        this.f45232a = i10;
        this.f45233b = c1138d;
        this.f45234c = dVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f45232a;
        InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
        int intValue = ((Integer) obj2).intValue();
        switch (i10) {
            case 0:
                C3507s c3507s = (C3507s) interfaceC3500o;
                if (c3507s.N(intValue & 1, (intValue & 3) != 2)) {
                    Ol.d.c(this.f45233b, this.f45234c, c3507s, 0);
                } else {
                    c3507s.Q();
                }
                break;
            default:
                C3507s c3507s2 = (C3507s) interfaceC3500o;
                if (c3507s2.N(intValue & 1, (intValue & 3) != 2)) {
                    Ol.d.c(this.f45233b, this.f45234c, c3507s2, 0);
                } else {
                    c3507s2.Q();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
