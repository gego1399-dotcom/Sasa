package V9;

import P.Y;
import aa.C1135a;
import aa.C1136b;
import aa.C1138d;
import i1.InterfaceC3644G;
import kotlin.jvm.internal.Intrinsics;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final class e implements L8.a {

    /* renamed from: a, reason: collision with root package name */
    public final L8.a f16916a;

    /* renamed from: b, reason: collision with root package name */
    public final L8.a f16917b;

    /* renamed from: c, reason: collision with root package name */
    public final L8.a f16918c;

    public e(L8.a containerMapper, L8.a textLabelStyleMapper, L8.a inputFieldStyleMapper) {
        Intrinsics.d(containerMapper, "containerMapper");
        Intrinsics.d(textLabelStyleMapper, "textLabelStyleMapper");
        Intrinsics.d(inputFieldStyleMapper, "inputFieldStyleMapper");
        this.f16916a = containerMapper;
        this.f16917b = textLabelStyleMapper;
        this.f16918c = inputFieldStyleMapper;
    }

    @Override // L8.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C1135a a(Z9.d from) {
        C1138d c1138d;
        Intrinsics.d(from, "from");
        Z9.g gVar = from.f19194b;
        if (gVar == null || (c1138d = (C1138d) this.f16917b.a(gVar)) == null) {
            c1138d = new C1138d(0, 127, null);
        }
        C1136b c1136b = (C1136b) this.f16918c.a(from.f19193a);
        Y y6 = from.f19196d;
        if (y6 == null) {
            y6 = c1136b.f19871h;
        }
        Y y10 = y6;
        InterfaceC3644G interfaceC3644G = from.f19197e;
        if (interfaceC3644G == null) {
            interfaceC3644G = c1136b.f19870g;
        }
        return new C1135a(C1136b.a(c1136b, null, null, interfaceC3644G, y10, 32575), c1138d, (InterfaceC4837r) this.f16916a.a(from.f19198f));
    }
}
