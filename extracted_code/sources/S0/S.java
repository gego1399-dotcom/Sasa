package S0;

import java.util.Map;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public final class S implements Q0.N {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14700a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f14701b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map f14702c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function1 f14703d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function1 f14704e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.node.c f14705f;

    public S(int i10, int i11, Map map, Function1 function1, Function1 function12, androidx.compose.ui.node.c cVar) {
        this.f14700a = i10;
        this.f14701b = i11;
        this.f14702c = map;
        this.f14703d = function1;
        this.f14704e = function12;
        this.f14705f = cVar;
    }

    @Override // Q0.N
    public final Map a() {
        return this.f14702c;
    }

    @Override // Q0.N
    public final void b() {
        this.f14704e.invoke(this.f14705f.f21013l);
    }

    @Override // Q0.N
    public final Function1 c() {
        return this.f14703d;
    }

    @Override // Q0.N
    public final int getHeight() {
        return this.f14701b;
    }

    @Override // Q0.N
    public final int getWidth() {
        return this.f14700a;
    }
}
