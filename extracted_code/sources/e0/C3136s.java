package e0;

import I.AbstractC0471n;
import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import t0.C4834o;

/* renamed from: e0.s, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3136s extends Lambda implements Function2 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f43742c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f43743d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3136s(float f6, float f10) {
        super(2);
        this.f43742c = f6;
        this.f43743d = f10;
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
        AbstractC0471n.a(androidx.compose.foundation.layout.c.h(C4834o.f54997a, this.f43742c, this.f43743d), interfaceC3500o, 0);
        return Unit.INSTANCE;
    }
}
