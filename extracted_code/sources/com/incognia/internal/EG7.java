package com.incognia.internal;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class EG7 {

    /* renamed from: J, reason: collision with root package name */
    public final Xh f35382J;
    public final String PqK;

    /* renamed from: W, reason: collision with root package name */
    public final zm f35383W;

    /* renamed from: b, reason: collision with root package name */
    public final k7Q f35384b;

    /* renamed from: f9, reason: collision with root package name */
    public final ArrayList f35385f9;
    public final ArrayList gmP;
    public final JCV sVU;

    public EG7(k7Q k7q, zm zmVar, ArrayList arrayList, JCV jcv, ArrayList arrayList2, Xh xh2, String str) {
        this.f35384b = k7q;
        this.f35383W = zmVar;
        this.f35385f9 = arrayList;
        this.sVU = jcv;
        this.gmP = arrayList2;
        this.f35382J = xh2;
        this.PqK = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EG7)) {
            return false;
        }
        EG7 eg7 = (EG7) obj;
        return Intrinsics.areEqual(this.f35384b, eg7.f35384b) && Intrinsics.areEqual(this.f35383W, eg7.f35383W) && Intrinsics.areEqual(this.f35385f9, eg7.f35385f9) && Intrinsics.areEqual(this.sVU, eg7.sVU) && Intrinsics.areEqual(this.gmP, eg7.gmP) && Intrinsics.areEqual(this.f35382J, eg7.f35382J) && Intrinsics.areEqual(this.PqK, eg7.PqK);
    }

    public final int hashCode() {
        k7Q k7q = this.f35384b;
        int hashCode = (k7q == null ? 0 : k7q.hashCode()) * 31;
        zm zmVar = this.f35383W;
        int hashCode2 = (hashCode + (zmVar == null ? 0 : zmVar.hashCode())) * 31;
        ArrayList arrayList = this.f35385f9;
        int hashCode3 = (hashCode2 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        JCV jcv = this.sVU;
        int hashCode4 = (hashCode3 + (jcv == null ? 0 : jcv.hashCode())) * 31;
        ArrayList arrayList2 = this.gmP;
        int hashCode5 = (hashCode4 + (arrayList2 == null ? 0 : arrayList2.hashCode())) * 31;
        Xh xh2 = this.f35382J;
        int hashCode6 = (hashCode5 + (xh2 == null ? 0 : xh2.hashCode())) * 31;
        String str = this.PqK;
        return hashCode6 + (str != null ? str.hashCode() : 0);
    }
}
