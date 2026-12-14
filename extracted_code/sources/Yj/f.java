package Yj;

import Jk.h;
import com.google.android.gms.internal.auth.AbstractC2093y;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.o;

/* loaded from: classes4.dex */
public final class f extends h {
    @Override // Jk.h
    public final List h() {
        c cVar = (c) this.f8577b;
        int ordinal = cVar.f18951g.ordinal();
        return ordinal != 0 ? ordinal != 1 ? CollectionsKt.emptyList() : o.h(AbstractC2093y.m(cVar, true)) : o.h(AbstractC2093y.m(cVar, false));
    }
}
