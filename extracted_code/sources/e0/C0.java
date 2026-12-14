package e0;

import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes3.dex */
public final class C0 extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f43150c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f43151d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t1 f43152e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0(float f6, long j10, t1 t1Var) {
        super(1);
        this.f43150c = f6;
        this.f43151d = j10;
        this.f43152e = t1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        f0.o oVar = (f0.o) obj;
        float f6 = this.f43150c;
        Float valueOf = Float.valueOf(f6);
        LinkedHashMap linkedHashMap = oVar.f44371a;
        LinkedHashMap linkedHashMap2 = oVar.f44371a;
        linkedHashMap.put(u1.f43764a, valueOf);
        int i10 = (int) (this.f43151d & 4294967295L);
        float f10 = i10;
        if (f10 > f6 / 2 && !this.f43152e.f43755a) {
            linkedHashMap2.put(u1.f43766c, Float.valueOf(f6 / 2.0f));
        }
        if (i10 != 0) {
            linkedHashMap2.put(u1.f43765b, Float.valueOf(Math.max(BitmapDescriptorFactory.HUE_RED, f6 - f10)));
        }
        return Unit.INSTANCE;
    }
}
