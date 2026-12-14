package Q0;

import S0.C0888x;
import androidx.compose.ui.node.LayoutNode;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public final class C implements N {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12540a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f12541b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map f12542c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function1 f12543d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ D f12544e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ I f12545f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Function1 f12546g;

    public C(int i10, int i11, Map map, Function1 function1, D d7, I i12, Function1 function12) {
        this.f12540a = i10;
        this.f12541b = i11;
        this.f12542c = map;
        this.f12543d = function1;
        this.f12544e = d7;
        this.f12545f = i12;
        this.f12546g = function12;
    }

    @Override // Q0.N
    public final Map a() {
        return this.f12542c;
    }

    @Override // Q0.N
    public final void b() {
        C0888x c0888x;
        LayoutNode layoutNode = this.f12545f.f12561a;
        boolean B10 = this.f12544e.B();
        Function1 function1 = this.f12546g;
        if (!B10 || (c0888x = ((androidx.compose.ui.node.a) layoutNode.f20938E.f14817d).f21002S) == null) {
            function1.invoke(((androidx.compose.ui.node.a) layoutNode.f20938E.f14817d).f21013l);
        } else {
            function1.invoke(c0888x.f21013l);
        }
    }

    @Override // Q0.N
    public final Function1 c() {
        return this.f12543d;
    }

    @Override // Q0.N
    public final int getHeight() {
        return this.f12541b;
    }

    @Override // Q0.N
    public final int getWidth() {
        return this.f12540a;
    }
}
