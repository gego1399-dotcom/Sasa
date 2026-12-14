package u1;

import Rj.x;
import a1.C1111k;
import a1.InterfaceC1098A;
import a1.z;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* renamed from: u1.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4896b extends Lambda implements Function1 {

    /* renamed from: d, reason: collision with root package name */
    public static final C4896b f55304d;

    /* renamed from: e, reason: collision with root package name */
    public static final C4896b f55305e;

    /* renamed from: f, reason: collision with root package name */
    public static final C4896b f55306f;

    /* renamed from: g, reason: collision with root package name */
    public static final C4896b f55307g;

    /* renamed from: h, reason: collision with root package name */
    public static final C4896b f55308h;

    /* renamed from: i, reason: collision with root package name */
    public static final C4896b f55309i;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f55310c;

    static {
        int i10 = 1;
        f55304d = new C4896b(i10, 0);
        f55305e = new C4896b(i10, 1);
        f55306f = new C4896b(i10, 2);
        f55307g = new C4896b(i10, 3);
        f55308h = new C4896b(i10, 4);
        f55309i = new C4896b(i10, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4896b(int i10, int i11) {
        super(i10);
        this.f55310c = i11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f55310c) {
            case 0:
                x[] xVarArr = a1.x.f19737a;
                z zVar = a1.v.f19731w;
                Unit unit = Unit.INSTANCE;
                ((C1111k) ((InterfaceC1098A) obj)).s(zVar, unit);
                break;
            case 1:
                ((Number) obj).longValue();
                break;
            case 2:
                break;
            case 3:
                x[] xVarArr2 = a1.x.f19737a;
                z zVar2 = a1.v.f19730v;
                Unit unit2 = Unit.INSTANCE;
                ((C1111k) ((InterfaceC1098A) obj)).s(zVar2, unit2);
                break;
            case 4:
                break;
            default:
                r rVar = (r) obj;
                if (rVar.isAttachedToWindow()) {
                    rVar.n();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
