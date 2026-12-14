package L9;

import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.google.android.gms.internal.measurement.AbstractC2205j0;
import h0.C3474b;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.j;

/* loaded from: classes3.dex */
public final /* synthetic */ class a implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9798a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DesignTokens f9799b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f9800c;

    public /* synthetic */ a(DesignTokens designTokens, int i10, int i11) {
        this.f9798a = i11;
        this.f9799b = designTokens;
        this.f9800c = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f9798a;
        InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
        ((Integer) obj2).intValue();
        switch (i10) {
            case 0:
                j.d(this.f9799b, interfaceC3500o, C3474b.t(this.f9800c | 1));
                break;
            default:
                AbstractC2205j0.f(this.f9799b, interfaceC3500o, C3474b.t(this.f9800c | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
