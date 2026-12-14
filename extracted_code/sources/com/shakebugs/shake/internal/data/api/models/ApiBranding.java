package com.shakebugs.shake.internal.data.api.models;

import Ne.a;
import Ne.c;
import Rh.C;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/shakebugs/shake/internal/data/api/models/ApiBranding;", "Ljava/io/Serializable;", "color", "", "slogan", "(Ljava/lang/String;Ljava/lang/String;)V", "getColor", "()Ljava/lang/String;", "setColor", "(Ljava/lang/String;)V", "getSlogan", "setSlogan", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "shake_productionRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ApiBranding implements Serializable {

    @a
    @c("background_color")
    private String color;

    @a
    @c("slogan")
    private String slogan;

    /* JADX WARN: Multi-variable type inference failed */
    public ApiBranding() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ ApiBranding copy$default(ApiBranding apiBranding, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = apiBranding.color;
        }
        if ((i10 & 2) != 0) {
            str2 = apiBranding.slogan;
        }
        return apiBranding.copy(str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getColor() {
        return this.color;
    }

    /* renamed from: component2, reason: from getter */
    public final String getSlogan() {
        return this.slogan;
    }

    public final ApiBranding copy(String color, String slogan) {
        return new ApiBranding(color, slogan);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApiBranding)) {
            return false;
        }
        ApiBranding apiBranding = (ApiBranding) other;
        return Intrinsics.areEqual(this.color, apiBranding.color) && Intrinsics.areEqual(this.slogan, apiBranding.slogan);
    }

    public final String getColor() {
        return this.color;
    }

    public final String getSlogan() {
        return this.slogan;
    }

    public int hashCode() {
        String str = this.color;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.slogan;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setColor(String str) {
        this.color = str;
    }

    public final void setSlogan(String str) {
        this.slogan = str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ApiBranding(color=");
        sb2.append(this.color);
        sb2.append(", slogan=");
        return C.s(sb2, this.slogan, ')');
    }

    public ApiBranding(String str, String str2) {
        this.color = str;
        this.slogan = str2;
    }

    public /* synthetic */ ApiBranding(String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2);
    }
}
