package com.incognia.internal;

import android.content.Context;

/* loaded from: classes.dex */
public abstract class QHn {

    /* renamed from: W, reason: collision with root package name */
    public static final kT f36285W;

    /* renamed from: b, reason: collision with root package name */
    public static final kT f36286b;

    /* renamed from: f9, reason: collision with root package name */
    public static final kT f36287f9;
    public static final Nk6 sVU;

    static {
        Context context = OQ.f36095b;
        if (context == null) {
            throw new NullPointerException("Using SDK context before initialization");
        }
        uJ5 uj5 = new uJ5(context, (String) wGk.mI.getValue(), (String) wGk.hXu.getValue());
        ZH6 zh6 = ZH6.f36830b;
        f36286b = new kT(uj5, new pl2(zh6, true), new bt1());
        Context context2 = OQ.f36095b;
        if (context2 == null) {
            throw new NullPointerException("Using SDK context before initialization");
        }
        f36285W = new kT(new y(context2, (String) wGk.f38536p.getValue(), (String) wGk.f38534o.getValue()), new pl2(zh6, true), new bt1());
        Context context3 = OQ.f36095b;
        if (context3 == null) {
            throw new NullPointerException("Using SDK context before initialization");
        }
        f36287f9 = new kT(new y(context3, (String) wGk.uz.getValue(), (String) wGk.J1.getValue()), new pl2(zh6, true), new bt1());
        Context context4 = OQ.f36095b;
        if (context4 == null) {
            throw new NullPointerException("Using SDK context before initialization");
        }
        sVU = new Nk6(context4, (String) wGk.kpu.getValue(), new bt1());
    }
}
