package f;

import P.W;
import a0.C1067V;
import com.google.android.gms.internal.auth.AbstractC2093y;
import h0.C3474b;
import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import p0.h;

/* renamed from: f.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3230f implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44263a = 2;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f44264b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f44265c;

    public /* synthetic */ C3230f(C1067V c1067v, boolean z5, int i10) {
        this.f44265c = c1067v;
        this.f44264b = z5;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f44263a) {
            case 0:
                ((Integer) obj2).getClass();
                AbstractC2093y.e(this.f44264b, (Function2) this.f44265c, (InterfaceC3500o) obj, C3474b.t(1));
                break;
            case 1:
                Function2 function2 = (Function2) this.f44265c;
                InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
                int intValue = ((Integer) obj2).intValue();
                C3507s c3507s = (C3507s) interfaceC3500o;
                if (c3507s.N(intValue & 1, (intValue & 3) != 2)) {
                    androidx.compose.animation.b.c(this.f44264b, null, null, null, null, h.d(575706930, new k9.c(2, function2), c3507s), c3507s, 196608, 30);
                } else {
                    c3507s.Q();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                W.j((C1067V) this.f44265c, this.f44264b, (InterfaceC3500o) obj, C3474b.t(1));
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ C3230f(boolean z5, Function2 function2) {
        this.f44264b = z5;
        this.f44265c = function2;
    }

    public /* synthetic */ C3230f(boolean z5, Function2 function2, int i10) {
        this.f44264b = z5;
        this.f44265c = function2;
    }
}
