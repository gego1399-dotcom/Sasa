package com.oppwa.mobile.connect.payment.processor.affirm;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* loaded from: classes4.dex */
public class AffirmConfig implements Parcelable {
    public static final Parcelable.Creator<AffirmConfig> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private final String f39740a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f39741b;

    public class a implements Parcelable.Creator<AffirmConfig> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AffirmConfig createFromParcel(Parcel parcel) {
            return new AffirmConfig(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AffirmConfig[] newArray(int i10) {
            return new AffirmConfig[i10];
        }
    }

    public AffirmConfig(String str, boolean z5) {
        this.f39740a = str;
        this.f39741b = z5;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            AffirmConfig affirmConfig = (AffirmConfig) obj;
            if (this.f39741b == affirmConfig.f39741b && Objects.equals(this.f39740a, affirmConfig.f39740a)) {
                return true;
            }
        }
        return false;
    }

    public String getPublicKey() {
        return this.f39740a;
    }

    public int hashCode() {
        return Objects.hash(this.f39740a, Boolean.valueOf(this.f39741b));
    }

    public boolean isVcnEnabled() {
        return this.f39741b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f39740a);
        parcel.writeByte(this.f39741b ? (byte) 1 : (byte) 0);
    }

    public AffirmConfig(Parcel parcel) {
        this.f39740a = parcel.readString();
        this.f39741b = parcel.readByte() != 0;
    }
}
