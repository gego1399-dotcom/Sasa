package com.incognia.internal;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class qWe {

    /* renamed from: J, reason: collision with root package name */
    public final ArrayList f37939J;

    /* renamed from: W, reason: collision with root package name */
    public final Long f37940W;

    /* renamed from: b, reason: collision with root package name */
    public final Long f37941b;

    /* renamed from: f9, reason: collision with root package name */
    public final Long f37942f9;
    public final Long gmP;
    public final ArrayList sVU;

    public qWe(Long l10, Long l11, Long l12, ArrayList arrayList, Long l13, ArrayList arrayList2) {
        this.f37941b = l10;
        this.f37940W = l11;
        this.f37942f9 = l12;
        this.sVU = arrayList;
        this.gmP = l13;
        this.f37939J = arrayList2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qWe)) {
            return false;
        }
        qWe qwe = (qWe) obj;
        return Intrinsics.areEqual(this.f37941b, qwe.f37941b) && Intrinsics.areEqual(this.f37940W, qwe.f37940W) && Intrinsics.areEqual(this.f37942f9, qwe.f37942f9) && Intrinsics.areEqual(this.sVU, qwe.sVU) && Intrinsics.areEqual(this.gmP, qwe.gmP) && Intrinsics.areEqual(this.f37939J, qwe.f37939J);
    }

    public final int hashCode() {
        return this.f37939J.hashCode() + ((this.gmP.hashCode() + ((this.sVU.hashCode() + ((this.f37942f9.hashCode() + ((this.f37940W.hashCode() + (this.f37941b.hashCode() * 31)) * 31)) * 31)) * 31)) * 31);
    }
}
