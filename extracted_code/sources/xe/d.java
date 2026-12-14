package Xe;

import B.O0;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class d extends O0 {

    /* renamed from: b, reason: collision with root package name */
    public c f18325b;

    public final void b3() {
        c cVar = this.f18325b;
        b bVar = cVar.f18321b;
        synchronized (bVar.f18320d) {
            bVar.f18319c.clear();
            df.b bVar2 = bVar.f18320d;
            bVar2.f42473d = null;
            LinkedHashSet linkedHashSet = bVar2.f42472c;
            if (linkedHashSet != null) {
                Intrinsics.checkNotNull(linkedHashSet);
                linkedHashSet.clear();
            }
        }
        cVar.f18322c.h(-1);
    }
}
