package t2;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: t2.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4847e extends AbstractC4845c {
    public C4847e(AbstractC4845c initialExtras) {
        Intrinsics.d(initialExtras, "initialExtras");
        LinkedHashMap initialExtras2 = initialExtras.f55089a;
        Intrinsics.d(initialExtras2, "initialExtras");
        this.f55089a.putAll(initialExtras2);
    }

    @Override // t2.AbstractC4845c
    public final Object a(InterfaceC4844b interfaceC4844b) {
        return this.f55089a.get(interfaceC4844b);
    }

    public /* synthetic */ C4847e(int i10) {
        this(C4843a.f55088b);
    }
}
