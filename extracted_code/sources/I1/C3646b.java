package i1;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* renamed from: i1.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3646b extends Lambda implements Function1 {

    /* renamed from: d, reason: collision with root package name */
    public static final C3646b f46581d;

    /* renamed from: e, reason: collision with root package name */
    public static final C3646b f46582e;

    /* renamed from: f, reason: collision with root package name */
    public static final C3646b f46583f;

    /* renamed from: g, reason: collision with root package name */
    public static final C3646b f46584g;

    /* renamed from: h, reason: collision with root package name */
    public static final C3646b f46585h;

    /* renamed from: i, reason: collision with root package name */
    public static final C3646b f46586i;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f46587c;

    static {
        int i10 = 1;
        f46581d = new C3646b(i10, 0);
        f46582e = new C3646b(i10, 1);
        f46583f = new C3646b(i10, 2);
        f46584g = new C3646b(i10, 3);
        f46585h = new C3646b(i10, 4);
        f46586i = new C3646b(i10, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3646b(int i10, int i11) {
        super(i10);
        this.f46587c = i11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        switch (this.f46587c) {
            case 0:
                float[] fArr = ((A0.F) obj).f232a;
                break;
            case 1:
                float[] fArr2 = ((A0.F) obj).f232a;
                break;
            case 2:
                break;
            case 3:
                int i10 = ((j) obj).f46610a;
                break;
            case 4:
                break;
            default:
                int i11 = ((j) obj).f46610a;
                break;
        }
        return Unit.INSTANCE;
    }
}
