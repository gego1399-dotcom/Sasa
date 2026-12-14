package l7;

import aa.C1135a;
import com.google.android.gms.internal.measurement.AbstractC2205j0;
import h0.C3474b;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final /* synthetic */ class c implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51289a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f51290b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Y9.a f51291c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1135a f51292d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function2 f51293e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f51294f;

    public /* synthetic */ c(int i10, Y9.a aVar, C1135a c1135a, Function2 function2, int i11, int i12) {
        this.f51289a = i12;
        this.f51290b = i10;
        this.f51291c = aVar;
        this.f51292d = c1135a;
        this.f51293e = function2;
        this.f51294f = i11;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f51289a) {
            case 0:
                ((Integer) obj2).intValue();
                android.support.v4.media.session.a.f(this.f51290b, this.f51291c, this.f51292d, this.f51293e, (InterfaceC3500o) obj, C3474b.t(this.f51294f | 1));
                break;
            default:
                ((Integer) obj2).intValue();
                AbstractC2205j0.i(this.f51290b, this.f51291c, this.f51292d, this.f51293e, (InterfaceC3500o) obj, C3474b.t(this.f51294f | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
