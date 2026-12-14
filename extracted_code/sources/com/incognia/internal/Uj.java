package com.incognia.internal;

import android.location.Location;
import java.security.SecureRandom;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class Uj implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final tNn f36520W;

    /* renamed from: b, reason: collision with root package name */
    public final SecureRandom f36521b;

    /* renamed from: f9, reason: collision with root package name */
    public final aoW f36522f9;
    public final Lazy gmP = LazyKt.lazy(ghe.f37281b);
    public final fJi sVU;

    public Uj(SecureRandom secureRandom, tNn tnn, aoW aow, fJi fji) {
        this.f36521b = secureRandom;
        this.f36520W = tnn;
        this.f36522f9 = aow;
        this.sVU = fji;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.gmP.getValue();
    }

    @Override // com.incognia.internal.P0
    public final boolean b() {
        return true;
    }

    public final boolean f9() {
        Location location = new Location("");
        double nextDouble = this.f36521b.nextDouble();
        double nextDouble2 = this.f36521b.nextDouble();
        location.setLatitude(nextDouble);
        location.setLongitude(nextDouble2);
        if (CnH.b(CnH.f35271b, 31, 0, 2)) {
            location.setMock(true);
            this.sVU.getClass();
            if (!location.isMock()) {
                return true;
            }
        }
        return (location.getLatitude() == nextDouble && location.getLongitude() == nextDouble2) ? false : true;
    }

    @Override // com.incognia.internal.P0
    public final void b(yE yEVar, WA wa2) {
        Object m66constructorimpl;
        Boolean bool;
        try {
            Result.Companion companion = Result.INSTANCE;
            String str = (String) this.gmP.getValue();
            Boolean valueOf = Boolean.valueOf(f9());
            try {
                boolean z5 = false;
                if (!this.f36522f9.b()) {
                    try {
                        this.f36520W.W();
                        z5 = true;
                        this.f36520W.V();
                    } catch (SecurityException unused) {
                    }
                }
                bool = Boolean.valueOf(z5);
            } catch (Throwable unused2) {
                bool = null;
            }
            m66constructorimpl = Result.m66constructorimpl(new xZI(str, new JBP(valueOf, bool)));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit = Unit.INSTANCE;
    }
}
