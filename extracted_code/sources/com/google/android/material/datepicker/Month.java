package com.google.android.material.datepicker;

import android.icu.text.DateFormat;
import android.icu.text.DisplayContext;
import android.icu.util.TimeZone;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
final class Month implements Comparable<Month>, Parcelable {
    public static final Parcelable.Creator<Month> CREATOR = new n(0);

    /* renamed from: a, reason: collision with root package name */
    public final Calendar f31264a;

    /* renamed from: b, reason: collision with root package name */
    public final int f31265b;

    /* renamed from: c, reason: collision with root package name */
    public final int f31266c;

    /* renamed from: d, reason: collision with root package name */
    public final int f31267d;

    /* renamed from: e, reason: collision with root package name */
    public final int f31268e;

    /* renamed from: f, reason: collision with root package name */
    public final long f31269f;

    /* renamed from: g, reason: collision with root package name */
    public String f31270g;

    public Month(Calendar calendar) {
        calendar.set(5, 1);
        Calendar a2 = u.a(calendar);
        this.f31264a = a2;
        this.f31265b = a2.get(2);
        this.f31266c = a2.get(1);
        this.f31267d = a2.getMaximum(7);
        this.f31268e = a2.getActualMaximum(5);
        this.f31269f = a2.getTimeInMillis();
    }

    public static Month a(int i10, int i11) {
        Calendar c2 = u.c(null);
        c2.set(1, i10);
        c2.set(2, i11);
        return new Month(c2);
    }

    public static Month b(long j10) {
        Calendar c2 = u.c(null);
        c2.setTimeInMillis(j10);
        return new Month(c2);
    }

    public final String c() {
        if (this.f31270g == null) {
            long timeInMillis = this.f31264a.getTimeInMillis();
            Locale locale = Locale.getDefault();
            AtomicReference atomicReference = u.f31339a;
            DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton("yMMMM", locale);
            instanceForSkeleton.setTimeZone(TimeZone.getTimeZone("UTC"));
            instanceForSkeleton.setContext(DisplayContext.CAPITALIZATION_FOR_STANDALONE);
            this.f31270g = instanceForSkeleton.format(new Date(timeInMillis));
        }
        return this.f31270g;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Month month) {
        return this.f31264a.compareTo(month.f31264a);
    }

    public final int d(Month month) {
        if (!(this.f31264a instanceof GregorianCalendar)) {
            throw new IllegalArgumentException("Only Gregorian calendars are supported.");
        }
        return (month.f31265b - this.f31265b) + ((month.f31266c - this.f31266c) * 12);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Month)) {
            return false;
        }
        Month month = (Month) obj;
        return this.f31265b == month.f31265b && this.f31266c == month.f31266c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f31265b), Integer.valueOf(this.f31266c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f31266c);
        parcel.writeInt(this.f31265b);
    }
}
