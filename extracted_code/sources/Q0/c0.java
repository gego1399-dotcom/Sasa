package Q0;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes3.dex */
public final class c0 extends Lambda implements Function1 {

    /* renamed from: d, reason: collision with root package name */
    public static final c0 f12604d;

    /* renamed from: e, reason: collision with root package name */
    public static final c0 f12605e;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f12606c;

    static {
        int i10 = 1;
        f12604d = new c0(i10, 0);
        f12605e = new c0(i10, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c0(int i10, int i11) {
        super(i10);
        this.f12606c = i11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.f12606c) {
            case 0:
                break;
            default:
                break;
        }
        return Unit.INSTANCE;
    }
}
