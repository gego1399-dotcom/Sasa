package com.incognia.internal;

import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class XnD {

    /* renamed from: W, reason: collision with root package name */
    public final String f36744W;

    /* renamed from: b, reason: collision with root package name */
    public final Long f36745b;

    /* renamed from: f9, reason: collision with root package name */
    public final long f36746f9;
    public final PIe sVU;

    public XnD(Long l10, String str, long j10, PIe pIe) {
        this.f36745b = l10;
        this.f36744W = str;
        this.f36746f9 = j10;
        this.sVU = pIe;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XnD)) {
            return false;
        }
        XnD xnD = (XnD) obj;
        return Intrinsics.areEqual(this.f36745b, xnD.f36745b) && Intrinsics.areEqual(this.f36744W, xnD.f36744W) && this.f36746f9 == xnD.f36746f9 && Intrinsics.areEqual(this.sVU, xnD.sVU);
    }

    public final int hashCode() {
        Long l10 = this.f36745b;
        return this.sVU.hashCode() + lci.b(this.f36746f9, VpS.b(this.f36744W, (l10 == null ? 0 : l10.hashCode()) * 31, 31), 31);
    }

    public /* synthetic */ XnD(long j10, PIe pIe) {
        this(null, UUID.randomUUID().toString(), j10, pIe);
    }
}
