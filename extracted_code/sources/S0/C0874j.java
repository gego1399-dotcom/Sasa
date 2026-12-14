package S0;

import androidx.compose.ui.node.LayoutNode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* renamed from: S0.j, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0874j extends Lambda implements Function0 {

    /* renamed from: d, reason: collision with root package name */
    public static final C0874j f14832d;

    /* renamed from: e, reason: collision with root package name */
    public static final C0874j f14833e;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f14834c;

    static {
        int i10 = 0;
        f14832d = new C0874j(i10, 0);
        f14833e = new C0874j(i10, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0874j(int i10, int i11) {
        super(i10);
        this.f14834c = i11;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f14834c) {
            case 0:
                return new LayoutNode(2);
            default:
                return new LayoutNode(3);
        }
    }
}
