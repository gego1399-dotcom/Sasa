package e0;

import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes3.dex */
public final class X0 extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f43483c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0.h f43484d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0.O0 f43485e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h0.O0 f43486f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h0.O0 f43487g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ h0.O0 f43488h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ float f43489i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ long f43490j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X0(long j10, C0.h hVar, B.G g8, B.G g9, B.G g10, B.G g11, float f6, long j11) {
        super(1);
        this.f43483c = j10;
        this.f43484d = hVar;
        this.f43485e = g8;
        this.f43486f = g9;
        this.f43487g = g10;
        this.f43488h = g11;
        this.f43489i = f6;
        this.f43490j = j11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float f6;
        C0.d dVar = (C0.d) obj;
        long j10 = this.f43483c;
        C0.h hVar = this.f43484d;
        AbstractC3091a1.b(dVar, BitmapDescriptorFactory.HUE_RED, 360.0f, j10, hVar);
        float floatValue = (((Number) this.f43485e.getValue()).floatValue() * 216.0f) % 360.0f;
        float floatValue2 = ((Number) this.f43486f.getValue()).floatValue();
        h0.O0 o02 = this.f43487g;
        float abs = Math.abs(floatValue2 - ((Number) o02.getValue()).floatValue());
        float floatValue3 = ((Number) o02.getValue()).floatValue() + ((Number) this.f43488h.getValue()).floatValue() + (floatValue - 90.0f);
        if (hVar.f2209c == 0) {
            f6 = BitmapDescriptorFactory.HUE_RED;
        } else {
            f6 = ((this.f43489i / (AbstractC3091a1.f43517b / 2)) * 57.29578f) / 2.0f;
        }
        AbstractC3091a1.b(dVar, floatValue3 + f6, Math.max(abs, 0.1f), this.f43490j, hVar);
        return Unit.INSTANCE;
    }
}
