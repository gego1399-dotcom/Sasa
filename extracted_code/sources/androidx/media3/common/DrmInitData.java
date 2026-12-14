package androidx.media3.common;

import C2.P;
import Rh.C;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;
import java.util.UUID;
import z2.AbstractC5381g;
import z2.C5385k;
import z2.E;

/* loaded from: classes3.dex */
public final class DrmInitData implements Comparator<SchemeData>, Parcelable {
    public static final Parcelable.Creator<DrmInitData> CREATOR = new C5385k(0);

    /* renamed from: a, reason: collision with root package name */
    public final SchemeData[] f21769a;

    /* renamed from: b, reason: collision with root package name */
    public int f21770b;

    /* renamed from: c, reason: collision with root package name */
    public final String f21771c;

    /* renamed from: d, reason: collision with root package name */
    public final int f21772d;

    public static final class SchemeData implements Parcelable {
        public static final Parcelable.Creator<SchemeData> CREATOR = new a();

        /* renamed from: a, reason: collision with root package name */
        public int f21773a;

        /* renamed from: b, reason: collision with root package name */
        public final UUID f21774b;

        /* renamed from: c, reason: collision with root package name */
        public final String f21775c;

        /* renamed from: d, reason: collision with root package name */
        public final String f21776d;

        /* renamed from: e, reason: collision with root package name */
        public final byte[] f21777e;

        public SchemeData(UUID uuid, String str, byte[] bArr) {
            this(uuid, null, str, bArr);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof SchemeData)) {
                return false;
            }
            if (obj == this) {
                return true;
            }
            SchemeData schemeData = (SchemeData) obj;
            return Objects.equals(this.f21775c, schemeData.f21775c) && Objects.equals(this.f21776d, schemeData.f21776d) && Objects.equals(this.f21774b, schemeData.f21774b) && Arrays.equals(this.f21777e, schemeData.f21777e);
        }

        public final int hashCode() {
            if (this.f21773a == 0) {
                int hashCode = this.f21774b.hashCode() * 31;
                String str = this.f21775c;
                this.f21773a = Arrays.hashCode(this.f21777e) + C.e((hashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f21776d);
            }
            return this.f21773a;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            UUID uuid = this.f21774b;
            parcel.writeLong(uuid.getMostSignificantBits());
            parcel.writeLong(uuid.getLeastSignificantBits());
            parcel.writeString(this.f21775c);
            parcel.writeString(this.f21776d);
            parcel.writeByteArray(this.f21777e);
        }

        public SchemeData(UUID uuid, String str, String str2, byte[] bArr) {
            uuid.getClass();
            this.f21774b = uuid;
            this.f21775c = str;
            str2.getClass();
            this.f21776d = E.p(str2);
            this.f21777e = bArr;
        }

        public SchemeData(Parcel parcel) {
            this.f21774b = new UUID(parcel.readLong(), parcel.readLong());
            this.f21775c = parcel.readString();
            String readString = parcel.readString();
            String str = P.f2293a;
            this.f21776d = readString;
            this.f21777e = parcel.createByteArray();
        }
    }

    public DrmInitData(ArrayList arrayList) {
        this(null, false, (SchemeData[]) arrayList.toArray(new SchemeData[0]));
    }

    public static DrmInitData b(DrmInitData drmInitData, DrmInitData drmInitData2) {
        String str;
        ArrayList arrayList = new ArrayList();
        if (drmInitData != null) {
            str = drmInitData.f21771c;
            for (SchemeData schemeData : drmInitData.f21769a) {
                if (schemeData.f21777e != null) {
                    arrayList.add(schemeData);
                }
            }
        } else {
            str = null;
        }
        if (drmInitData2 != null) {
            if (str == null) {
                str = drmInitData2.f21771c;
            }
            int size = arrayList.size();
            for (SchemeData schemeData2 : drmInitData2.f21769a) {
                if (schemeData2.f21777e != null) {
                    UUID uuid = schemeData2.f21774b;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= size) {
                            arrayList.add(schemeData2);
                            break;
                        }
                        if (((SchemeData) arrayList.get(i10)).f21774b.equals(uuid)) {
                            break;
                        }
                        i10++;
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new DrmInitData(str, arrayList);
    }

    public final DrmInitData a(String str) {
        return Objects.equals(this.f21771c, str) ? this : new DrmInitData(str, false, this.f21769a);
    }

    public final SchemeData c(int i10) {
        return this.f21769a[i10];
    }

    @Override // java.util.Comparator
    public final int compare(SchemeData schemeData, SchemeData schemeData2) {
        SchemeData schemeData3 = schemeData;
        SchemeData schemeData4 = schemeData2;
        UUID uuid = AbstractC5381g.f58883a;
        return uuid.equals(schemeData3.f21774b) ? uuid.equals(schemeData4.f21774b) ? 0 : 1 : schemeData3.f21774b.compareTo(schemeData4.f21774b);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && DrmInitData.class == obj.getClass()) {
            DrmInitData drmInitData = (DrmInitData) obj;
            if (Objects.equals(this.f21771c, drmInitData.f21771c) && Arrays.equals(this.f21769a, drmInitData.f21769a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.f21770b == 0) {
            String str = this.f21771c;
            this.f21770b = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.f21769a);
        }
        return this.f21770b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f21771c);
        parcel.writeTypedArray(this.f21769a, 0);
    }

    public DrmInitData(String str, ArrayList arrayList) {
        this(str, false, (SchemeData[]) arrayList.toArray(new SchemeData[0]));
    }

    public DrmInitData(SchemeData... schemeDataArr) {
        this(null, true, schemeDataArr);
    }

    public DrmInitData(String str, boolean z5, SchemeData... schemeDataArr) {
        this.f21771c = str;
        schemeDataArr = z5 ? (SchemeData[]) schemeDataArr.clone() : schemeDataArr;
        this.f21769a = schemeDataArr;
        this.f21772d = schemeDataArr.length;
        Arrays.sort(schemeDataArr, this);
    }

    public DrmInitData(Parcel parcel) {
        this.f21771c = parcel.readString();
        SchemeData[] schemeDataArr = (SchemeData[]) parcel.createTypedArray(SchemeData.CREATOR);
        String str = P.f2293a;
        this.f21769a = schemeDataArr;
        this.f21772d = schemeDataArr.length;
    }
}
