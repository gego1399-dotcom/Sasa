package Z0;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes3.dex */
public final class b extends Lambda implements Function1 {

    /* renamed from: d, reason: collision with root package name */
    public static final b f19053d;

    /* renamed from: e, reason: collision with root package name */
    public static final b f19054e;

    /* renamed from: f, reason: collision with root package name */
    public static final b f19055f;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f19056c;

    static {
        int i10 = 1;
        f19053d = new b(i10, 0);
        f19054e = new b(i10, 1);
        f19055f = new b(i10, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(int i10, int i11) {
        super(i10);
        this.f19056c = i11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f19056c) {
            case 0:
                ((Number) obj).longValue();
                return Unit.INSTANCE;
            case 1:
                return Integer.valueOf(((h) obj).f19074b);
            default:
                return Integer.valueOf(((h) obj).f19075c.b());
        }
    }
}
