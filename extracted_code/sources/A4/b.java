package A4;

import A.B;
import android.os.Parcel;
import android.util.SparseIntArray;
import y.C5263f;

/* loaded from: classes3.dex */
public final class b extends a {

    /* renamed from: d, reason: collision with root package name */
    public final SparseIntArray f633d;

    /* renamed from: e, reason: collision with root package name */
    public final Parcel f634e;

    /* renamed from: f, reason: collision with root package name */
    public final int f635f;

    /* renamed from: g, reason: collision with root package name */
    public final int f636g;

    /* renamed from: h, reason: collision with root package name */
    public final String f637h;

    /* renamed from: i, reason: collision with root package name */
    public int f638i;

    /* renamed from: j, reason: collision with root package name */
    public int f639j;

    /* renamed from: k, reason: collision with root package name */
    public int f640k;

    public b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new C5263f(0), new C5263f(0), new C5263f(0));
    }

    @Override // A4.a
    public final b a() {
        Parcel parcel = this.f634e;
        int dataPosition = parcel.dataPosition();
        int i10 = this.f639j;
        if (i10 == this.f635f) {
            i10 = this.f636g;
        }
        return new b(parcel, dataPosition, i10, B.q(new StringBuilder(), this.f637h, "  "), this.f630a, this.f631b, this.f632c);
    }

    @Override // A4.a
    public final boolean e(int i10) {
        while (this.f639j < this.f636g) {
            int i11 = this.f640k;
            if (i11 == i10) {
                return true;
            }
            if (String.valueOf(i11).compareTo(String.valueOf(i10)) > 0) {
                return false;
            }
            int i12 = this.f639j;
            Parcel parcel = this.f634e;
            parcel.setDataPosition(i12);
            int readInt = parcel.readInt();
            this.f640k = parcel.readInt();
            this.f639j += readInt;
        }
        return this.f640k == i10;
    }

    @Override // A4.a
    public final void i(int i10) {
        int i11 = this.f638i;
        SparseIntArray sparseIntArray = this.f633d;
        Parcel parcel = this.f634e;
        if (i11 >= 0) {
            int i12 = sparseIntArray.get(i11);
            int dataPosition = parcel.dataPosition();
            parcel.setDataPosition(i12);
            parcel.writeInt(dataPosition - i12);
            parcel.setDataPosition(dataPosition);
        }
        this.f638i = i10;
        sparseIntArray.put(i10, parcel.dataPosition());
        parcel.writeInt(0);
        parcel.writeInt(i10);
    }

    public b(Parcel parcel, int i10, int i11, String str, C5263f c5263f, C5263f c5263f2, C5263f c5263f3) {
        super(c5263f, c5263f2, c5263f3);
        this.f633d = new SparseIntArray();
        this.f638i = -1;
        this.f640k = -1;
        this.f634e = parcel;
        this.f635f = i10;
        this.f636g = i11;
        this.f639j = i10;
        this.f637h = str;
    }
}
