package G7;

import K.h;
import K.j;
import Q0.InterfaceC0716w;
import d0.C2820e;
import h0.InterfaceC3475b0;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public final /* synthetic */ class b implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5580a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3475b0 f5581b;

    public /* synthetic */ b(InterfaceC3475b0 interfaceC3475b0, int i10) {
        this.f5580a = i10;
        this.f5581b = interfaceC3475b0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f5580a) {
            case 0:
                this.f5581b.setValue(Boolean.TRUE);
                return Unit.INSTANCE;
            case 1:
                return new h((Function1) this.f5581b.getValue());
            case 2:
                return (j) ((Function0) this.f5581b.getValue()).invoke();
            case 3:
                InterfaceC3475b0 interfaceC3475b0 = this.f5581b;
                if (interfaceC3475b0 != null) {
                    return (List) interfaceC3475b0.getValue();
                }
                return null;
            case 4:
                Boolean bool = (Boolean) this.f5581b.getValue();
                bool.booleanValue();
                return bool;
            case 5:
                this.f5581b.setValue(Boolean.valueOf(!((Boolean) r0.getValue()).booleanValue()));
                return Unit.INSTANCE;
            case 6:
                this.f5581b.setValue(Boolean.FALSE);
                return Unit.INSTANCE;
            case 7:
                InterfaceC0716w interfaceC0716w = (InterfaceC0716w) this.f5581b.getValue();
                if (interfaceC0716w != null) {
                    return interfaceC0716w;
                }
                H.b.d("Required value was null.");
                throw new KotlinNothingValueException();
            case 8:
                InterfaceC0716w interfaceC0716w2 = (InterfaceC0716w) this.f5581b.getValue();
                if (interfaceC0716w2 != null) {
                    return interfaceC0716w2;
                }
                H.b.d("Required value was null.");
                throw new KotlinNothingValueException();
            case 9:
                InterfaceC0716w interfaceC0716w3 = (InterfaceC0716w) this.f5581b.getValue();
                if (interfaceC0716w3 != null) {
                    return interfaceC0716w3;
                }
                H.b.d("Required value was null.");
                throw new KotlinNothingValueException();
            default:
                return (C2820e) this.f5581b.getValue();
        }
    }
}
