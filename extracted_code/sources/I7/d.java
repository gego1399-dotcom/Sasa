package I7;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public final class d implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7602a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f7603b;

    public /* synthetic */ d(int i10, List list) {
        this.f7602a = i10;
        this.f7603b = list;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f7602a) {
            case 0:
                this.f7603b.get(((Number) obj).intValue());
                break;
            case 1:
                this.f7603b.get(((Number) obj).intValue());
                break;
            case 2:
                this.f7603b.get(((Number) obj).intValue());
                break;
            default:
                this.f7603b.get(((Number) obj).intValue());
                break;
        }
        return null;
    }
}
