package com.incognia.internal;

import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.FilesKt__FileReadWriteKt;

/* loaded from: classes.dex */
public final class LV implements P0 {

    /* renamed from: b, reason: collision with root package name */
    public final Lazy f35849b = LazyKt.lazy(jsq.f37517b);

    public LV(Pp pp) {
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f35849b.getValue();
    }

    @Override // com.incognia.internal.P0
    public final boolean b() {
        return true;
    }

    @Override // com.incognia.internal.P0
    public final void b(yE yEVar, WA wa2) {
        Object m66constructorimpl;
        Object m66constructorimpl2;
        String readText$default;
        try {
            Result.Companion companion = Result.INSTANCE;
            try {
                readText$default = FilesKt__FileReadWriteKt.readText$default(new File((String) wGk.N17.getValue()), null, 1, null);
                m66constructorimpl2 = Result.m66constructorimpl(readText$default);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                m66constructorimpl2 = Result.m66constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m72isFailureimpl(m66constructorimpl2)) {
                m66constructorimpl2 = null;
            }
            String str = (String) m66constructorimpl2;
            m66constructorimpl = Result.m66constructorimpl(new P7R((String) this.f35849b.getValue(), str, new Hnm(new Eq(str))));
        } catch (Throwable th3) {
            Result.Companion companion3 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th3));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit = Unit.INSTANCE;
    }
}
