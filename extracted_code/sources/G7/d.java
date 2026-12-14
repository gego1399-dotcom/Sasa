package G7;

import O7.g;
import aa.C1135a;
import androidx.lifecycle.f0;
import h0.H0;
import h0.InterfaceC3475b0;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public abstract class d extends f0 {

    /* renamed from: A, reason: collision with root package name */
    public final Function0 f5584A;

    /* renamed from: B, reason: collision with root package name */
    public final InterfaceC3475b0 f5585B;

    /* renamed from: C, reason: collision with root package name */
    public final InterfaceC3475b0 f5586C;

    /* renamed from: D, reason: collision with root package name */
    public final InterfaceC3475b0 f5587D;

    /* renamed from: E, reason: collision with root package name */
    public final InterfaceC3475b0 f5588E;

    /* renamed from: F, reason: collision with root package name */
    public final InterfaceC3475b0 f5589F;

    /* renamed from: G, reason: collision with root package name */
    public final AtomicBoolean f5590G;

    /* renamed from: y, reason: collision with root package name */
    public final g f5591y;

    /* renamed from: z, reason: collision with root package name */
    public final O8.a f5592z;

    public d(L8.a styleMapper, L8.a stateMapper, g paymentStateManager, O8.a resourceProvider, Z9.d inputStyle, Function0 onChangeInvoke) {
        Intrinsics.d(styleMapper, "styleMapper");
        Intrinsics.d(stateMapper, "stateMapper");
        Intrinsics.d(inputStyle, "inputStyle");
        Intrinsics.d(paymentStateManager, "paymentStateManager");
        Intrinsics.d(resourceProvider, "resourceProvider");
        Intrinsics.d(onChangeInvoke, "onChangeInvoke");
        this.f5591y = paymentStateManager;
        this.f5592z = resourceProvider;
        this.f5584A = onChangeInvoke;
        Boolean bool = Boolean.FALSE;
        this.f5585B = androidx.compose.runtime.d.j(bool);
        this.f5586C = androidx.compose.runtime.d.j(bool);
        this.f5587D = androidx.compose.runtime.d.j(Boolean.TRUE);
        this.f5588E = androidx.compose.runtime.d.j(styleMapper.a(inputStyle));
        this.f5589F = androidx.compose.runtime.d.j(stateMapper.a(inputStyle));
        this.f5590G = new AtomicBoolean(false);
    }

    public final void A(boolean z5) {
        InterfaceC3475b0 interfaceC3475b0 = this.f5585B;
        if (z5) {
            ((H0) interfaceC3475b0).setValue(Boolean.TRUE);
        }
        InterfaceC3475b0 interfaceC3475b02 = this.f5586C;
        if (z5 || !((Boolean) ((H0) interfaceC3475b0).getValue()).booleanValue()) {
            ((H0) interfaceC3475b02).setValue(Boolean.FALSE);
            return;
        }
        ((H0) interfaceC3475b02).setValue(Boolean.TRUE);
        H0 h02 = (H0) this.f5589F;
        if (StringsKt.G1((CharSequence) ((Y9.a) h02.getValue()).f18687a.f18689a.getValue())) {
            return;
        }
        N8.c G5 = G((String) ((Y9.a) h02.getValue()).f18687a.f18689a.getValue());
        if (G5 instanceof N8.b) {
            b(false);
        } else {
            if (!(G5 instanceof N8.a)) {
                throw new NoWhenBranchMatchedException();
            }
            F(((N8.a) G5).f10593a.getF7610c());
        }
    }

    public final void B(String inputText) {
        Intrinsics.d(inputText, "inputText");
        String E10 = E(inputText);
        boolean booleanValue = ((Boolean) ((H0) this.f5587D).getValue()).booleanValue();
        InterfaceC3475b0 interfaceC3475b0 = this.f5589F;
        if (booleanValue) {
            ((Y9.a) ((H0) interfaceC3475b0).getValue()).f18687a.f18689a.setValue(E10);
        }
        N8.c G5 = G((String) ((Y9.a) ((H0) interfaceC3475b0).getValue()).f18687a.f18689a.getValue());
        if (G5 instanceof N8.b) {
            b(false);
            D(E10);
        } else {
            if (!(G5 instanceof N8.a)) {
                throw new NoWhenBranchMatchedException();
            }
            I8.a aVar = ((N8.a) G5).f10593a;
            F(aVar.getF7610c());
            I8.b bVar = aVar instanceof I8.b ? (I8.b) aVar : null;
            if (bVar != null) {
                C(bVar);
            }
        }
        this.f5584A.invoke();
    }

    public void C(I8.b bVar) {
    }

    public abstract void D(String str);

    public String E(String input) {
        Intrinsics.d(input, "input");
        StringBuilder sb2 = new StringBuilder();
        int length = input.length();
        for (int i10 = 0; i10 < length; i10++) {
            char charAt = input.charAt(i10);
            if (z(charAt)) {
                sb2.append(charAt);
            }
        }
        return sb2.toString();
    }

    public final void F(String errorMessage) {
        Intrinsics.d(errorMessage, "errorMessage");
        ((Y9.a) ((H0) this.f5589F).getValue()).f18688b.f18696a.setValue(errorMessage);
        b(true);
    }

    public abstract N8.c G(String str);

    public final void b(boolean z5) {
        H0 h02 = (H0) this.f5589F;
        ((Y9.a) h02.getValue()).f18687a.f18693e.setValue(Boolean.valueOf(z5));
        ((Y9.a) h02.getValue()).f18688b.f18698c.setValue(Boolean.valueOf(z5));
    }

    public final Y9.a x() {
        return (Y9.a) ((H0) this.f5589F).getValue();
    }

    public final C1135a y() {
        return (C1135a) ((H0) this.f5588E).getValue();
    }

    public abstract boolean z(char c2);
}
