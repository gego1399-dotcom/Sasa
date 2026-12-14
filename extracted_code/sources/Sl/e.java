package sl;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import q1.AbstractC4630b;
import ul.C5007a;
import wl.y0;

/* loaded from: classes4.dex */
public final /* synthetic */ class e implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f54954a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f54955b;

    public /* synthetic */ e(f fVar, int i10) {
        this.f54954a = i10;
        this.f54955b = fVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C5007a buildSerialDescriptor = (C5007a) obj;
        switch (this.f54954a) {
            case 0:
                Intrinsics.d(buildSerialDescriptor, "$this$buildSerialDescriptor");
                C5007a.a(buildSerialDescriptor, "type", y0.f57263b);
                StringBuilder sb2 = new StringBuilder("kotlinx.serialization.Sealed<");
                f fVar = this.f54955b;
                sb2.append(fVar.f54956a.v());
                sb2.append('>');
                e eVar = new e(fVar, 1);
                C5007a.a(buildSerialDescriptor, AppMeasurementSdk.ConditionalUserProperty.VALUE, AbstractC4630b.f(sb2.toString(), ul.i.f56471k, new SerialDescriptor[0], eVar));
                List list = fVar.f54957b;
                Intrinsics.d(list, "<set-?>");
                buildSerialDescriptor.f56443b = list;
                break;
            default:
                Intrinsics.d(buildSerialDescriptor, "$this$buildSerialDescriptor");
                for (Map.Entry entry : this.f54955b.f54960e.entrySet()) {
                    C5007a.a(buildSerialDescriptor, (String) entry.getKey(), ((KSerializer) entry.getValue()).getDescriptor());
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
