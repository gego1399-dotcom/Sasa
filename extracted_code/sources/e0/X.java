package e0;

import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import z0.C5367e;

/* loaded from: classes3.dex */
public final class X extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f43481c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f43482d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X(float f6, long j10) {
        super(1);
        this.f43481c = f6;
        this.f43482d = j10;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C0.d dVar = (C0.d) obj;
        float f6 = this.f43481c;
        float f10 = 2;
        dVar.p(this.f43482d, q1.j.c(BitmapDescriptorFactory.HUE_RED, dVar.i0(f6) / f10), q1.j.c(C5367e.d(dVar.d()), dVar.i0(f6) / f10), dVar.i0(f6));
        return Unit.INSTANCE;
    }
}
