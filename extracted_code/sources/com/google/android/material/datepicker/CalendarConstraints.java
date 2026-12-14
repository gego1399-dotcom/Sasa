package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class CalendarConstraints implements Parcelable {
    public static final Parcelable.Creator<CalendarConstraints> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    public final Month f31255a;

    /* renamed from: b, reason: collision with root package name */
    public final Month f31256b;

    /* renamed from: c, reason: collision with root package name */
    public final DateValidator f31257c;

    /* renamed from: d, reason: collision with root package name */
    public final Month f31258d;

    /* renamed from: e, reason: collision with root package name */
    public final int f31259e;

    /* renamed from: f, reason: collision with root package name */
    public final int f31260f;

    /* renamed from: g, reason: collision with root package name */
    public final int f31261g;

    public interface DateValidator extends Parcelable {
    }

    public CalendarConstraints(Month month, Month month2, DateValidator dateValidator, Month month3, int i10) {
        Objects.requireNonNull(month, "start cannot be null");
        Objects.requireNonNull(month2, "end cannot be null");
        Objects.requireNonNull(dateValidator, "validator cannot be null");
        this.f31255a = month;
        this.f31256b = month2;
        this.f31258d = month3;
        this.f31259e = i10;
        this.f31257c = dateValidator;
        if (month3 != null && month.f31264a.compareTo(month3.f31264a) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (month3 != null && month3.f31264a.compareTo(month2.f31264a) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        if (i10 < 0 || i10 > u.c(null).getMaximum(7)) {
            throw new IllegalArgumentException("firstDayOfWeek is not valid");
        }
        this.f31261g = month.d(month2) + 1;
        this.f31260f = (month2.f31266c - month.f31266c) + 1;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CalendarConstraints)) {
            return false;
        }
        CalendarConstraints calendarConstraints = (CalendarConstraints) obj;
        return this.f31255a.equals(calendarConstraints.f31255a) && this.f31256b.equals(calendarConstraints.f31256b) && Objects.equals(this.f31258d, calendarConstraints.f31258d) && this.f31259e == calendarConstraints.f31259e && this.f31257c.equals(calendarConstraints.f31257c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f31255a, this.f31256b, this.f31258d, Integer.valueOf(this.f31259e), this.f31257c});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(this.f31255a, 0);
        parcel.writeParcelable(this.f31256b, 0);
        parcel.writeParcelable(this.f31258d, 0);
        parcel.writeParcelable(this.f31257c, 0);
        parcel.writeInt(this.f31259e);
    }
}
