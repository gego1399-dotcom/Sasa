package a0;

import D.e0;
import D.r0;
import android.os.Build;
import androidx.compose.foundation.MagnifierElement;
import h0.InterfaceC3475b0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import q1.InterfaceC4633e;
import t0.C4834o;

/* loaded from: classes3.dex */
public final /* synthetic */ class a0 implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19515a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4633e f19516b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3475b0 f19517c;

    public /* synthetic */ a0(InterfaceC4633e interfaceC4633e, InterfaceC3475b0 interfaceC3475b0, int i10) {
        this.f19515a = i10;
        this.f19516b = interfaceC4633e;
        this.f19517c = interfaceC3475b0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f19515a) {
            case 0:
                W7.t tVar = new W7.t(1, (Function0) obj);
                a0 a0Var = new a0(this.f19516b, this.f19517c, 1);
                if (e0.a()) {
                    return e0.a() ? new MagnifierElement(tVar, a0Var, Build.VERSION.SDK_INT == 28 ? r0.f2988b : r0.f2989c) : C4834o.f54997a;
                }
                throw new UnsupportedOperationException("Magnifier is only supported on API level 28 and higher.");
            default:
                float b7 = q1.l.b(((q1.l) obj).f54251a);
                InterfaceC4633e interfaceC4633e = this.f19516b;
                this.f19517c.setValue(new q1.r((interfaceC4633e.F(b7) << 32) | (interfaceC4633e.F(q1.l.a(r7.f54251a)) & 4294967295L)));
                return Unit.INSTANCE;
        }
    }
}
