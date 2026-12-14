package com.incognia.internal;

import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class JHX implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final G5G f35731W;

    /* renamed from: b, reason: collision with root package name */
    public final L8H f35732b;

    /* renamed from: f9, reason: collision with root package name */
    public final dGS f35733f9;
    public final Lazy sVU = LazyKt.lazy(mxc.f37713b);

    public JHX(L8H l8h, G5G g5g, dGS dgs) {
        this.f35732b = l8h;
        this.f35731W = g5g;
        this.f35733f9 = dgs;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.sVU.getValue();
    }

    @Override // com.incognia.internal.P0
    public final boolean b() {
        return true;
    }

    @Override // com.incognia.internal.P0
    public final void b(yE yEVar, WA wa2) {
        Object m66constructorimpl;
        ArrayList arrayList;
        if (!this.f35733f9.b()) {
            Result.Companion companion = Result.INSTANCE;
            wa2.b(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new bJ((String) this.sVU.getValue())))).getValue());
            Unit unit = Unit.INSTANCE;
            return;
        }
        try {
            Result.Companion companion2 = Result.INSTANCE;
            try {
                arrayList = this.f35731W.W();
            } catch (Throwable th2) {
                this.f35732b.b(th2, false);
                arrayList = null;
            }
            m66constructorimpl = Result.m66constructorimpl(new Ua((String) wGk.H02.getValue(), arrayList));
        } catch (Throwable th3) {
            Result.Companion companion3 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th3));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit2 = Unit.INSTANCE;
    }
}
