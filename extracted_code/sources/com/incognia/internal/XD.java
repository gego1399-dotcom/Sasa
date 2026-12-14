package com.incognia.internal;

import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.a;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class XD {

    /* renamed from: J, reason: collision with root package name */
    public static final String f36694J = (String) wGk.ipk.getValue();
    public static final String PqK = (String) wGk.UZA.getValue();

    /* renamed from: V, reason: collision with root package name */
    public static final String f36695V = (String) wGk.f38400A.getValue();
    public static final String olU = (String) wGk.Vq.getValue();

    /* renamed from: W, reason: collision with root package name */
    public final JSONObject f36696W;

    /* renamed from: b, reason: collision with root package name */
    public final String f36697b;

    /* renamed from: f9, reason: collision with root package name */
    public final long f36698f9;
    public final String gmP;
    public final String sVU;

    public XD(String str, JSONObject jSONObject, long j10, String str2, String str3) {
        this.f36697b = str;
        this.f36696W = jSONObject;
        this.f36698f9 = j10;
        this.sVU = str2;
        this.gmP = str3;
    }

    public final JSONObject W() {
        JSONObject jSONObject = new JSONObject(this.f36696W.toString());
        jSONObject.put(f36694J, this.f36697b);
        jSONObject.put(PqK, this.gmP);
        jSONObject.put(f36695V, this.f36698f9);
        jSONObject.put(olU, this.sVU);
        return jSONObject;
    }

    public final int b() {
        return W().toString().getBytes(a.f50919a).length;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XD)) {
            return false;
        }
        XD xd = (XD) obj;
        return Intrinsics.areEqual(this.f36697b, xd.f36697b) && Intrinsics.areEqual(this.f36696W, xd.f36696W) && this.f36698f9 == xd.f36698f9 && Intrinsics.areEqual(this.sVU, xd.sVU) && Intrinsics.areEqual(this.gmP, xd.gmP);
    }

    public final int hashCode() {
        return this.gmP.hashCode() + VpS.b(this.sVU, lci.b(this.f36698f9, (this.f36696W.hashCode() + (this.f36697b.hashCode() * 31)) * 31, 31), 31);
    }

    public /* synthetic */ XD(String str, JSONObject jSONObject, long j10, String str2) {
        this(str, jSONObject, j10, str2, UUID.randomUUID().toString());
    }
}
