package A;

import B.AbstractC0130d;
import B.C0;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import h0.O0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* renamed from: A.w, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0053w extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f212c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f213d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f214e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0053w(long j10, O0 o02) {
        super(1);
        this.f212c = 2;
        this.f214e = j10;
        this.f213d = o02;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long j10;
        B.A a2;
        long j11;
        switch (this.f212c) {
            case 0:
                C0 c0 = (C0) obj;
                Object b7 = c0.b();
                C0054x c0054x = (C0054x) this.f213d;
                if (Intrinsics.areEqual(b7, c0054x.f217q.b())) {
                    j10 = q1.r.a(c0054x.f218r, androidx.compose.animation.a.f20659a) ? this.f214e : c0054x.f218r;
                } else {
                    O0 o02 = (O0) c0054x.f217q.f222d.g(c0.b());
                    j10 = o02 != null ? ((q1.r) o02.getValue()).f54258a : 0L;
                }
                O0 o03 = (O0) c0054x.f217q.f222d.g(c0.a());
                long j12 = o03 != null ? ((q1.r) o03.getValue()).f54258a : 0L;
                r0 r0Var = (r0) c0054x.f216p.getValue();
                return (r0Var == null || (a2 = (B.A) r0Var.f198a.invoke(new q1.r(j10), new q1.r(j12))) == null) ? AbstractC0130d.i(400.0f, null, 5) : a2;
            case 1:
                C0054x c0054x2 = (C0054x) this.f213d;
                if (Intrinsics.areEqual(obj, c0054x2.f217q.b())) {
                    j11 = q1.r.a(c0054x2.f218r, androidx.compose.animation.a.f20659a) ? this.f214e : c0054x2.f218r;
                } else {
                    O0 o04 = (O0) c0054x2.f217q.f222d.g(obj);
                    j11 = o04 != null ? ((q1.r) o04.getValue()).f54258a : 0L;
                }
                return new q1.r(j11);
            default:
                C0.d.g0((C0.d) obj, this.f214e, 0L, androidx.room.I.T(((Number) ((O0) this.f213d).getValue()).floatValue(), BitmapDescriptorFactory.HUE_RED, 1.0f), 118);
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0053w(C0054x c0054x, long j10, int i10) {
        super(1);
        this.f212c = i10;
        this.f213d = c0054x;
        this.f214e = j10;
    }
}
