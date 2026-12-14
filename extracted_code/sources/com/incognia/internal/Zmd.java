package com.incognia.internal;

import android.os.Process;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.collections.o;

/* loaded from: classes.dex */
public final class Zmd {
    public static final List DOu;

    /* renamed from: E, reason: collision with root package name */
    public static final List f36844E;
    public static final String FL;
    public static final List IB;

    /* renamed from: L, reason: collision with root package name */
    public static final String f36846L;

    /* renamed from: P, reason: collision with root package name */
    public static final String f36847P;
    public static final List PqK;
    public static final List Qs;

    /* renamed from: R, reason: collision with root package name */
    public static final List f36848R;

    /* renamed from: V, reason: collision with root package name */
    public static final List f36849V;

    /* renamed from: Y, reason: collision with root package name */
    public static final String f36851Y;
    public static final String ar;

    /* renamed from: n9, reason: collision with root package name */
    public static final String f36854n9;
    public static final List olU;

    /* renamed from: b, reason: collision with root package name */
    public static final String f36852b = (String) wGk.PB.getValue();

    /* renamed from: W, reason: collision with root package name */
    public static final String f36850W = (String) wGk.CY.getValue();

    /* renamed from: f9, reason: collision with root package name */
    public static final String f36853f9 = (String) wGk.us.getValue();
    public static final String sVU = (String) wGk.SV.getValue();
    public static final String gmP = (String) wGk.pD.getValue();

    /* renamed from: J, reason: collision with root package name */
    public static final List f36845J = CollectionsKt.listOf((String) wGk.Glr.getValue(), (String) wGk.NmY.getValue());

    static {
        Lazy lazy = wGk.Ljx;
        String str = (String) lazy.getValue();
        Lazy lazy2 = wGk.nu;
        PqK = CollectionsKt.listOf(str, (String) lazy2.getValue(), (String) wGk.f38404Al.getValue());
        f36849V = o.h((String) wGk.Xm.getValue());
        olU = CollectionsKt.listOf((String) lazy.getValue(), (String) lazy2.getValue(), (String) wGk.f38485Xh.getValue());
        f36848R = o.h((String) wGk.Vg.getValue());
        DOu = CollectionsKt.listOf((String) lazy.getValue(), (String) lazy2.getValue(), (String) wGk.mK.getValue());
        IB = o.h((String) wGk.aV.getValue());
        Qs = CollectionsKt.listOf((String) lazy.getValue(), (String) lazy2.getValue(), (String) wGk.N7i.getValue());
        f36844E = o.h((String) wGk.es.getValue());
        f36854n9 = (String) lazy.getValue();
        f36851Y = (String) lazy2.getValue();
        f36847P = (String) wGk.f38501dg.getValue();
        f36846L = (String) wGk.D80.getValue();
        FL = (String) wGk.YA5.getValue();
        ar = (String) wGk.Hoq.getValue();
    }

    public static List b() {
        String str = f36852b;
        List list = f36845J;
        List list2 = PqK;
        b2 b2Var = new b2(str, list, list2, null);
        b2 b2Var2 = new b2(f36850W, list2, olU, f36849V);
        String str2 = f36853f9;
        List list3 = f36848R;
        ArrayList f02 = CollectionsKt.f0(b2Var, b2Var2, new b2(str2, list3, DOu, null), new b2(sVU, list3, Qs, IB));
        f02.add(new b2(gmP, CollectionsKt.listOf(f36846L, f36847P, String.format(FL, Arrays.copyOf(new Object[]{Integer.valueOf(Process.myPid())}, 1))), CollectionsKt.listOf(f36854n9, f36851Y, String.format(ar, Arrays.copyOf(new Object[]{Integer.valueOf(Process.myPid())}, 1))), f36844E));
        return f02;
    }
}
