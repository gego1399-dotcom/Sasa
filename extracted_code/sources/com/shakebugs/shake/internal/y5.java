package com.shakebugs.shake.internal;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class y5 {

    /* renamed from: a, reason: collision with root package name */
    private int f41451a;

    /* renamed from: b, reason: collision with root package name */
    private Integer f41452b;

    /* renamed from: c, reason: collision with root package name */
    private Drawable f41453c;

    /* renamed from: d, reason: collision with root package name */
    private String f41454d;

    /* renamed from: e, reason: collision with root package name */
    private Integer f41455e;

    /* renamed from: f, reason: collision with root package name */
    private String f41456f;

    /* renamed from: g, reason: collision with root package name */
    private String f41457g;

    public y5(int i10, Integer num, Drawable drawable, String str, Integer num2, String str2, String str3) {
        this.f41451a = i10;
        this.f41452b = num;
        this.f41453c = drawable;
        this.f41454d = str;
        this.f41455e = num2;
        this.f41456f = str2;
        this.f41457g = str3;
    }

    public final Integer a() {
        return this.f41452b;
    }

    public final Drawable b() {
        return this.f41453c;
    }

    public final int c() {
        return this.f41451a;
    }

    public final String d() {
        return this.f41454d;
    }

    public final String e() {
        return this.f41457g;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y5)) {
            return false;
        }
        y5 y5Var = (y5) obj;
        return this.f41451a == y5Var.f41451a && Intrinsics.areEqual(this.f41452b, y5Var.f41452b) && Intrinsics.areEqual(this.f41453c, y5Var.f41453c) && Intrinsics.areEqual(this.f41454d, y5Var.f41454d) && Intrinsics.areEqual(this.f41455e, y5Var.f41455e) && Intrinsics.areEqual(this.f41456f, y5Var.f41456f) && Intrinsics.areEqual(this.f41457g, y5Var.f41457g);
    }

    public final Integer f() {
        return this.f41455e;
    }

    public final String g() {
        return this.f41456f;
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.f41451a) * 31;
        Integer num = this.f41452b;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        Drawable drawable = this.f41453c;
        int hashCode3 = (hashCode2 + (drawable == null ? 0 : drawable.hashCode())) * 31;
        String str = this.f41454d;
        int hashCode4 = (hashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.f41455e;
        int hashCode5 = (hashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.f41456f;
        int hashCode6 = (hashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f41457g;
        return hashCode6 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("PickerItem(id=");
        sb2.append(this.f41451a);
        sb2.append(", icon=");
        sb2.append(this.f41452b);
        sb2.append(", iconValue=");
        sb2.append(this.f41453c);
        sb2.append(", key=");
        sb2.append(this.f41454d);
        sb2.append(", text=");
        sb2.append(this.f41455e);
        sb2.append(", textValue=");
        sb2.append(this.f41456f);
        sb2.append(", tag=");
        return Rh.C.s(sb2, this.f41457g, ')');
    }
}
