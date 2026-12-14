package V3;

import android.content.Context;
import android.content.ContextWrapper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* renamed from: V3.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0972b extends Lambda implements Function1 {

    /* renamed from: d, reason: collision with root package name */
    public static final C0972b f16644d;

    /* renamed from: e, reason: collision with root package name */
    public static final C0972b f16645e;

    /* renamed from: f, reason: collision with root package name */
    public static final C0972b f16646f;

    /* renamed from: g, reason: collision with root package name */
    public static final C0972b f16647g;

    /* renamed from: h, reason: collision with root package name */
    public static final C0972b f16648h;

    /* renamed from: i, reason: collision with root package name */
    public static final C0972b f16649i;

    /* renamed from: j, reason: collision with root package name */
    public static final C0972b f16650j;

    /* renamed from: k, reason: collision with root package name */
    public static final C0972b f16651k;

    /* renamed from: l, reason: collision with root package name */
    public static final C0972b f16652l;
    public static final C0972b m;
    public static final C0972b n;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f16653c;

    static {
        int i10 = 1;
        f16644d = new C0972b(i10, 0);
        f16645e = new C0972b(i10, 1);
        f16646f = new C0972b(i10, 2);
        f16647g = new C0972b(i10, 3);
        f16648h = new C0972b(i10, 4);
        f16649i = new C0972b(i10, 5);
        f16650j = new C0972b(i10, 6);
        f16651k = new C0972b(i10, 7);
        f16652l = new C0972b(i10, 8);
        m = new C0972b(i10, 9);
        n = new C0972b(i10, 10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0972b(int i10, int i11) {
        super(i10);
        this.f16653c = i11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f16653c) {
            case 0:
                Context it = (Context) obj;
                Intrinsics.d(it, "it");
                if (it instanceof ContextWrapper) {
                    return ((ContextWrapper) it).getBaseContext();
                }
                return null;
            case 1:
                Context it2 = (Context) obj;
                Intrinsics.d(it2, "it");
                if (it2 instanceof ContextWrapper) {
                    return ((ContextWrapper) it2).getBaseContext();
                }
                return null;
            case 2:
                P navOptions = (P) obj;
                Intrinsics.d(navOptions, "$this$navOptions");
                navOptions.f16616c = true;
                return Unit.INSTANCE;
            case 3:
                E destination = (E) obj;
                Intrinsics.d(destination, "destination");
                H h6 = destination.f16575b;
                if (h6 == null || h6.f16592k != destination.f16579f) {
                    return null;
                }
                return h6;
            case 4:
                E destination2 = (E) obj;
                Intrinsics.d(destination2, "destination");
                H h10 = destination2.f16575b;
                if (h10 == null || h10.f16592k != destination2.f16579f) {
                    return null;
                }
                return h10;
            case 5:
                C0974d anim = (C0974d) obj;
                Intrinsics.d(anim, "$this$anim");
                anim.f16655a = 0;
                anim.f16656b = 0;
                return Unit.INSTANCE;
            case 6:
                a0 popUpTo = (a0) obj;
                Intrinsics.d(popUpTo, "$this$popUpTo");
                popUpTo.f16643a = true;
                return Unit.INSTANCE;
            case 7:
                E it3 = (E) obj;
                Intrinsics.d(it3, "it");
                return Integer.valueOf(it3.f16579f);
            case 8:
                E it4 = (E) obj;
                Intrinsics.d(it4, "it");
                return it4.f16575b;
            case 9:
                E it5 = (E) obj;
                Intrinsics.d(it5, "it");
                if (!(it5 instanceof H)) {
                    return null;
                }
                H h11 = (H) it5;
                return h11.t(h11.f16592k, h11, false, null);
            default:
                P navOptions2 = (P) obj;
                Intrinsics.d(navOptions2, "$this$navOptions");
                navOptions2.f16615b = true;
                return Unit.INSTANCE;
        }
    }
}
