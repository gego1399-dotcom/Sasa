package m7;

import com.checkout.components.card.CardComponent;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* renamed from: m7.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4214d implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51651a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CardComponent f51652b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f51653c;

    public /* synthetic */ C4214d(CardComponent cardComponent, int i10, int i11) {
        this.f51651a = i11;
        this.f51652b = cardComponent;
        this.f51653c = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Unit b7;
        Unit c2;
        Unit a2;
        int i10 = this.f51651a;
        InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
        int intValue = ((Integer) obj2).intValue();
        switch (i10) {
            case 0:
                b7 = CardComponent.b(this.f51652b, this.f51653c, interfaceC3500o, intValue);
                return b7;
            case 1:
                c2 = CardComponent.c(this.f51652b, this.f51653c, interfaceC3500o, intValue);
                return c2;
            default:
                a2 = CardComponent.a(this.f51652b, this.f51653c, interfaceC3500o, intValue);
                return a2;
        }
    }
}
