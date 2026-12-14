package Q0;

import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: Q0.u, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0714u implements N {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12680a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f12681b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map f12682c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function1 f12683d;

    public C0714u(int i10, int i11, Map map, Function1 function1) {
        this.f12680a = i10;
        this.f12681b = i11;
        this.f12682c = map;
        this.f12683d = function1;
    }

    @Override // Q0.N
    public final Map a() {
        return this.f12682c;
    }

    @Override // Q0.N
    public final void b() {
    }

    @Override // Q0.N
    public final Function1 c() {
        return this.f12683d;
    }

    @Override // Q0.N
    public final int getHeight() {
        return this.f12681b;
    }

    @Override // Q0.N
    public final int getWidth() {
        return this.f12680a;
    }
}
