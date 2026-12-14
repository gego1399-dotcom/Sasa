package S0;

import androidx.compose.ui.node.NodeCoordinator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import t0.AbstractC4836q;

/* loaded from: classes3.dex */
public final class k0 extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ NodeCoordinator f14851c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractC4836q f14852d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0864e f14853e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f14854f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C0887w f14855g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f14856h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f14857i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ float f14858j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(NodeCoordinator nodeCoordinator, AbstractC4836q abstractC4836q, C0864e c0864e, long j10, C0887w c0887w, int i10, boolean z5, float f6) {
        super(0);
        this.f14851c = nodeCoordinator;
        this.f14852d = abstractC4836q;
        this.f14853e = c0864e;
        this.f14854f = j10;
        this.f14855g = c0887w;
        this.f14856h = i10;
        this.f14857i = z5;
        this.f14858j = f6;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        AbstractC4836q c2 = AbstractC0882q.c(this.f14852d, this.f14853e.c());
        C0866f c0866f = NodeCoordinator.f20973K;
        this.f14851c.d1(c2, this.f14853e, this.f14854f, this.f14855g, this.f14856h, this.f14857i, this.f14858j, false);
        return Unit.INSTANCE;
    }
}
