package B0;

import androidx.room.I;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes3.dex */
public final class p extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f1383c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f1384d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p(q qVar, int i10) {
        super(1);
        this.f1383c = i10;
        this.f1384d = qVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f1383c) {
            case 0:
                double doubleValue = ((Number) obj).doubleValue();
                return Double.valueOf(this.f1384d.n.b(I.S(doubleValue, r10.f1387e, r10.f1388f)));
            default:
                return Double.valueOf(I.S(this.f1384d.f1393k.b(((Number) obj).doubleValue()), r10.f1387e, r10.f1388f));
        }
    }
}
