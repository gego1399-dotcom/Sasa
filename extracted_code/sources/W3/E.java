package W3;

import V3.C0983m;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import h0.O0;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes3.dex */
public final class E extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f17470c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ O0 f17471d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ E(O0 o02, int i10) {
        super(0);
        this.f17470c = i10;
        this.f17471d = o02;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f17470c) {
            case 0:
                List list = (List) this.f17471d.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (Intrinsics.areEqual(((C0983m) obj).f16670b.f16574a, "composable")) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            case 1:
                return Boolean.valueOf(((Number) this.f17471d.getValue()).floatValue() > BitmapDescriptorFactory.HUE_RED);
            default:
                return Boolean.valueOf(((Number) this.f17471d.getValue()).floatValue() > BitmapDescriptorFactory.HUE_RED);
        }
    }
}
