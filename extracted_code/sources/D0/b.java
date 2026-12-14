package D0;

import A0.C0076u;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes3.dex */
public final class b extends Lambda implements Function1 {

    /* renamed from: d, reason: collision with root package name */
    public static final b f3055d;

    /* renamed from: e, reason: collision with root package name */
    public static final b f3056e;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f3057c;

    static {
        int i10 = 1;
        f3055d = new b(i10, 0);
        f3056e = new b(i10, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(int i10, int i11) {
        super(i10);
        this.f3057c = i11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f3057c) {
            case 0:
                break;
            default:
                C0.d.g0((C0.d) obj, C0076u.f325g, 0L, BitmapDescriptorFactory.HUE_RED, 126);
                break;
        }
        return Unit.INSTANCE;
    }
}
