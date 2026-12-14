package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.net.Uri;
import java.util.AbstractCollection;
import java.util.regex.Pattern;

/* renamed from: com.google.android.gms.internal.measurement.c7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2142c7 {

    /* renamed from: d, reason: collision with root package name */
    public static Boolean f30171d;

    /* renamed from: a, reason: collision with root package name */
    public final C2369z5 f30172a;

    /* renamed from: b, reason: collision with root package name */
    public final Uri f30173b;

    /* renamed from: c, reason: collision with root package name */
    public final String f30174c;

    public C2142c7(C2369z5 c2369z5, String str) {
        this.f30172a = c2369z5;
        this.f30174c = str;
        Context context = c2369z5.f30523b;
        Pattern pattern = AbstractC2321u7.f30451a;
        vd.l lVar = new vd.l(context);
        lVar.r("phenotype");
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 4);
        sb2.append("/");
        sb2.append(str);
        sb2.append(".pb");
        lVar.s(sb2.toString());
        this.f30173b = lVar.t();
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x023b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final Kl.e a() {
        /*
            Method dump skipped, instructions count: 711
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C2142c7.a():Kl.e");
    }

    public final boolean b() {
        C2171f6 c2 = this.f30172a.f30528g.c();
        return c2.u() && ((AbstractCollection) c2.z()).contains(K.FILE);
    }
}
