package com.incognia.internal;

import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.view.Display;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class inb implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final Lazy f37424W = LazyKt.lazy(uQ.f38262b);

    /* renamed from: b, reason: collision with root package name */
    public final Av7 f37425b;

    public inb(Av7 av7) {
        this.f37425b = av7;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f37424W.getValue();
    }

    @Override // com.incognia.internal.P0
    public final boolean b() {
        return true;
    }

    @Override // com.incognia.internal.P0
    public final void b(yE yEVar, WA wa2) {
        Object m66constructorimpl;
        String str;
        try {
            Result.Companion companion = Result.INSTANCE;
            Float f6 = null;
            try {
                Display display = (Display) this.f37425b.f35178f9.getValue();
                str = String.valueOf(display != null ? Integer.valueOf(display.getDisplayId()) : null);
            } catch (Throwable unused) {
                str = null;
            }
            String gmP = this.f37425b.gmP();
            Integer b7 = this.f37425b.b();
            try {
                Resources resources = this.f37425b.f35177b.getResources();
                f6 = Float.valueOf((resources != null ? resources.getDisplayMetrics() : new DisplayMetrics()).density);
            } catch (Throwable unused2) {
            }
            m66constructorimpl = Result.m66constructorimpl(new K5((String) wGk.f38417G.getValue(), new IlU(str, gmP, b7, f6)));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit = Unit.INSTANCE;
    }
}
