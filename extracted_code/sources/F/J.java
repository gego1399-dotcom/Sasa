package F;

import Q0.InterfaceC0716w;
import h0.InterfaceC3475b0;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import z0.C5364b;

/* loaded from: classes3.dex */
public final /* synthetic */ class J implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4549a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3475b0 f4550b;

    public /* synthetic */ J(InterfaceC3475b0 interfaceC3475b0, int i10) {
        this.f4549a = i10;
        this.f4550b = interfaceC3475b0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f4549a) {
            case 0:
                Float f6 = (Float) obj;
                f6.getClass();
                ((Function1) this.f4550b.getValue()).invoke(f6);
                break;
            case 1:
                Float f10 = (Float) obj;
                f10.getClass();
                break;
            case 2:
                Z.g gVar = (Z.g) obj;
                this.f4550b.setValue(gVar.f19014c ? gVar.f19013b : gVar.f19012a);
                break;
            case 3:
                List list = (List) obj;
                InterfaceC3475b0 interfaceC3475b0 = this.f4550b;
                if (interfaceC3475b0 != null) {
                    interfaceC3475b0.setValue(list);
                }
                break;
            case 4:
                ((Function1) this.f4550b.getValue()).invoke((C5364b) obj);
                break;
            case 5:
                this.f4550b.setValue((InterfaceC0716w) obj);
                break;
            case 6:
                this.f4550b.setValue((InterfaceC0716w) obj);
                break;
            default:
                this.f4550b.setValue((InterfaceC0716w) obj);
                break;
        }
        return Unit.INSTANCE;
    }
}
