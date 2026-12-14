package com.incognia.internal;

import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class Jr implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final Lazy f35759W = LazyKt.lazy(S9v.f36376b);

    /* renamed from: b, reason: collision with root package name */
    public final BDO f35760b;

    public Jr(BDO bdo) {
        this.f35760b = bdo;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f35759W.getValue();
    }

    @Override // com.incognia.internal.P0
    public final boolean b() {
        return true;
    }

    @Override // com.incognia.internal.P0
    public final void b(yE yEVar, WA wa2) {
        Object m66constructorimpl;
        String str;
        File filesDir;
        File absoluteFile;
        try {
            Result.Companion companion = Result.INSTANCE;
            try {
                filesDir = this.f35760b.f35191b.getFilesDir();
            } catch (Throwable unused) {
            }
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        if (filesDir != null && (absoluteFile = filesDir.getAbsoluteFile()) != null) {
            str = absoluteFile.getPath();
            m66constructorimpl = Result.m66constructorimpl(new P7R((String) wGk.f38496b.getValue(), str, new Hnm(new u7(str))));
            Bo7.b(m66constructorimpl, wa2);
            Unit unit = Unit.INSTANCE;
        }
        str = null;
        m66constructorimpl = Result.m66constructorimpl(new P7R((String) wGk.f38496b.getValue(), str, new Hnm(new u7(str))));
        Bo7.b(m66constructorimpl, wa2);
        Unit unit2 = Unit.INSTANCE;
    }
}
