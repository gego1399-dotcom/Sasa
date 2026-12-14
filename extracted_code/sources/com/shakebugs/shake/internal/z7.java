package com.shakebugs.shake.internal;

import A.AbstractC0032a;
import com.shakebugs.shake.internal.domain.models.ShakeReport;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class z7 {

    /* renamed from: a, reason: collision with root package name */
    private ShakeReport f41508a;

    /* renamed from: b, reason: collision with root package name */
    private String f41509b;

    /* renamed from: c, reason: collision with root package name */
    private String f41510c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f41511d;

    public z7() {
        this(null, null, null, false, 15, null);
    }

    public final void a(ShakeReport shakeReport) {
        this.f41508a = shakeReport;
    }

    public final String b() {
        return this.f41509b;
    }

    public final ShakeReport c() {
        return this.f41508a;
    }

    public final String d() {
        return this.f41510c;
    }

    public final boolean e() {
        return this.f41511d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z7)) {
            return false;
        }
        z7 z7Var = (z7) obj;
        return Intrinsics.areEqual(this.f41508a, z7Var.f41508a) && Intrinsics.areEqual(this.f41509b, z7Var.f41509b) && Intrinsics.areEqual(this.f41510c, z7Var.f41510c) && this.f41511d == z7Var.f41511d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        ShakeReport shakeReport = this.f41508a;
        int hashCode = (shakeReport == null ? 0 : shakeReport.hashCode()) * 31;
        String str = this.f41509b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f41510c;
        int hashCode3 = (hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        boolean z5 = this.f41511d;
        int i10 = z5;
        if (z5 != 0) {
            i10 = 1;
        }
        return hashCode3 + i10;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ShakeInvocationData(shakeReport=");
        sb2.append(this.f41508a);
        sb2.append(", screenshotPath=");
        sb2.append(this.f41509b);
        sb2.append(", videoPath=");
        sb2.append(this.f41510c);
        sb2.append(", isShowMessage=");
        return AbstractC0032a.h(sb2, this.f41511d, ')');
    }

    public z7(ShakeReport shakeReport, String str, String str2, boolean z5) {
        this.f41508a = shakeReport;
        this.f41509b = str;
        this.f41510c = str2;
        this.f41511d = z5;
    }

    public final void a(String str) {
        this.f41509b = str;
    }

    public final void b(String str) {
        this.f41510c = str;
    }

    public final void a(boolean z5) {
        this.f41511d = z5;
    }

    public final void a() {
        this.f41508a = null;
        this.f41509b = null;
        this.f41510c = null;
        this.f41511d = false;
    }

    public /* synthetic */ z7(ShakeReport shakeReport, String str, String str2, boolean z5, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : shakeReport, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? false : z5);
    }
}
