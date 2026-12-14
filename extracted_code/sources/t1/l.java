package t1;

import androidx.compose.ui.node.LayoutNode;
import androidx.lifecycle.InterfaceC1349x;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import q1.InterfaceC4633e;
import q1.t;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final class l extends Lambda implements Function2 {

    /* renamed from: d, reason: collision with root package name */
    public static final l f55062d;

    /* renamed from: e, reason: collision with root package name */
    public static final l f55063e;

    /* renamed from: f, reason: collision with root package name */
    public static final l f55064f;

    /* renamed from: g, reason: collision with root package name */
    public static final l f55065g;

    /* renamed from: h, reason: collision with root package name */
    public static final l f55066h;

    /* renamed from: i, reason: collision with root package name */
    public static final l f55067i;

    /* renamed from: j, reason: collision with root package name */
    public static final l f55068j;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f55069c;

    static {
        int i10 = 2;
        f55062d = new l(i10, 0);
        f55063e = new l(i10, 1);
        f55064f = new l(i10, 2);
        f55065g = new l(i10, 3);
        f55066h = new l(i10, 4);
        f55067i = new l(i10, 5);
        f55068j = new l(i10, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l(int i10, int i11) {
        super(i10);
        this.f55069c = i11;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i10;
        switch (this.f55069c) {
            case 0:
                androidx.compose.ui.viewinterop.a.c((LayoutNode) obj).setUpdateBlock((Function1) obj2);
                return Unit.INSTANCE;
            case 1:
                androidx.compose.ui.viewinterop.a.c((LayoutNode) obj).setReleaseBlock((Function1) obj2);
                return Unit.INSTANCE;
            case 2:
                androidx.compose.ui.viewinterop.a.c((LayoutNode) obj).setModifier((InterfaceC4837r) obj2);
                return Unit.INSTANCE;
            case 3:
                androidx.compose.ui.viewinterop.a.c((LayoutNode) obj).setDensity((InterfaceC4633e) obj2);
                return Unit.INSTANCE;
            case 4:
                androidx.compose.ui.viewinterop.a.c((LayoutNode) obj).setLifecycleOwner((InterfaceC1349x) obj2);
                return Unit.INSTANCE;
            case 5:
                androidx.compose.ui.viewinterop.a.c((LayoutNode) obj).setSavedStateRegistryOwner((m4.f) obj2);
                return Unit.INSTANCE;
            default:
                q c2 = androidx.compose.ui.viewinterop.a.c((LayoutNode) obj);
                int ordinal = ((t) obj2).ordinal();
                if (ordinal != 0) {
                    i10 = 1;
                    if (ordinal != 1) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    i10 = 0;
                }
                c2.setLayoutDirection(i10);
                return Unit.INSTANCE;
        }
    }
}
