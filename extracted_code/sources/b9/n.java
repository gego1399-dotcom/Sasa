package B9;

import kotlin.jvm.internal.Intrinsics;
import rh.InterfaceC4723b;
import rh.InterfaceC4725d;

/* loaded from: classes3.dex */
public final class n implements InterfaceC4723b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1743a;

    /* renamed from: b, reason: collision with root package name */
    public final Tc.e f1744b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC4725d f1745c;

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC4725d f1746d;

    public /* synthetic */ n(Tc.e eVar, InterfaceC4725d interfaceC4725d, InterfaceC4725d interfaceC4725d2, int i10) {
        this.f1743a = i10;
        this.f1744b = eVar;
        this.f1745c = interfaceC4725d;
        this.f1746d = interfaceC4725d2;
    }

    @Override // wj.InterfaceC5121a
    public final Object get() {
        switch (this.f1743a) {
            case 0:
                L8.a containerMapper = (L8.a) this.f1745c.get();
                L8.a textLabelMapper = (L8.a) this.f1746d.get();
                this.f1744b.getClass();
                Intrinsics.d(containerMapper, "containerMapper");
                Intrinsics.d(textLabelMapper, "textLabelMapper");
                return new V9.b(containerMapper, textLabelMapper);
            default:
                V9.h textLabelMapper2 = (V9.h) this.f1745c.get();
                V9.f inputFieldStateMapper = (V9.f) this.f1746d.get();
                this.f1744b.getClass();
                Intrinsics.d(textLabelMapper2, "textLabelMapper");
                Intrinsics.d(inputFieldStateMapper, "inputFieldStateMapper");
                return new V9.d(textLabelMapper2, inputFieldStateMapper);
        }
    }
}
