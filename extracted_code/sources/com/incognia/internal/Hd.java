package com.incognia.internal;

import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.G;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class Hd implements P0 {

    /* renamed from: J, reason: collision with root package name */
    public Set f35641J;
    public Set PqK;

    /* renamed from: V, reason: collision with root package name */
    public Set f35642V;

    /* renamed from: W, reason: collision with root package name */
    public final Ol f35643W;

    /* renamed from: b, reason: collision with root package name */
    public final FW f35644b;

    /* renamed from: f9, reason: collision with root package name */
    public final Cc f35645f9;
    public Set gmP;
    public final Lazy sVU = LazyKt.lazy(hPP.f37332b);
    public static final String olU = (String) wGk.f38519j1.getValue();

    /* renamed from: R, reason: collision with root package name */
    public static final String f35640R = (String) wGk.pL3.getValue();

    public Hd(FW fw, i6C i6c, Ol ol2, Cc cc2) {
        this.f35644b = fw;
        this.f35643W = ol2;
        this.f35645f9 = cc2;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.sVU.getValue();
    }

    @Override // com.incognia.internal.P0
    public final boolean b() {
        return true;
    }

    public final ArrayList f9() {
        boolean z5;
        Set set = this.gmP;
        if (set == null) {
            set = null;
        }
        Set set2 = this.f35641J;
        if (set2 == null) {
            set2 = null;
        }
        LinkedHashSet q5 = G.q(set, set2);
        Set set3 = this.PqK;
        if (set3 == null) {
            set3 = null;
        }
        LinkedHashSet q10 = G.q(q5, set3);
        Set set4 = this.f35642V;
        LinkedHashSet q11 = G.q(q10, set4 != null ? set4 : null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : q11) {
            String str = (String) obj;
            this.f35644b.getClass();
            try {
                z5 = new File(str).exists();
            } catch (Throwable unused) {
                z5 = false;
            }
            if (z5) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final ArrayList sVU() {
        String str;
        File file;
        boolean z5;
        ArrayList arrayList = null;
        try {
            str = System.getenv(olU);
        } catch (Throwable unused) {
            str = null;
        }
        if (str != null) {
            arrayList = new ArrayList();
            for (String str2 : StringsKt.Q1(str, new String[]{":"}, 0, 6)) {
                FW fw = this.f35644b;
                String str3 = f35640R;
                fw.getClass();
                if (str3 != null) {
                    try {
                        file = new File(str2, str3);
                    } catch (Throwable unused2) {
                        z5 = false;
                    }
                } else {
                    file = new File(str2);
                }
                z5 = file.exists();
                if (z5) {
                    arrayList.add(str2);
                }
            }
        }
        return arrayList;
    }

    @Override // com.incognia.internal.P0
    public final void b(yE yEVar, WA wa2) {
        Object m66constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            this.gmP = this.f35643W.W();
            this.f35641J = this.f35643W.b();
            Ol ol2 = this.f35643W;
            S0A s0a = ol2.f36122b;
            String str = Ol.PqK;
            List list = Ol.f36118R;
            LinkedHashSet J02 = CollectionsKt.J0(s0a.b(str, list));
            S0A s0a2 = ol2.f36122b;
            if (((JSONObject) s0a2.f36368b.get()).optBoolean(Ol.sVU, false)) {
                J02.addAll(list);
            }
            this.PqK = J02;
            this.f35642V = this.f35645f9.b();
            m66constructorimpl = Result.m66constructorimpl(new bX7((String) this.sVU.getValue(), new Ip7(f9(), sVU())));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit = Unit.INSTANCE;
    }
}
