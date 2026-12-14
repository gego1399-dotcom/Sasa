package f0;

import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import h0.H0;
import h0.InterfaceC3475b0;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* renamed from: f0.h, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3240h extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f44347c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C3245m f44348d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3240h(C3245m c3245m, int i10) {
        super(0);
        this.f44347c = i10;
        this.f44348d = c3245m;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f44347c) {
            case 0:
                return this.f44348d.d();
            case 1:
                C3245m c3245m = this.f44348d;
                return new Pair(c3245m.d(), c3245m.f44365h.getValue());
            case 2:
                C3245m c3245m2 = this.f44348d;
                Object value = ((H0) c3245m2.f44369l).getValue();
                if (value != null) {
                    return value;
                }
                float e10 = c3245m2.e();
                InterfaceC3475b0 interfaceC3475b0 = c3245m2.f44364g;
                if (Float.isNaN(e10)) {
                    return ((H0) interfaceC3475b0).getValue();
                }
                Object value2 = ((H0) interfaceC3475b0).getValue();
                v d7 = c3245m2.d();
                float c2 = d7.c(value2);
                if (c2 != e10 && !Float.isNaN(c2)) {
                    if (c2 < e10) {
                        Object b7 = d7.b(e10, true);
                        if (b7 != null) {
                            return b7;
                        }
                    } else {
                        Object b8 = d7.b(e10, false);
                        if (b8 != null) {
                            return b8;
                        }
                    }
                }
                return value2;
            case 3:
                C3245m c3245m3 = this.f44348d;
                float c4 = c3245m3.d().c(((H0) c3245m3.f44364g).getValue());
                float c10 = c3245m3.d().c(c3245m3.f44366i.getValue()) - c4;
                float abs = Math.abs(c10);
                float f6 = 1.0f;
                if (!Float.isNaN(abs) && abs > 1.0E-6f) {
                    float g8 = (c3245m3.g() - c4) / c10;
                    if (g8 < 1.0E-6f) {
                        f6 = BitmapDescriptorFactory.HUE_RED;
                    } else if (g8 <= 0.999999f) {
                        f6 = g8;
                    }
                }
                return Float.valueOf(f6);
            default:
                C3245m c3245m4 = this.f44348d;
                Object value3 = ((H0) c3245m4.f44369l).getValue();
                if (value3 != null) {
                    return value3;
                }
                float e11 = c3245m4.e();
                InterfaceC3475b0 interfaceC3475b02 = c3245m4.f44364g;
                return !Float.isNaN(e11) ? c3245m4.c(e11, BitmapDescriptorFactory.HUE_RED, ((H0) interfaceC3475b02).getValue()) : ((H0) interfaceC3475b02).getValue();
        }
    }
}
