package e0;

import a1.C1111k;
import a1.InterfaceC1098A;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* renamed from: e0.g, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3107g extends Lambda implements Function1 {

    /* renamed from: d, reason: collision with root package name */
    public static final C3107g f43587d;

    /* renamed from: e, reason: collision with root package name */
    public static final C3107g f43588e;

    /* renamed from: f, reason: collision with root package name */
    public static final C3107g f43589f;

    /* renamed from: g, reason: collision with root package name */
    public static final C3107g f43590g;

    /* renamed from: h, reason: collision with root package name */
    public static final C3107g f43591h;

    /* renamed from: i, reason: collision with root package name */
    public static final C3107g f43592i;

    /* renamed from: j, reason: collision with root package name */
    public static final C3107g f43593j;

    /* renamed from: k, reason: collision with root package name */
    public static final C3107g f43594k;

    /* renamed from: l, reason: collision with root package name */
    public static final C3107g f43595l;
    public static final C3107g m;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f43596c;

    static {
        int i10 = 1;
        f43587d = new C3107g(i10, 0);
        f43588e = new C3107g(i10, 1);
        f43589f = new C3107g(i10, 2);
        f43590g = new C3107g(i10, 3);
        f43591h = new C3107g(i10, 4);
        f43592i = new C3107g(i10, 5);
        f43593j = new C3107g(i10, 6);
        f43594k = new C3107g(i10, 7);
        f43595l = new C3107g(i10, 8);
        m = new C3107g(i10, 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3107g(int i10, int i11) {
        super(i10);
        this.f43596c = i11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f43596c) {
            case 0:
                return Unit.INSTANCE;
            case 1:
                a1.x.c((InterfaceC1098A) obj, 0);
                return Unit.INSTANCE;
            case 2:
                a1.x.d((InterfaceC1098A) obj);
                return Unit.INSTANCE;
            case 3:
                Rj.x[] xVarArr = a1.x.f19737a;
                a1.z zVar = a1.v.f19731w;
                Unit unit = Unit.INSTANCE;
                ((C1111k) ((InterfaceC1098A) obj)).s(zVar, unit);
                return unit;
            case 4:
                return Unit.INSTANCE;
            case 5:
                B.P p10 = (B.P) obj;
                p10.f1060a = 1332;
                p10.a(0, Float.valueOf(BitmapDescriptorFactory.HUE_RED)).f1058b = AbstractC3091a1.f43518c;
                p10.a(666, Float.valueOf(290.0f));
                return Unit.INSTANCE;
            case 6:
                B.P p11 = (B.P) obj;
                p11.f1060a = 1332;
                p11.a(666, Float.valueOf(BitmapDescriptorFactory.HUE_RED)).f1058b = AbstractC3091a1.f43518c;
                p11.a(p11.f1060a, Float.valueOf(290.0f));
                return Unit.INSTANCE;
            case 7:
                return Unit.INSTANCE;
            case 8:
                Rj.x[] xVarArr2 = a1.x.f19737a;
                a1.z zVar2 = a1.v.f19723l;
                Rj.x xVar = a1.x.f19737a[5];
                zVar2.a((InterfaceC1098A) obj, Boolean.TRUE);
                return Unit.INSTANCE;
            default:
                List list = (List) obj;
                return new J1(((Number) list.get(0)).floatValue(), ((Number) list.get(1)).floatValue(), ((Number) list.get(2)).floatValue());
        }
    }
}
