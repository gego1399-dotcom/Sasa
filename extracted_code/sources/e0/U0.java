package e0;

import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes3.dex */
public final class U0 extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f43460c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f43461d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Q0.b0 f43462e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Q0.b0 f43463f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Q0.b0 f43464g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Q0.b0 f43465h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Q0.b0 f43466i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Q0.b0 f43467j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Q0.b0 f43468k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Q0.b0 f43469l;
    public final /* synthetic */ Q0.b0 m;
    public final /* synthetic */ V0 n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Q0.O f43470o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U0(int i10, int i11, Q0.b0 b0Var, Q0.b0 b0Var2, Q0.b0 b0Var3, Q0.b0 b0Var4, Q0.b0 b0Var5, Q0.b0 b0Var6, Q0.b0 b0Var7, Q0.b0 b0Var8, Q0.b0 b0Var9, V0 v02, Q0.O o3) {
        super(1);
        this.f43460c = i10;
        this.f43461d = i11;
        this.f43462e = b0Var;
        this.f43463f = b0Var2;
        this.f43464g = b0Var3;
        this.f43465h = b0Var4;
        this.f43466i = b0Var5;
        this.f43467j = b0Var6;
        this.f43468k = b0Var7;
        this.f43469l = b0Var8;
        this.m = b0Var9;
        this.n = v02;
        this.f43470o = o3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float f6;
        int i10;
        Q0.a0 a0Var = (Q0.a0) obj;
        V0 v02 = this.n;
        float f10 = v02.f43476c;
        boolean z5 = v02.f43475b;
        Q0.O o3 = this.f43470o;
        float density = o3.getDensity();
        q1.t layoutDirection = o3.getLayoutDirection();
        I.b0 b0Var = v02.f43477d;
        float f11 = T0.f43457a;
        Q0.a0.g(a0Var, this.f43469l, 0L);
        float f12 = f0.K.f44313b;
        Q0.b0 b0Var2 = this.m;
        int i11 = this.f43460c - (b0Var2 != null ? b0Var2.f12598b : 0);
        int R5 = Mj.a.R(b0Var.d() * density);
        int R10 = Mj.a.R(androidx.compose.foundation.layout.b.c(b0Var, layoutDirection) * density);
        float f13 = f0.K.f44314c * density;
        Q0.b0 b0Var3 = this.f43462e;
        if (b0Var3 != null) {
            Q0.a0.i(a0Var, b0Var3, 0, Math.round((1 + BitmapDescriptorFactory.HUE_RED) * ((i11 - b0Var3.f12598b) / 2.0f)));
        }
        Q0.b0 b0Var4 = this.f43467j;
        if (b0Var4 != null) {
            if (z5) {
                f6 = 2.0f;
                i10 = Math.round((1 + BitmapDescriptorFactory.HUE_RED) * ((i11 - b0Var4.f12598b) / 2.0f));
            } else {
                f6 = 2.0f;
                i10 = R5;
            }
            Q0.a0.i(a0Var, b0Var4, Mj.a.R(b0Var3 == null ? 0.0f : (1 - f10) * (b0Var3.f12597a - f13)) + R10, q1.s.h(f10, i10, -(b0Var4.f12598b / 2)));
        } else {
            f6 = 2.0f;
        }
        Q0.b0 b0Var5 = this.f43464g;
        if (b0Var5 != null) {
            Q0.a0.i(a0Var, b0Var5, b0Var3 != null ? b0Var3.f12597a : 0, T0.e(z5, i11, R5, b0Var4, b0Var5));
        }
        int i12 = (b0Var3 != null ? b0Var3.f12597a : 0) + (b0Var5 != null ? b0Var5.f12597a : 0);
        Q0.b0 b0Var6 = this.f43466i;
        Q0.a0.i(a0Var, b0Var6, i12, T0.e(z5, i11, R5, b0Var4, b0Var6));
        Q0.b0 b0Var7 = this.f43468k;
        if (b0Var7 != null) {
            Q0.a0.i(a0Var, b0Var7, i12, T0.e(z5, i11, R5, b0Var4, b0Var7));
        }
        int i13 = this.f43461d;
        Q0.b0 b0Var8 = this.f43463f;
        Q0.b0 b0Var9 = this.f43465h;
        if (b0Var9 != null) {
            Q0.a0.i(a0Var, b0Var9, (i13 - (b0Var8 != null ? b0Var8.f12597a : 0)) - b0Var9.f12597a, T0.e(z5, i11, R5, b0Var4, b0Var9));
        }
        if (b0Var8 != null) {
            Q0.a0.i(a0Var, b0Var8, i13 - b0Var8.f12597a, Math.round((1 + BitmapDescriptorFactory.HUE_RED) * ((i11 - b0Var8.f12598b) / f6)));
        }
        if (b0Var2 != null) {
            Q0.a0.i(a0Var, b0Var2, 0, i11);
        }
        return Unit.INSTANCE;
    }
}
