package ha;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ha.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3563b implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46189a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function2 f46190b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f46191c;

    public /* synthetic */ C3563b(int i10, int i11, Function2 function2) {
        this.f46189a = i11;
        this.f46190b = function2;
        this.f46191c = i10;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String it = (String) obj;
        switch (this.f46189a) {
            case 0:
                Intrinsics.d(it, "it");
                this.f46190b.invoke(Integer.valueOf(this.f46191c), it);
                break;
            case 1:
                Intrinsics.d(it, "it");
                this.f46190b.invoke(Integer.valueOf(this.f46191c), it);
                break;
            default:
                Intrinsics.d(it, "it");
                this.f46190b.invoke(Integer.valueOf(this.f46191c), it);
                break;
        }
        return Unit.INSTANCE;
    }
}
