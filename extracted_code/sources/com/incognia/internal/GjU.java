package com.incognia.internal;

import java.io.File;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;

/* loaded from: classes.dex */
public final class GjU implements P0 {

    /* renamed from: b, reason: collision with root package name */
    public final Lazy f35595b = LazyKt.lazy(gL3.f37262b);

    public GjU(TJd tJd) {
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f35595b.getValue();
    }

    @Override // com.incognia.internal.P0
    public final boolean b() {
        return true;
    }

    @Override // com.incognia.internal.P0
    public final void b(yE yEVar, WA wa2) {
        Object m66constructorimpl;
        File[] listFiles;
        List p22;
        try {
            Result.Companion companion = Result.INSTANCE;
            List list = null;
            try {
                File file = new File((String) wGk.xSP.getValue());
                if (!file.isDirectory()) {
                    file = null;
                }
                list = (file == null || (listFiles = file.listFiles()) == null || (p22 = al.m.p2(al.m.o2(ArraysKt.p(listFiles), pCE.f37848b))) == null) ? CollectionsKt.emptyList() : p22;
            } catch (Throwable unused) {
            }
            m66constructorimpl = Result.m66constructorimpl(new P7R((String) this.f35595b.getValue(), list, new QUz(new fC(list))));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit = Unit.INSTANCE;
    }
}
