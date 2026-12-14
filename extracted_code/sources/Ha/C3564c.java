package ha;

import aa.C1135a;
import com.google.android.gms.internal.auth.AbstractC2093y;
import h0.C3474b;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import za.i;

/* renamed from: ha.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3564c implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46192a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Y9.a f46193b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1135a f46194c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f46195d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f46196e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f46197f;

    public /* synthetic */ C3564c(Y9.a aVar, C1135a c1135a, Function0 function0, String str, int i10, int i11) {
        this.f46192a = i11;
        this.f46193b = aVar;
        this.f46194c = c1135a;
        this.f46195d = function0;
        this.f46196e = str;
        this.f46197f = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f46192a) {
            case 0:
                ((Integer) obj2).intValue();
                i.d(this.f46193b, this.f46194c, this.f46195d, this.f46196e, (InterfaceC3500o) obj, C3474b.t(this.f46197f | 1));
                break;
            default:
                ((Integer) obj2).intValue();
                AbstractC2093y.i(this.f46193b, this.f46194c, this.f46195d, this.f46196e, (InterfaceC3500o) obj, C3474b.t(this.f46197f | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
