package com.checkout.components.interfaces.uicustomisation;

import A.B;
import android.os.Parcel;
import android.os.Parcelable;
import j0.f;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\nJ\r\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\fJ\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\fJ\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\fJ\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\fJ8\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\fJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010#\u001a\u0004\b&\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010#\u001a\u0004\b(\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010#\u001a\u0004\b*\u0010\f¨\u0006+"}, d2 = {"Lcom/checkout/components/interfaces/uicustomisation/BorderRadius;", "Landroid/os/Parcelable;", "", "bottomStart", "bottomEnd", "topStart", "topEnd", "<init>", "(IIII)V", "all", "(I)V", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "component2", "component3", "component4", "copy", "(IIII)Lcom/checkout/components/interfaces/uicustomisation/BorderRadius;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getBottomStart", "b", "getBottomEnd", "c", "getTopStart", "d", "getTopEnd", "interfaces_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class BorderRadius implements Parcelable {
    public static final int $stable = 0;
    public static final Parcelable.Creator<BorderRadius> CREATOR = new Creator();

    /* renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int bottomStart;

    /* renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int bottomEnd;

    /* renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int topStart;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int topEnd;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<BorderRadius> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BorderRadius createFromParcel(Parcel parcel) {
            Intrinsics.d(parcel, "parcel");
            return new BorderRadius(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BorderRadius[] newArray(int i10) {
            return new BorderRadius[i10];
        }

        @Override // android.os.Parcelable.Creator
        public final BorderRadius[] newArray(int i10) {
            return new BorderRadius[i10];
        }
    }

    public BorderRadius() {
        this(0, 0, 0, 0, 15, null);
    }

    public static BorderRadius copy$default(BorderRadius borderRadius, int i10, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i10 = borderRadius.bottomStart;
        }
        if ((i14 & 2) != 0) {
            i11 = borderRadius.bottomEnd;
        }
        if ((i14 & 4) != 0) {
            i12 = borderRadius.topStart;
        }
        if ((i14 & 8) != 0) {
            i13 = borderRadius.topEnd;
        }
        borderRadius.getClass();
        return new BorderRadius(i10, i11, i12, i13);
    }

    /* renamed from: component1, reason: from getter */
    public final int getBottomStart() {
        return this.bottomStart;
    }

    /* renamed from: component2, reason: from getter */
    public final int getBottomEnd() {
        return this.bottomEnd;
    }

    /* renamed from: component3, reason: from getter */
    public final int getTopStart() {
        return this.topStart;
    }

    /* renamed from: component4, reason: from getter */
    public final int getTopEnd() {
        return this.topEnd;
    }

    public final BorderRadius copy(int bottomStart, int bottomEnd, int topStart, int topEnd) {
        return new BorderRadius(bottomStart, bottomEnd, topStart, topEnd);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BorderRadius)) {
            return false;
        }
        BorderRadius borderRadius = (BorderRadius) other;
        return this.bottomStart == borderRadius.bottomStart && this.bottomEnd == borderRadius.bottomEnd && this.topStart == borderRadius.topStart && this.topEnd == borderRadius.topEnd;
    }

    public final int getBottomEnd() {
        return this.bottomEnd;
    }

    public final int getBottomStart() {
        return this.bottomStart;
    }

    public final int getTopEnd() {
        return this.topEnd;
    }

    public final int getTopStart() {
        return this.topStart;
    }

    public final int hashCode() {
        return Integer.hashCode(this.topEnd) + B.e(this.topStart, B.e(this.bottomEnd, Integer.hashCode(this.bottomStart) * 31, 31), 31);
    }

    public final String toString() {
        int i10 = this.bottomStart;
        int i11 = this.bottomEnd;
        int i12 = this.topStart;
        int i13 = this.topEnd;
        StringBuilder k10 = f.k(i10, i11, "BorderRadius(bottomStart=", ", bottomEnd=", ", topStart=");
        k10.append(i12);
        k10.append(", topEnd=");
        k10.append(i13);
        k10.append(")");
        return k10.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.d(dest, "dest");
        dest.writeInt(this.bottomStart);
        dest.writeInt(this.bottomEnd);
        dest.writeInt(this.topStart);
        dest.writeInt(this.topEnd);
    }

    public BorderRadius(int i10, int i11, int i12, int i13) {
        this.bottomStart = i10;
        this.bottomEnd = i11;
        this.topStart = i12;
        this.topEnd = i13;
    }

    public /* synthetic */ BorderRadius(int i10, int i11, int i12, int i13, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? 0 : i10, (i14 & 2) != 0 ? 0 : i11, (i14 & 4) != 0 ? 0 : i12, (i14 & 8) != 0 ? 0 : i13);
    }

    public BorderRadius(int i10) {
        this(i10, i10, i10, i10);
    }
}
