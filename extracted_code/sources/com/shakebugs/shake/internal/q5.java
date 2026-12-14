package com.shakebugs.shake.internal;

import android.graphics.drawable.Drawable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class q5 {

    /* renamed from: a, reason: collision with root package name */
    private final Drawable f41001a;

    /* renamed from: b, reason: collision with root package name */
    private final Integer f41002b;

    /* renamed from: c, reason: collision with root package name */
    private final String f41003c;

    /* renamed from: d, reason: collision with root package name */
    private final Integer f41004d;

    /* renamed from: e, reason: collision with root package name */
    private final String f41005e;

    /* renamed from: f, reason: collision with root package name */
    private final Integer f41006f;

    /* renamed from: g, reason: collision with root package name */
    private final String f41007g;

    /* renamed from: h, reason: collision with root package name */
    private final Function0 f41008h;

    public q5(Drawable drawable, Integer num, String str, Integer num2, String str2, Integer num3, String prefix, Function0 function0) {
        Intrinsics.d(prefix, "prefix");
        this.f41001a = drawable;
        this.f41002b = num;
        this.f41003c = str;
        this.f41004d = num2;
        this.f41005e = str2;
        this.f41006f = num3;
        this.f41007g = prefix;
        this.f41008h = function0;
    }

    public final Drawable a() {
        return this.f41001a;
    }

    public final Integer b() {
        return this.f41002b;
    }

    public final Function0 c() {
        return this.f41008h;
    }

    public final String d() {
        return this.f41007g;
    }

    public final String e() {
        return this.f41005e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q5)) {
            return false;
        }
        q5 q5Var = (q5) obj;
        return Intrinsics.areEqual(this.f41001a, q5Var.f41001a) && Intrinsics.areEqual(this.f41002b, q5Var.f41002b) && Intrinsics.areEqual(this.f41003c, q5Var.f41003c) && Intrinsics.areEqual(this.f41004d, q5Var.f41004d) && Intrinsics.areEqual(this.f41005e, q5Var.f41005e) && Intrinsics.areEqual(this.f41006f, q5Var.f41006f) && Intrinsics.areEqual(this.f41007g, q5Var.f41007g) && Intrinsics.areEqual(this.f41008h, q5Var.f41008h);
    }

    public final Integer f() {
        return this.f41006f;
    }

    public final String g() {
        return this.f41003c;
    }

    public final Integer h() {
        return this.f41004d;
    }

    public int hashCode() {
        Drawable drawable = this.f41001a;
        int hashCode = (drawable == null ? 0 : drawable.hashCode()) * 31;
        Integer num = this.f41002b;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.f41003c;
        int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.f41004d;
        int hashCode4 = (hashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.f41005e;
        int hashCode5 = (hashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num3 = this.f41006f;
        int e10 = Rh.C.e((hashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31, 31, this.f41007g);
        Function0 function0 = this.f41008h;
        return e10 + (function0 != null ? function0.hashCode() : 0);
    }

    public String toString() {
        return "PanelItem(icon=" + this.f41001a + ", iconRes=" + this.f41002b + ", title=" + this.f41003c + ", titleRes=" + this.f41004d + ", subtitle=" + this.f41005e + ", subtitleRes=" + this.f41006f + ", prefix=" + this.f41007g + ", onPressed=" + this.f41008h + ')';
    }

    public /* synthetic */ q5(Drawable drawable, Integer num, String str, Integer num2, String str2, Integer num3, String str3, Function0 function0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : drawable, (i10 & 2) != 0 ? null : num, (i10 & 4) != 0 ? null : str, (i10 & 8) != 0 ? null : num2, (i10 & 16) != 0 ? null : str2, (i10 & 32) != 0 ? null : num3, (i10 & 64) != 0 ? "" : str3, (i10 & 128) != 0 ? null : function0);
    }
}
