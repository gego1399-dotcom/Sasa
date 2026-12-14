package com.incognia.internal;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class Vy1 extends Lambda implements Function1 {

    /* renamed from: b, reason: collision with root package name */
    public static final Vy1 f36607b = new Vy1();

    public Vy1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        j1D j1d = (j1D) obj;
        String str = Dy.f35367b;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Dy.f35367b, j1d.f37442b);
        String str2 = j1d.f37441W;
        if (str2 != null) {
            jSONObject.put(Dy.f35366W, str2);
        }
        String str3 = j1d.f37443f9;
        if (str3 != null) {
            jSONObject.put(Dy.f35368f9, str3);
        }
        jSONObject.put(Dy.sVU, j1d.sVU);
        String str4 = j1d.gmP;
        if (str4 != null) {
            jSONObject.put(Dy.gmP, str4);
        }
        String str5 = j1d.f37438J;
        if (str5 != null) {
            jSONObject.put(Dy.f35363J, str5);
        }
        jSONObject.put(Dy.PqK, j1d.PqK);
        jSONObject.put(Dy.f35365V, j1d.f37440V);
        jSONObject.put(Dy.olU, j1d.olU);
        jSONObject.put(Dy.f35364R, 70901);
        jSONObject.put(Dy.DOu, j1d.f37439R);
        jSONObject.put(Dy.IB, j1d.DOu);
        jSONObject.put(Dy.Qs, 1776277729192L);
        return kotlin.text.p.c1(jSONObject.toString());
    }
}
