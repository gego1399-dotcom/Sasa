package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.Objects;
import lc.C4151b;
import za.f;

/* loaded from: classes3.dex */
public class PinConfig extends AbstractSafeParcelable {
    public static final Parcelable.Creator<PinConfig> CREATOR = new b();

    /* renamed from: a, reason: collision with root package name */
    public final int f30746a;

    /* renamed from: b, reason: collision with root package name */
    public final int f30747b;

    /* renamed from: c, reason: collision with root package name */
    public final Glyph f30748c;

    public static class Glyph extends AbstractSafeParcelable {
        public static final Parcelable.Creator<Glyph> CREATOR = new a();

        /* renamed from: a, reason: collision with root package name */
        public String f30749a;

        /* renamed from: b, reason: collision with root package name */
        public C4151b f30750b;

        /* renamed from: c, reason: collision with root package name */
        public int f30751c;

        /* renamed from: d, reason: collision with root package name */
        public int f30752d;

        public Glyph(int i10) {
            this.f30752d = -16777216;
            this.f30751c = i10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Glyph)) {
                return false;
            }
            Glyph glyph = (Glyph) obj;
            C4151b c4151b = glyph.f30750b;
            if (this.f30751c != glyph.f30751c || !Objects.equals(this.f30749a, glyph.f30749a) || this.f30752d != glyph.f30752d) {
                return false;
            }
            C4151b c4151b2 = this.f30750b;
            if ((c4151b2 == null && c4151b != null) || (c4151b2 != null && c4151b == null)) {
                return false;
            }
            if (c4151b2 == null || c4151b == null) {
                return true;
            }
            return Objects.equals(ObjectWrapper.unwrap(c4151b2.f51365a), ObjectWrapper.unwrap(c4151b.f51365a));
        }

        public final int hashCode() {
            return Objects.hash(this.f30749a, this.f30750b, Integer.valueOf(this.f30751c));
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            int V0 = f.V0(20293, parcel);
            f.P0(parcel, 2, this.f30749a, false);
            C4151b c4151b = this.f30750b;
            f.J0(parcel, 3, c4151b == null ? null : c4151b.f51365a.asBinder());
            int i11 = this.f30751c;
            f.U0(parcel, 4, 4);
            parcel.writeInt(i11);
            int i12 = this.f30752d;
            f.U0(parcel, 5, 4);
            parcel.writeInt(i12);
            f.W0(V0, parcel);
        }

        public Glyph(String str, int i10) {
            this.f30751c = -5041134;
            this.f30749a = str;
            this.f30752d = i10;
        }
    }

    public PinConfig(int i10, int i11, Glyph glyph) {
        this.f30746a = i10;
        this.f30747b = i11;
        this.f30748c = glyph;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.U0(parcel, 2, 4);
        parcel.writeInt(this.f30746a);
        f.U0(parcel, 3, 4);
        parcel.writeInt(this.f30747b);
        f.O0(parcel, 4, this.f30748c, i10);
        f.W0(V0, parcel);
    }
}
