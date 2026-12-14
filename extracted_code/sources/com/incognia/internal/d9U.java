package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class d9U {

    /* renamed from: W, reason: collision with root package name */
    public final vQ f37089W;

    /* renamed from: b, reason: collision with root package name */
    public final vQ f37090b;

    /* renamed from: f9, reason: collision with root package name */
    public final vQ f37091f9;
    public static final String sVU = (String) wGk.dK.getValue();
    public static final String gmP = (String) wGk.BnM.getValue();

    /* renamed from: J, reason: collision with root package name */
    public static final String f37086J = (String) wGk.HLy.getValue();
    public static final String PqK = (String) wGk.Ixr.getValue();

    /* renamed from: V, reason: collision with root package name */
    public static final String f37088V = (String) wGk.wh3.getValue();
    public static final String olU = (String) wGk.PG.getValue();

    /* renamed from: R, reason: collision with root package name */
    public static final String f37087R = (String) wGk.xwz.getValue();
    public static final String DOu = (String) wGk.TIB.getValue();

    public d9U(vQ vQVar, vQ vQVar2, vQ vQVar3) {
        this.f37090b = vQVar;
        this.f37089W = vQVar2;
        this.f37091f9 = vQVar3;
    }

    public final bdh b() {
        String W5 = this.f37091f9.W(sVU, gmP);
        if (W5 != null) {
            int i10 = bdh.f36987b;
            return Intrinsics.areEqual(W5, (String) wGk.f38497c.getValue()) ? GmL.f35597W : Intrinsics.areEqual(W5, (String) wGk.f38530n4.getValue()) ? Q7W.f36279W : odR.f37817W;
        }
        vQ vQVar = this.f37090b;
        String str = f37086J;
        String str2 = PqK;
        String W10 = vQVar.W(str, str2);
        String W11 = this.f37089W.W(str, str2);
        if (W10 != null && W11 == null) {
            return GmL.f35597W;
        }
        if (W10 == null && W11 != null) {
            return Q7W.f36279W;
        }
        if (W10 == null) {
            return odR.f37817W;
        }
        Long b7 = b(this.f37090b, f37087R);
        Long b8 = b(this.f37089W, DOu);
        return (b7 == null || b8 == null) ? b7 != null ? GmL.f35597W : Q7W.f36279W : b7.longValue() > b8.longValue() ? GmL.f35597W : Q7W.f36279W;
    }

    public static Long b(vQ vQVar, String str) {
        String W5 = vQVar.W(str, olU);
        if (W5 != null) {
            try {
                return Long.valueOf(new JSONObject(W5).optLong(f37088V));
            } catch (Throwable unused) {
            }
        }
        return null;
    }
}
