package S0;

import androidx.compose.ui.node.NodeCoordinator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import t0.AbstractC4836q;

/* renamed from: S0.j0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0875j0 extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ NodeCoordinator f14835c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractC4836q f14836d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0864e f14837e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f14838f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C0887w f14839g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f14840h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f14841i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ float f14842j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f14843k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0875j0(NodeCoordinator nodeCoordinator, AbstractC4836q abstractC4836q, C0864e c0864e, long j10, C0887w c0887w, int i10, boolean z5, float f6, boolean z6) {
        super(0);
        this.f14835c = nodeCoordinator;
        this.f14836d = abstractC4836q;
        this.f14837e = c0864e;
        this.f14838f = j10;
        this.f14839g = c0887w;
        this.f14840h = i10;
        this.f14841i = z5;
        this.f14842j = f6;
        this.f14843k = z6;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        AbstractC4836q c2 = AbstractC0882q.c(this.f14836d, this.f14837e.c());
        C0866f c0866f = NodeCoordinator.f20973K;
        this.f14835c.d1(c2, this.f14837e, this.f14838f, this.f14839g, this.f14840h, this.f14841i, this.f14842j, this.f14843k);
        return Unit.INSTANCE;
    }
}
