package L;

import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* renamed from: L.q, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0574q implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ K.j f9490a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f9491b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f9492c;

    public C0574q(int i10, K.j jVar, Object obj) {
        this.f9490a = jVar;
        this.f9491b = i10;
        this.f9492c = obj;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
        int intValue = ((Number) obj2).intValue();
        C3507s c3507s = (C3507s) interfaceC3500o;
        if (c3507s.N(intValue & 1, (intValue & 3) != 2)) {
            this.f9490a.a(this.f9491b, this.f9492c, c3507s, 0);
        } else {
            c3507s.Q();
        }
        return Unit.INSTANCE;
    }
}
