package com.huawei.hms.common.parcel;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.util.SparseLongArray;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;

/* loaded from: classes4.dex */
public class ParcelWrite {

    /* renamed from: a, reason: collision with root package name */
    private static final int f33870a = 65262;

    /* renamed from: b, reason: collision with root package name */
    private Parcel f33871b;

    public ParcelWrite(Parcel parcel) {
        this.f33871b = parcel;
    }

    private int a(int i10) {
        this.f33871b.writeInt(i10 | (-65536));
        this.f33871b.writeInt(0);
        return this.f33871b.dataPosition();
    }

    private void b(int i10) {
        int dataPosition = this.f33871b.dataPosition();
        this.f33871b.setDataPosition(i10 - 4);
        this.f33871b.writeInt(dataPosition - i10);
        this.f33871b.setDataPosition(dataPosition);
    }

    public int beginObjectHeader() {
        return a(f33870a);
    }

    public void finishObjectHeader(int i10) {
        b(i10);
    }

    public void writeBigDecimal(int i10, BigDecimal bigDecimal, boolean z5) {
        if (bigDecimal == null) {
            if (z5) {
                a(i10, 0);
            }
        } else {
            int a2 = a(i10);
            this.f33871b.writeByteArray(bigDecimal.unscaledValue().toByteArray());
            this.f33871b.writeInt(bigDecimal.scale());
            b(a2);
        }
    }

    public void writeBigDecimalArray(int i10, BigDecimal[] bigDecimalArr, boolean z5) {
        if (bigDecimalArr == null) {
            if (z5) {
                a(i10, 0);
                return;
            }
            return;
        }
        int a2 = a(i10);
        int length = bigDecimalArr.length;
        this.f33871b.writeInt(length);
        for (int i11 = 0; i11 < length; i11++) {
            this.f33871b.writeByteArray(bigDecimalArr[i11].unscaledValue().toByteArray());
            this.f33871b.writeInt(bigDecimalArr[i11].scale());
        }
        b(a2);
    }

    public void writeBigInteger(int i10, BigInteger bigInteger, boolean z5) {
        if (bigInteger == null) {
            if (z5) {
                a(i10, 0);
            }
        } else {
            int a2 = a(i10);
            this.f33871b.writeByteArray(bigInteger.toByteArray());
            b(a2);
        }
    }

    public void writeBigIntegerArray(int i10, BigInteger[] bigIntegerArr, boolean z5) {
        if (bigIntegerArr == null) {
            if (z5) {
                a(i10, 0);
                return;
            }
            return;
        }
        int a2 = a(i10);
        this.f33871b.writeInt(bigIntegerArr.length);
        for (BigInteger bigInteger : bigIntegerArr) {
            this.f33871b.writeByteArray(bigInteger.toByteArray());
        }
        b(a2);
    }

    public void writeBoolean(int i10, boolean z5) {
        a(i10, 4);
        this.f33871b.writeInt(z5 ? 1 : 0);
    }

    public void writeBooleanArray(int i10, boolean[] zArr, boolean z5) {
        if (zArr == null) {
            if (z5) {
                a(i10, 0);
            }
        } else {
            int a2 = a(i10);
            this.f33871b.writeBooleanArray(zArr);
            b(a2);
        }
    }

    public void writeBooleanList(int i10, List<Boolean> list, boolean z5) {
        if (list == null) {
            if (z5) {
                a(i10, 0);
                return;
            }
            return;
        }
        int a2 = a(i10);
        int size = list.size();
        this.f33871b.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            this.f33871b.writeInt(list.get(i11).booleanValue() ? 1 : 0);
        }
        b(a2);
    }

    public void writeBooleanObject(int i10, Boolean bool) {
        writeBooleanObject(i10, bool, false);
    }

    public void writeBundle(int i10, Bundle bundle, boolean z5) {
        if (bundle == null) {
            if (z5) {
                a(i10, 0);
            }
        } else {
            int a2 = a(i10);
            this.f33871b.writeBundle(bundle);
            b(a2);
        }
    }

    public void writeByte(int i10, byte b7) {
        a(i10, 4);
        this.f33871b.writeInt(b7);
    }

    public void writeByteArray(int i10, byte[] bArr, boolean z5) {
        if (bArr == null) {
            if (z5) {
                a(i10, 0);
            }
        } else {
            int a2 = a(i10);
            this.f33871b.writeByteArray(bArr);
            b(a2);
        }
    }

    public void writeByteArrayArray(int i10, byte[][] bArr, boolean z5) {
        if (bArr == null) {
            if (z5) {
                a(i10, 0);
                return;
            }
            return;
        }
        int a2 = a(i10);
        this.f33871b.writeInt(bArr.length);
        for (byte[] bArr2 : bArr) {
            this.f33871b.writeByteArray(bArr2);
        }
        b(a2);
    }

    public void writeByteArraySparseArray(int i10, SparseArray<byte[]> sparseArray, boolean z5) {
        if (sparseArray == null) {
            if (z5) {
                a(i10, 0);
                return;
            }
            return;
        }
        int a2 = a(i10);
        int size = sparseArray.size();
        this.f33871b.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            this.f33871b.writeInt(sparseArray.keyAt(i11));
            this.f33871b.writeByteArray(sparseArray.valueAt(i11));
        }
        b(a2);
    }

    public void writeChar(int i10, char c2) {
        a(i10, 4);
        this.f33871b.writeInt(c2);
    }

    public void writeCharArray(int i10, char[] cArr, boolean z5) {
        if (cArr == null) {
            if (z5) {
                a(i10, 0);
            }
        } else {
            int a2 = a(i10);
            this.f33871b.writeCharArray(cArr);
            b(a2);
        }
    }

    public void writeDouble(int i10, double d7) {
        a(i10, 8);
        this.f33871b.writeDouble(d7);
    }

    public void writeDoubleArray(int i10, double[] dArr, boolean z5) {
        if (dArr == null) {
            if (z5) {
                a(i10, 0);
            }
        } else {
            int a2 = a(i10);
            this.f33871b.writeDoubleArray(dArr);
            b(a2);
        }
    }

    public void writeDoubleList(int i10, List<Double> list, boolean z5) {
        if (list == null) {
            if (z5) {
                a(i10, 0);
                return;
            }
            return;
        }
        int a2 = a(i10);
        int size = list.size();
        this.f33871b.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            this.f33871b.writeDouble(list.get(i11).doubleValue());
        }
        b(a2);
    }

    public void writeDoubleObject(int i10, Double d7, boolean z5) {
        if (d7 != null) {
            a(i10, 8);
            this.f33871b.writeDouble(d7.doubleValue());
        } else if (z5) {
            a(i10, 0);
        }
    }

    public void writeDoubleSparseArray(int i10, SparseArray<Double> sparseArray, boolean z5) {
        if (sparseArray == null) {
            if (z5) {
                a(i10, 0);
                return;
            }
            return;
        }
        int a2 = a(i10);
        int size = sparseArray.size();
        this.f33871b.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            this.f33871b.writeInt(sparseArray.keyAt(i11));
            this.f33871b.writeDouble(sparseArray.valueAt(i11).doubleValue());
        }
        b(a2);
    }

    public void writeFloat(int i10, float f6) {
        a(i10, 4);
        this.f33871b.writeFloat(f6);
    }

    public void writeFloatArray(int i10, float[] fArr, boolean z5) {
        if (fArr == null) {
            if (z5) {
                a(i10, 0);
            }
        } else {
            int a2 = a(i10);
            this.f33871b.writeFloatArray(fArr);
            b(a2);
        }
    }

    public void writeFloatList(int i10, List<Float> list, boolean z5) {
        if (list == null) {
            if (z5) {
                a(i10, 0);
                return;
            }
            return;
        }
        int a2 = a(i10);
        int size = list.size();
        this.f33871b.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            this.f33871b.writeFloat(list.get(i11).floatValue());
        }
        b(a2);
    }

    public void writeFloatObject(int i10, Float f6, boolean z5) {
        if (f6 != null) {
            a(i10, 4);
            this.f33871b.writeFloat(f6.floatValue());
        } else if (z5) {
            a(i10, 0);
        }
    }

    public void writeFloatSparseArray(int i10, SparseArray<Float> sparseArray, boolean z5) {
        if (sparseArray == null) {
            if (z5) {
                a(i10, 0);
                return;
            }
            return;
        }
        int a2 = a(i10);
        int size = sparseArray.size();
        this.f33871b.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            this.f33871b.writeInt(sparseArray.keyAt(i11));
            this.f33871b.writeFloat(sparseArray.valueAt(i11).floatValue());
        }
        b(a2);
    }

    public void writeIBinder(int i10, IBinder iBinder, boolean z5) {
        if (iBinder == null) {
            if (z5) {
                a(i10, 0);
            }
        } else {
            int a2 = a(i10);
            this.f33871b.writeStrongBinder(iBinder);
            b(a2);
        }
    }

    public void writeIBinderArray(int i10, IBinder[] iBinderArr, boolean z5) {
        if (iBinderArr == null) {
            if (z5) {
                a(i10, 0);
            }
        } else {
            int a2 = a(i10);
            this.f33871b.writeBinderArray(iBinderArr);
            b(a2);
        }
    }

    public void writeIBinderList(int i10, List<IBinder> list, boolean z5) {
        if (list == null) {
            if (z5) {
                a(i10, 0);
            }
        } else {
            int a2 = a(i10);
            this.f33871b.writeBinderList(list);
            b(a2);
        }
    }

    public void writeIBinderSparseArray(int i10, SparseArray<IBinder> sparseArray, boolean z5) {
        if (sparseArray == null) {
            if (z5) {
                a(i10, 0);
                return;
            }
            return;
        }
        int a2 = a(i10);
        int size = sparseArray.size();
        this.f33871b.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            this.f33871b.writeInt(sparseArray.keyAt(i11));
            this.f33871b.writeStrongBinder(sparseArray.valueAt(i11));
        }
        b(a2);
    }

    public void writeInt(int i10, int i11) {
        a(i10, 4);
        this.f33871b.writeInt(i11);
    }

    public void writeIntArray(int i10, int[] iArr, boolean z5) {
        if (iArr == null) {
            if (z5) {
                a(i10, 0);
            }
        } else {
            int a2 = a(i10);
            this.f33871b.writeIntArray(iArr);
            b(a2);
        }
    }

    public void writeIntegerList(int i10, List<Integer> list, boolean z5) {
        if (list == null) {
            if (z5) {
                a(i10, 0);
                return;
            }
            return;
        }
        int a2 = a(i10);
        int size = list.size();
        this.f33871b.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            this.f33871b.writeInt(list.get(i11).intValue());
        }
        b(a2);
    }

    public void writeIntegerObject(int i10, Integer num, boolean z5) {
        if (num != null) {
            a(i10, 4);
            this.f33871b.writeInt(num.intValue());
        } else if (z5) {
            a(i10, 0);
        }
    }

    public void writeList(int i10, List list, boolean z5) {
        if (list == null) {
            if (z5) {
                a(i10, 0);
            }
        } else {
            int a2 = a(i10);
            this.f33871b.writeList(list);
            b(a2);
        }
    }

    public void writeLong(int i10, long j10) {
        a(i10, 8);
        this.f33871b.writeLong(j10);
    }

    public void writeLongArray(int i10, long[] jArr, boolean z5) {
        if (jArr == null) {
            if (z5) {
                a(i10, 0);
            }
        } else {
            int a2 = a(i10);
            this.f33871b.writeLongArray(jArr);
            b(a2);
        }
    }

    public void writeLongList(int i10, List<Long> list, boolean z5) {
        if (list == null) {
            if (z5) {
                a(i10, 0);
                return;
            }
            return;
        }
        int a2 = a(i10);
        int size = list.size();
        this.f33871b.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            this.f33871b.writeLong(list.get(i11).longValue());
        }
        b(a2);
    }

    public void writeLongObject(int i10, Long l10, boolean z5) {
        if (l10 != null) {
            a(i10, 8);
            this.f33871b.writeLong(l10.longValue());
        } else if (z5) {
            a(i10, 0);
        }
    }

    public void writeParcel(int i10, Parcel parcel, boolean z5) {
        if (parcel == null) {
            if (z5) {
                a(i10, 0);
            }
        } else {
            int a2 = a(i10);
            this.f33871b.appendFrom(parcel, 0, parcel.dataSize());
            b(a2);
        }
    }

    public void writeParcelArray(int i10, Parcel[] parcelArr, boolean z5) {
        if (parcelArr == null) {
            if (z5) {
                a(i10, 0);
                return;
            }
            return;
        }
        int a2 = a(i10);
        this.f33871b.writeInt(parcelArr.length);
        for (Parcel parcel : parcelArr) {
            if (parcel != null) {
                this.f33871b.writeInt(parcel.dataSize());
                this.f33871b.appendFrom(parcel, 0, parcel.dataSize());
            } else {
                this.f33871b.writeInt(0);
            }
        }
        b(a2);
    }

    public void writeParcelList(int i10, List<Parcel> list, boolean z5) {
        if (list == null) {
            if (z5) {
                a(i10, 0);
                return;
            }
            return;
        }
        int a2 = a(i10);
        int size = list.size();
        this.f33871b.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            Parcel parcel = list.get(i11);
            if (parcel != null) {
                this.f33871b.writeInt(parcel.dataSize());
                this.f33871b.appendFrom(parcel, 0, parcel.dataSize());
            } else {
                this.f33871b.writeInt(0);
            }
        }
        b(a2);
    }

    public void writeParcelSparseArray(int i10, SparseArray<Parcel> sparseArray, boolean z5) {
        if (sparseArray == null) {
            if (z5) {
                a(i10, 0);
                return;
            }
            return;
        }
        int a2 = a(i10);
        int size = sparseArray.size();
        this.f33871b.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            this.f33871b.writeInt(sparseArray.keyAt(i11));
            Parcel valueAt = sparseArray.valueAt(i11);
            if (valueAt != null) {
                this.f33871b.writeInt(valueAt.dataSize());
                this.f33871b.appendFrom(valueAt, 0, valueAt.dataSize());
            } else {
                this.f33871b.writeInt(0);
            }
        }
        b(a2);
    }

    public void writeParcelable(int i10, Parcelable parcelable, int i11, boolean z5) {
        if (parcelable == null) {
            if (z5) {
                a(i10, 0);
            }
        } else {
            int a2 = a(i10);
            parcelable.writeToParcel(this.f33871b, i11);
            b(a2);
        }
    }

    public void writeShort(int i10, short s6) {
        a(i10, 4);
        this.f33871b.writeInt(s6);
    }

    public void writeSparseBooleanArray(int i10, SparseBooleanArray sparseBooleanArray, boolean z5) {
        if (sparseBooleanArray == null) {
            if (z5) {
                a(i10, 0);
            }
        } else {
            int a2 = a(i10);
            this.f33871b.writeSparseBooleanArray(sparseBooleanArray);
            b(a2);
        }
    }

    public void writeSparseIntArray(int i10, SparseIntArray sparseIntArray, boolean z5) {
        if (sparseIntArray == null) {
            if (z5) {
                a(i10, 0);
                return;
            }
            return;
        }
        int a2 = a(i10);
        int size = sparseIntArray.size();
        this.f33871b.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            this.f33871b.writeInt(sparseIntArray.keyAt(i11));
            this.f33871b.writeInt(sparseIntArray.valueAt(i11));
        }
        b(a2);
    }

    public void writeSparseLongArray(int i10, SparseLongArray sparseLongArray, boolean z5) {
        if (sparseLongArray == null) {
            if (z5) {
                a(i10, 0);
                return;
            }
            return;
        }
        int a2 = a(i10);
        int size = sparseLongArray.size();
        this.f33871b.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            this.f33871b.writeInt(sparseLongArray.keyAt(i11));
            this.f33871b.writeLong(sparseLongArray.valueAt(i11));
        }
        b(a2);
    }

    public void writeString(int i10, String str, boolean z5) {
        if (str == null) {
            if (z5) {
                a(i10, 0);
            }
        } else {
            int a2 = a(i10);
            this.f33871b.writeString(str);
            b(a2);
        }
    }

    public void writeStringArray(int i10, String[] strArr, boolean z5) {
        if (strArr == null) {
            if (z5) {
                a(i10, 0);
            }
        } else {
            int a2 = a(i10);
            this.f33871b.writeStringArray(strArr);
            b(a2);
        }
    }

    public void writeStringList(int i10, List<String> list, boolean z5) {
        if (list == null) {
            if (z5) {
                a(i10, 0);
            }
        } else {
            int a2 = a(i10);
            this.f33871b.writeStringList(list);
            b(a2);
        }
    }

    public void writeStringSparseArray(int i10, SparseArray<String> sparseArray, boolean z5) {
        if (sparseArray == null) {
            if (z5) {
                a(i10, 0);
                return;
            }
            return;
        }
        int a2 = a(i10);
        int size = sparseArray.size();
        this.f33871b.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            this.f33871b.writeInt(sparseArray.keyAt(i11));
            this.f33871b.writeString(sparseArray.valueAt(i11));
        }
        b(a2);
    }

    public <T extends Parcelable> void writeTypedArray(int i10, T[] tArr, int i11, boolean z5) {
        if (tArr == null) {
            if (z5) {
                a(i10, 0);
                return;
            }
            return;
        }
        int a2 = a(i10);
        this.f33871b.writeInt(tArr.length);
        for (T t9 : tArr) {
            if (t9 == null) {
                this.f33871b.writeInt(0);
            } else {
                a((ParcelWrite) t9, i11);
            }
        }
        b(a2);
    }

    public <T extends Parcelable> void writeTypedList(int i10, List<T> list, boolean z5) {
        if (list == null) {
            if (z5) {
                a(i10, 0);
                return;
            }
            return;
        }
        int a2 = a(i10);
        int size = list.size();
        this.f33871b.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            T t9 = list.get(i11);
            if (t9 == null) {
                this.f33871b.writeInt(0);
            } else {
                a((ParcelWrite) t9, 0);
            }
        }
        b(a2);
    }

    public <T extends Parcelable> void writeTypedSparseArray(int i10, SparseArray<T> sparseArray, boolean z5) {
        if (sparseArray == null) {
            if (z5) {
                a(i10, 0);
                return;
            }
            return;
        }
        int a2 = a(i10);
        int size = sparseArray.size();
        this.f33871b.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            this.f33871b.writeInt(sparseArray.keyAt(i11));
            T valueAt = sparseArray.valueAt(i11);
            if (valueAt == null) {
                this.f33871b.writeInt(0);
            } else {
                a((ParcelWrite) valueAt, 0);
            }
        }
        b(a2);
    }

    private void a(int i10, int i11) {
        if (i11 < 65535) {
            this.f33871b.writeInt(i10 | (i11 << 16));
        } else {
            this.f33871b.writeInt(i10 | (-65536));
            this.f33871b.writeInt(i11);
        }
    }

    public void writeBooleanObject(int i10, Boolean bool, boolean z5) {
        if (bool != null) {
            a(i10, 4);
            this.f33871b.writeInt(bool.booleanValue() ? 1 : 0);
        } else if (z5) {
            a(i10, 0);
        }
    }

    private <T extends Parcelable> void a(T t9, int i10) {
        int dataPosition = this.f33871b.dataPosition();
        this.f33871b.writeInt(1);
        int dataPosition2 = this.f33871b.dataPosition();
        t9.writeToParcel(this.f33871b, i10);
        int dataPosition3 = this.f33871b.dataPosition();
        this.f33871b.setDataPosition(dataPosition);
        this.f33871b.writeInt(dataPosition3 - dataPosition2);
        this.f33871b.setDataPosition(dataPosition3);
    }
}
