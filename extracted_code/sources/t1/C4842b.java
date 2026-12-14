package t1;

import T0.RunnableC0934w;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* renamed from: t1.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4842b extends Lambda implements Function1 {

    /* renamed from: d, reason: collision with root package name */
    public static final C4842b f55014d;

    /* renamed from: e, reason: collision with root package name */
    public static final C4842b f55015e;

    /* renamed from: f, reason: collision with root package name */
    public static final C4842b f55016f;

    /* renamed from: g, reason: collision with root package name */
    public static final C4842b f55017g;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f55018c;

    static {
        int i10 = 1;
        f55014d = new C4842b(i10, 0);
        f55015e = new C4842b(i10, 1);
        f55016f = new C4842b(i10, 2);
        f55017g = new C4842b(i10, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4842b(int i10, int i11) {
        super(i10);
        this.f55018c = i11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f55018c) {
            case 0:
                h hVar = (h) obj;
                hVar.getHandler().post(new RunnableC0934w(4, hVar.f55048q));
                break;
            case 1:
                break;
            case 2:
                break;
            default:
                break;
        }
        return Unit.INSTANCE;
    }
}
