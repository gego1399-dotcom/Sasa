package com.oppwa.mobile.connect.payment;

import Cg.j;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/* loaded from: classes4.dex */
public class Cart implements Parcelable {
    public static final Parcelable.Creator<Cart> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private List<CartItem> f39581a;

    public static class Builder {

        /* renamed from: a, reason: collision with root package name */
        private List<CartItem> f39582a;

        public Cart build() {
            return new Cart(this);
        }

        public Builder setItems(List<CartItem> list) {
            this.f39582a = list;
            return this;
        }
    }

    public class a implements Parcelable.Creator<Cart> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Cart createFromParcel(Parcel parcel) {
            return new Cart(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Cart[] newArray(int i10) {
            return new Cart[i10];
        }
    }

    public Cart(Parcel parcel) {
        if (parcel.readByte() > 0) {
            ArrayList arrayList = new ArrayList();
            this.f39581a = arrayList;
            parcel.readList(arrayList, CartItem.class.getClassLoader());
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.f39581a, ((Cart) obj).f39581a);
    }

    public List<CartItem> getItems() {
        return this.f39581a;
    }

    public int hashCode() {
        return Objects.hash(this.f39581a);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeByte((byte) (this.f39581a != null ? 1 : 0));
        Optional.ofNullable(this.f39581a).ifPresent(new j(5, parcel));
    }

    public Cart(Builder builder) {
        this.f39581a = builder.f39582a;
    }
}
