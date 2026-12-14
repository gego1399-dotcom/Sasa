package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.lifecycle.EnumC1343q;
import java.util.ArrayList;
import java.util.Objects;

/* loaded from: classes3.dex */
final class BackStackRecordState implements Parcelable {
    public static final Parcelable.Creator<BackStackRecordState> CREATOR = new C1294b(0);

    /* renamed from: a, reason: collision with root package name */
    public final int[] f21357a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f21358b;

    /* renamed from: c, reason: collision with root package name */
    public final int[] f21359c;

    /* renamed from: d, reason: collision with root package name */
    public final int[] f21360d;

    /* renamed from: e, reason: collision with root package name */
    public final int f21361e;

    /* renamed from: f, reason: collision with root package name */
    public final String f21362f;

    /* renamed from: g, reason: collision with root package name */
    public final int f21363g;

    /* renamed from: h, reason: collision with root package name */
    public final int f21364h;

    /* renamed from: i, reason: collision with root package name */
    public final CharSequence f21365i;

    /* renamed from: j, reason: collision with root package name */
    public final int f21366j;

    /* renamed from: k, reason: collision with root package name */
    public final CharSequence f21367k;

    /* renamed from: l, reason: collision with root package name */
    public final ArrayList f21368l;
    public final ArrayList m;
    public final boolean n;

    public BackStackRecordState(C1292a c1292a) {
        int size = c1292a.f21620c.size();
        this.f21357a = new int[size * 6];
        if (!c1292a.f21626i) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f21358b = new ArrayList(size);
        this.f21359c = new int[size];
        this.f21360d = new int[size];
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            t0 t0Var = (t0) c1292a.f21620c.get(i11);
            int i12 = i10 + 1;
            this.f21357a[i10] = t0Var.f21607a;
            ArrayList arrayList = this.f21358b;
            I i13 = t0Var.f21608b;
            arrayList.add(i13 != null ? i13.mWho : null);
            int[] iArr = this.f21357a;
            iArr[i12] = t0Var.f21609c ? 1 : 0;
            iArr[i10 + 2] = t0Var.f21610d;
            iArr[i10 + 3] = t0Var.f21611e;
            int i14 = i10 + 5;
            iArr[i10 + 4] = t0Var.f21612f;
            i10 += 6;
            iArr[i14] = t0Var.f21613g;
            this.f21359c[i11] = t0Var.f21614h.ordinal();
            this.f21360d[i11] = t0Var.f21615i.ordinal();
        }
        this.f21361e = c1292a.f21625h;
        this.f21362f = c1292a.f21628k;
        this.f21363g = c1292a.f21476v;
        this.f21364h = c1292a.f21629l;
        this.f21365i = c1292a.m;
        this.f21366j = c1292a.n;
        this.f21367k = c1292a.f21630o;
        this.f21368l = c1292a.f21631p;
        this.m = c1292a.f21632q;
        this.n = c1292a.f21633r;
    }

    public final C1292a a(k0 k0Var) {
        C1292a c1292a = new C1292a(k0Var);
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int[] iArr = this.f21357a;
            boolean z5 = true;
            if (i11 >= iArr.length) {
                break;
            }
            t0 t0Var = new t0();
            int i13 = i11 + 1;
            t0Var.f21607a = iArr[i11];
            if (k0.L(2)) {
                Objects.toString(c1292a);
                int i14 = iArr[i13];
            }
            t0Var.f21614h = EnumC1343q.values()[this.f21359c[i12]];
            t0Var.f21615i = EnumC1343q.values()[this.f21360d[i12]];
            int i15 = i11 + 2;
            if (iArr[i13] == 0) {
                z5 = false;
            }
            t0Var.f21609c = z5;
            int i16 = iArr[i15];
            t0Var.f21610d = i16;
            int i17 = iArr[i11 + 3];
            t0Var.f21611e = i17;
            int i18 = i11 + 5;
            int i19 = iArr[i11 + 4];
            t0Var.f21612f = i19;
            i11 += 6;
            int i20 = iArr[i18];
            t0Var.f21613g = i20;
            c1292a.f21621d = i16;
            c1292a.f21622e = i17;
            c1292a.f21623f = i19;
            c1292a.f21624g = i20;
            c1292a.b(t0Var);
            i12++;
        }
        c1292a.f21625h = this.f21361e;
        c1292a.f21628k = this.f21362f;
        c1292a.f21626i = true;
        c1292a.f21629l = this.f21364h;
        c1292a.m = this.f21365i;
        c1292a.n = this.f21366j;
        c1292a.f21630o = this.f21367k;
        c1292a.f21631p = this.f21368l;
        c1292a.f21632q = this.m;
        c1292a.f21633r = this.n;
        c1292a.f21476v = this.f21363g;
        while (true) {
            ArrayList arrayList = this.f21358b;
            if (i10 >= arrayList.size()) {
                c1292a.f(1);
                return c1292a;
            }
            String str = (String) arrayList.get(i10);
            if (str != null) {
                ((t0) c1292a.f21620c.get(i10)).f21608b = k0Var.f21534c.b(str);
            }
            i10++;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeIntArray(this.f21357a);
        parcel.writeStringList(this.f21358b);
        parcel.writeIntArray(this.f21359c);
        parcel.writeIntArray(this.f21360d);
        parcel.writeInt(this.f21361e);
        parcel.writeString(this.f21362f);
        parcel.writeInt(this.f21363g);
        parcel.writeInt(this.f21364h);
        TextUtils.writeToParcel(this.f21365i, parcel, 0);
        parcel.writeInt(this.f21366j);
        TextUtils.writeToParcel(this.f21367k, parcel, 0);
        parcel.writeStringList(this.f21368l);
        parcel.writeStringList(this.m);
        parcel.writeInt(this.n ? 1 : 0);
    }

    public BackStackRecordState(Parcel parcel) {
        this.f21357a = parcel.createIntArray();
        this.f21358b = parcel.createStringArrayList();
        this.f21359c = parcel.createIntArray();
        this.f21360d = parcel.createIntArray();
        this.f21361e = parcel.readInt();
        this.f21362f = parcel.readString();
        this.f21363g = parcel.readInt();
        this.f21364h = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f21365i = (CharSequence) creator.createFromParcel(parcel);
        this.f21366j = parcel.readInt();
        this.f21367k = (CharSequence) creator.createFromParcel(parcel);
        this.f21368l = parcel.createStringArrayList();
        this.m = parcel.createStringArrayList();
        this.n = parcel.readInt() != 0;
    }
}
