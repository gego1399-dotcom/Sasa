package com.huawei.hms.common.parcel;

import A.B;
import Rh.C;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.util.SparseLongArray;
import j0.f;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes4.dex */
public class ParcelReader {

    /* renamed from: a, reason: collision with root package name */
    private static final int f33864a = 0;

    /* renamed from: b, reason: collision with root package name */
    private static final int f33865b = 1;

    /* renamed from: c, reason: collision with root package name */
    private static final int f33866c = 65262;

    /* renamed from: d, reason: collision with root package name */
    public HashMap<Integer, Integer[]> f33867d = new HashMap<>();

    /* renamed from: e, reason: collision with root package name */
    private Parcel f33868e;

    public class ParseException extends RuntimeException {
        public ParseException(String str, Parcel parcel) {
            super(str);
        }
    }

    public ParcelReader(Parcel parcel) {
        this.f33868e = parcel;
        a();
    }

    private int a(int i10) {
        if (i10 < 0) {
            return 0;
        }
        if (i10 > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        return i10;
    }

    private int b(int i10) {
        Integer[] numArr = this.f33867d.get(Integer.valueOf(i10));
        if (numArr != null) {
            this.f33868e.setDataPosition(numArr[0].intValue());
            return numArr[1].intValue();
        }
        throw new ParseException("Field is null:" + numArr, this.f33868e);
    }

    public BigDecimal createBigDecimal(int i10, BigDecimal bigDecimal) {
        if (!this.f33867d.containsKey(Integer.valueOf(i10))) {
            return bigDecimal;
        }
        int b7 = b(i10);
        if (b7 == 0) {
            return null;
        }
        int dataPosition = this.f33868e.dataPosition();
        byte[] createByteArray = this.f33868e.createByteArray();
        int readInt = this.f33868e.readInt();
        this.f33868e.setDataPosition(dataPosition + b7);
        return new BigDecimal(new BigInteger(createByteArray), readInt);
    }

    public BigDecimal[] createBigDecimalArray(int i10, BigDecimal[] bigDecimalArr) {
        if (!this.f33867d.containsKey(Integer.valueOf(i10))) {
            return bigDecimalArr;
        }
        int b7 = b(i10);
        if (b7 == 0) {
            return null;
        }
        int dataPosition = this.f33868e.dataPosition();
        int a2 = a(this.f33868e.readInt());
        BigDecimal[] bigDecimalArr2 = new BigDecimal[a2];
        for (int i11 = 0; i11 < a2; i11++) {
            byte[] createByteArray = this.f33868e.createByteArray();
            bigDecimalArr2[i11] = new BigDecimal(new BigInteger(createByteArray), this.f33868e.readInt());
        }
        this.f33868e.setDataPosition(dataPosition + b7);
        return bigDecimalArr2;
    }

    public BigInteger createBigInteger(int i10, BigInteger bigInteger) {
        if (!this.f33867d.containsKey(Integer.valueOf(i10))) {
            return bigInteger;
        }
        int b7 = b(i10);
        if (b7 == 0) {
            return null;
        }
        int dataPosition = this.f33868e.dataPosition();
        byte[] createByteArray = this.f33868e.createByteArray();
        this.f33868e.setDataPosition(dataPosition + b7);
        return new BigInteger(createByteArray);
    }

    public BigInteger[] createBigIntegerArray(int i10, BigInteger[] bigIntegerArr) {
        if (!this.f33867d.containsKey(Integer.valueOf(i10))) {
            return bigIntegerArr;
        }
        int b7 = b(i10);
        if (b7 == 0) {
            return null;
        }
        int dataPosition = this.f33868e.dataPosition();
        int a2 = a(this.f33868e.readInt());
        BigInteger[] bigIntegerArr2 = new BigInteger[a2];
        for (int i11 = 0; i11 < a2; i11++) {
            bigIntegerArr2[i11] = new BigInteger(this.f33868e.createByteArray());
        }
        this.f33868e.setDataPosition(dataPosition + b7);
        return bigIntegerArr2;
    }

    public boolean[] createBooleanArray(int i10, boolean[] zArr) {
        if (!this.f33867d.containsKey(Integer.valueOf(i10))) {
            return zArr;
        }
        int b7 = b(i10);
        if (b7 == 0) {
            return null;
        }
        int dataPosition = this.f33868e.dataPosition();
        boolean[] createBooleanArray = this.f33868e.createBooleanArray();
        this.f33868e.setDataPosition(dataPosition + b7);
        return createBooleanArray;
    }

    public ArrayList<Boolean> createBooleanList(int i10, ArrayList<Boolean> arrayList) {
        if (!this.f33867d.containsKey(Integer.valueOf(i10))) {
            return arrayList;
        }
        int b7 = b(i10);
        if (b7 == 0) {
            return null;
        }
        int dataPosition = this.f33868e.dataPosition();
        ArrayList<Boolean> arrayList2 = new ArrayList<>();
        int a2 = a(this.f33868e.readInt());
        for (int i11 = 0; i11 < a2; i11++) {
            arrayList2.add(Boolean.valueOf(this.f33868e.readInt() != 0));
        }
        this.f33868e.setDataPosition(dataPosition + b7);
        return arrayList2;
    }

    public byte[] createByteArray(int i10, byte[] bArr) {
        if (!this.f33867d.containsKey(Integer.valueOf(i10))) {
            return bArr;
        }
        int b7 = b(i10);
        if (b7 == 0) {
            return null;
        }
        int dataPosition = this.f33868e.dataPosition();
        byte[] createByteArray = this.f33868e.createByteArray();
        this.f33868e.setDataPosition(dataPosition + b7);
        return createByteArray;
    }

    public byte[][] createByteArrayArray(int i10, byte[][] bArr) {
        if (!this.f33867d.containsKey(Integer.valueOf(i10))) {
            return bArr;
        }
        int b7 = b(i10);
        if (b7 == 0) {
            return null;
        }
        int dataPosition = this.f33868e.dataPosition();
        int a2 = a(this.f33868e.readInt());
        byte[][] bArr2 = new byte[a2][];
        for (int i11 = 0; i11 < a2; i11++) {
            bArr2[i11] = this.f33868e.createByteArray();
        }
        this.f33868e.setDataPosition(dataPosition + b7);
        return bArr2;
    }

    public SparseArray<byte[]> createByteArraySparseArray(int i10, SparseArray<byte[]> sparseArray) {
        if (!this.f33867d.containsKey(Integer.valueOf(i10))) {
            return sparseArray;
        }
        int b7 = b(i10);
        if (b7 == 0) {
            return null;
        }
        int dataPosition = this.f33868e.dataPosition();
        int a2 = a(this.f33868e.readInt());
        SparseArray<byte[]> sparseArray2 = new SparseArray<>(a2);
        for (int i11 = 0; i11 < a2; i11++) {
            sparseArray2.append(this.f33868e.readInt(), this.f33868e.createByteArray());
        }
        this.f33868e.setDataPosition(dataPosition + b7);
        return sparseArray2;
    }

    public char[] createCharArray(int i10, char[] cArr) {
        if (!this.f33867d.containsKey(Integer.valueOf(i10))) {
            return cArr;
        }
        int b7 = b(i10);
        if (b7 == 0) {
            return null;
        }
        int dataPosition = this.f33868e.dataPosition();
        char[] createCharArray = this.f33868e.createCharArray();
        this.f33868e.setDataPosition(dataPosition + b7);
        return createCharArray;
    }

    public double[] createDoubleArray(int i10, double[] dArr) {
        if (!this.f33867d.containsKey(Integer.valueOf(i10))) {
            return dArr;
        }
        int b7 = b(i10);
        if (b7 == 0) {
            return null;
        }
        int dataPosition = this.f33868e.dataPosition();
        double[] createDoubleArray = this.f33868e.createDoubleArray();
        this.f33868e.setDataPosition(dataPosition + b7);
        return createDoubleArray;
    }

    public ArrayList<Double> createDoubleList(int i10, ArrayList<Double> arrayList) {
        if (!this.f33867d.containsKey(Integer.valueOf(i10))) {
            return arrayList;
        }
        int b7 = b(i10);
        if (b7 == 0) {
            return null;
        }
        int dataPosition = this.f33868e.dataPosition();
        ArrayList<Double> arrayList2 = new ArrayList<>();
        int a2 = a(this.f33868e.readInt());
        for (int i11 = 0; i11 < a2; i11++) {
            arrayList2.add(Double.valueOf(this.f33868e.readDouble()));
        }
        this.f33868e.setDataPosition(dataPosition + b7);
        return arrayList2;
    }

    public SparseArray<Double> createDoubleSparseArray(int i10, SparseArray<Double> sparseArray) {
        if (!this.f33867d.containsKey(Integer.valueOf(i10))) {
            return sparseArray;
        }
        int b7 = b(i10);
        if (b7 == 0) {
            return null;
        }
        int dataPosition = this.f33868e.dataPosition();
        SparseArray<Double> sparseArray2 = new SparseArray<>();
        int a2 = a(this.f33868e.readInt());
        for (int i11 = 0; i11 < a2; i11++) {
            sparseArray2.append(this.f33868e.readInt(), Double.valueOf(this.f33868e.readDouble()));
        }
        this.f33868e.setDataPosition(dataPosition + b7);
        return sparseArray2;
    }

    public float[] createFloatArray(int i10, float[] fArr) {
        if (!this.f33867d.containsKey(Integer.valueOf(i10))) {
            return fArr;
        }
        int b7 = b(i10);
        if (b7 == 0) {
            return null;
        }
        int dataPosition = this.f33868e.dataPosition();
        float[] createFloatArray = this.f33868e.createFloatArray();
        this.f33868e.setDataPosition(dataPosition + b7);
        return createFloatArray;
    }

    public ArrayList<Float> createFloatList(int i10, ArrayList<Float> arrayList) {
        if (!this.f33867d.containsKey(Integer.valueOf(i10))) {
            return arrayList;
        }
        int b7 = b(i10);
        if (b7 == 0) {
            return null;
        }
        int dataPosition = this.f33868e.dataPosition();
        ArrayList<Float> arrayList2 = new ArrayList<>();
        int a2 = a(this.f33868e.readInt());
        for (int i11 = 0; i11 < a2; i11++) {
            arrayList2.add(Float.valueOf(this.f33868e.readFloat()));
        }
        this.f33868e.setDataPosition(dataPosition + b7);
        return arrayList2;
    }

    public SparseArray<Float> createFloatSparseArray(int i10, SparseArray<Float> sparseArray) {
        if (!this.f33867d.containsKey(Integer.valueOf(i10))) {
            return sparseArray;
        }
        int b7 = b(i10);
        if (b7 == 0) {
            return null;
        }
        int dataPosition = this.f33868e.dataPosition();
        SparseArray<Float> sparseArray2 = new SparseArray<>();
        int a2 = a(this.f33868e.readInt());
        for (int i11 = 0; i11 < a2; i11++) {
            sparseArray2.append(this.f33868e.readInt(), Float.valueOf(this.f33868e.readFloat()));
        }
        this.f33868e.setDataPosition(dataPosition + b7);
        return sparseArray2;
    }

    public IBinder[] createIBinderArray(int i10, IBinder[] iBinderArr) {
        if (!this.f33867d.containsKey(Integer.valueOf(i10))) {
            return iBinderArr;
        }
        int b7 = b(i10);
        if (b7 == 0) {
            return null;
        }
        int dataPosition = this.f33868e.dataPosition();
        IBinder[] createBinderArray = this.f33868e.createBinderArray();
        this.f33868e.setDataPosition(dataPosition + b7);
        return createBinderArray;
    }

    public ArrayList<IBinder> createIBinderList(int i10, ArrayList<IBinder> arrayList) {
        if (!this.f33867d.containsKey(Integer.valueOf(i10))) {
            return arrayList;
        }
        int b7 = b(i10);
        if (b7 == 0) {
            return null;
        }
        int dataPosition = this.f33868e.dataPosition();
        ArrayList<IBinder> createBinderArrayList = this.f33868e.createBinderArrayList();
        this.f33868e.setDataPosition(dataPosition + b7);
        return createBinderArrayList;
    }

    public SparseArray<IBinder> createIBinderSparseArray(int i10, SparseArray<IBinder> sparseArray) {
        if (!this.f33867d.containsKey(Integer.valueOf(i10))) {
            return sparseArray;
        }
        int b7 = b(i10);
        if (b7 == 0) {
            return null;
        }
        int dataPosition = this.f33868e.dataPosition();
        int a2 = a(this.f33868e.readInt());
        SparseArray<IBinder> sparseArray2 = new SparseArray<>(a2);
        for (int i11 = 0; i11 < a2; i11++) {
            sparseArray2.append(this.f33868e.readInt(), this.f33868e.readStrongBinder());
        }
        this.f33868e.setDataPosition(dataPosition + b7);
        return sparseArray2;
    }

    public int[] createIntArray(int i10, int[] iArr) {
        if (!this.f33867d.containsKey(Integer.valueOf(i10))) {
            return iArr;
        }
        int b7 = b(i10);
        if (b7 == 0) {
            return null;
        }
        int dataPosition = this.f33868e.dataPosition();
        int[] createIntArray = this.f33868e.createIntArray();
        this.f33868e.setDataPosition(dataPosition + b7);
        return createIntArray;
    }

    public ArrayList<Integer> createIntegerList(int i10, ArrayList<Integer> arrayList) {
        if (!this.f33867d.containsKey(Integer.valueOf(i10))) {
            return arrayList;
        }
        int b7 = b(i10);
        if (b7 == 0) {
            return null;
        }
        int dataPosition = this.f33868e.dataPosition();
        ArrayList<Integer> arrayList2 = new ArrayList<>();
        int a2 = a(this.f33868e.readInt());
        for (int i11 = 0; i11 < a2; i11++) {
            arrayList2.add(Integer.valueOf(this.f33868e.readInt()));
        }
        this.f33868e.setDataPosition(dataPosition + b7);
        return arrayList2;
    }

    public long[] createLongArray(int i10, long[] jArr) {
        if (!this.f33867d.containsKey(Integer.valueOf(i10))) {
            return jArr;
        }
        int b7 = b(i10);
        if (b7 == 0) {
            return null;
        }
        int dataPosition = this.f33868e.dataPosition();
        long[] createLongArray = this.f33868e.createLongArray();
        this.f33868e.setDataPosition(dataPosition + b7);
        return createLongArray;
    }

    public ArrayList<Long> createLongList(int i10, ArrayList<Long> arrayList) {
        if (!this.f33867d.containsKey(Integer.valueOf(i10))) {
            return arrayList;
        }
        int b7 = b(i10);
        if (b7 == 0) {
            return null;
        }
        int dataPosition = this.f33868e.dataPosition();
        ArrayList<Long> arrayList2 = new ArrayList<>();
        int a2 = a(this.f33868e.readInt());
        for (int i11 = 0; i11 < a2; i11++) {
            arrayList2.add(Long.valueOf(this.f33868e.readLong()));
        }
        this.f33868e.setDataPosition(dataPosition + b7);
        return arrayList2;
    }

    public Parcel createParcel(int i10, Parcel parcel) {
        if (!this.f33867d.containsKey(Integer.valueOf(i10))) {
            return parcel;
        }
        int b7 = b(i10);
        if (b7 == 0) {
            return null;
        }
        int dataPosition = this.f33868e.dataPosition();
        Parcel obtain = Parcel.obtain();
        obtain.appendFrom(this.f33868e, dataPosition, b7);
        this.f33868e.setDataPosition(dataPosition + b7);
        return obtain;
    }

    public Parcel[] createParcelArray(int i10, Parcel[] parcelArr) {
        if (!this.f33867d.containsKey(Integer.valueOf(i10))) {
            return parcelArr;
        }
        int b7 = b(i10);
        if (b7 == 0) {
            return null;
        }
        int dataPosition = this.f33868e.dataPosition();
        int a2 = a(this.f33868e.readInt());
        Parcel[] parcelArr2 = new Parcel[a2];
        for (int i11 = 0; i11 < a2; i11++) {
            int readInt = this.f33868e.readInt();
            if (readInt != 0) {
                int dataPosition2 = this.f33868e.dataPosition();
                Parcel obtain = Parcel.obtain();
                obtain.appendFrom(this.f33868e, dataPosition2, readInt);
                parcelArr2[i11] = obtain;
                this.f33868e.setDataPosition(dataPosition2 + readInt);
            } else {
                parcelArr2[i11] = null;
            }
        }
        this.f33868e.setDataPosition(dataPosition + b7);
        return parcelArr2;
    }

    public ArrayList<Parcel> createParcelList(int i10, ArrayList<Parcel> arrayList) {
        if (!this.f33867d.containsKey(Integer.valueOf(i10))) {
            return arrayList;
        }
        int b7 = b(i10);
        if (b7 == 0) {
            return null;
        }
        int dataPosition = this.f33868e.dataPosition();
        int a2 = a(this.f33868e.readInt());
        ArrayList<Parcel> arrayList2 = new ArrayList<>();
        for (int i11 = 0; i11 < a2; i11++) {
            int readInt = this.f33868e.readInt();
            if (readInt != 0) {
                int dataPosition2 = this.f33868e.dataPosition();
                Parcel obtain = Parcel.obtain();
                obtain.appendFrom(this.f33868e, dataPosition2, readInt);
                arrayList2.add(obtain);
                this.f33868e.setDataPosition(dataPosition2 + readInt);
            } else {
                arrayList2.add(null);
            }
        }
        this.f33868e.setDataPosition(dataPosition + b7);
        return arrayList2;
    }

    public SparseArray<Parcel> createParcelSparseArray(int i10, SparseArray<Parcel> sparseArray) {
        if (!this.f33867d.containsKey(Integer.valueOf(i10))) {
            return sparseArray;
        }
        int b7 = b(i10);
        if (b7 == 0) {
            return null;
        }
        int dataPosition = this.f33868e.dataPosition();
        int a2 = a(this.f33868e.readInt());
        SparseArray<Parcel> sparseArray2 = new SparseArray<>();
        for (int i11 = 0; i11 < a2; i11++) {
            int readInt = this.f33868e.readInt();
            int readInt2 = this.f33868e.readInt();
            if (readInt2 != 0) {
                int dataPosition2 = this.f33868e.dataPosition();
                Parcel obtain = Parcel.obtain();
                obtain.appendFrom(this.f33868e, dataPosition2, readInt2);
                sparseArray2.append(readInt, obtain);
                this.f33868e.setDataPosition(dataPosition2 + readInt2);
            } else {
                sparseArray2.append(readInt, null);
            }
        }
        this.f33868e.setDataPosition(dataPosition + b7);
        return sparseArray2;
    }

    public SparseBooleanArray createSparseBooleanArray(int i10, SparseBooleanArray sparseBooleanArray) {
        if (!this.f33867d.containsKey(Integer.valueOf(i10))) {
            return sparseBooleanArray;
        }
        int b7 = b(i10);
        if (b7 == 0) {
            return null;
        }
        int dataPosition = this.f33868e.dataPosition();
        SparseBooleanArray readSparseBooleanArray = this.f33868e.readSparseBooleanArray();
        this.f33868e.setDataPosition(dataPosition + b7);
        return readSparseBooleanArray;
    }

    public SparseIntArray createSparseIntArray(int i10, SparseIntArray sparseIntArray) {
        if (!this.f33867d.containsKey(Integer.valueOf(i10))) {
            return sparseIntArray;
        }
        int b7 = b(i10);
        if (b7 == 0) {
            return null;
        }
        int dataPosition = this.f33868e.dataPosition();
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        int a2 = a(this.f33868e.readInt());
        for (int i11 = 0; i11 < a2; i11++) {
            sparseIntArray2.append(this.f33868e.readInt(), this.f33868e.readInt());
        }
        this.f33868e.setDataPosition(dataPosition + b7);
        return sparseIntArray2;
    }

    public SparseLongArray createSparseLongArray(int i10, SparseLongArray sparseLongArray) {
        if (!this.f33867d.containsKey(Integer.valueOf(i10))) {
            return sparseLongArray;
        }
        int b7 = b(i10);
        if (b7 == 0) {
            return null;
        }
        int dataPosition = this.f33868e.dataPosition();
        SparseLongArray sparseLongArray2 = new SparseLongArray();
        int a2 = a(this.f33868e.readInt());
        for (int i11 = 0; i11 < a2; i11++) {
            sparseLongArray2.append(this.f33868e.readInt(), this.f33868e.readLong());
        }
        this.f33868e.setDataPosition(dataPosition + b7);
        return sparseLongArray2;
    }

    public String createString(int i10, String str) {
        if (!this.f33867d.containsKey(Integer.valueOf(i10))) {
            return str;
        }
        int b7 = b(i10);
        if (b7 == 0) {
            return null;
        }
        int dataPosition = this.f33868e.dataPosition();
        String readString = this.f33868e.readString();
        this.f33868e.setDataPosition(dataPosition + b7);
        return readString;
    }

    public String[] createStringArray(int i10, String[] strArr) {
        if (!this.f33867d.containsKey(Integer.valueOf(i10))) {
            return strArr;
        }
        int b7 = b(i10);
        if (b7 == 0) {
            return null;
        }
        int dataPosition = this.f33868e.dataPosition();
        String[] createStringArray = this.f33868e.createStringArray();
        this.f33868e.setDataPosition(dataPosition + b7);
        return createStringArray;
    }

    public ArrayList<String> createStringList(int i10, ArrayList<String> arrayList) {
        if (!this.f33867d.containsKey(Integer.valueOf(i10))) {
            return arrayList;
        }
        int b7 = b(i10);
        if (b7 == 0) {
            return null;
        }
        int dataPosition = this.f33868e.dataPosition();
        ArrayList<String> createStringArrayList = this.f33868e.createStringArrayList();
        this.f33868e.setDataPosition(dataPosition + b7);
        return createStringArrayList;
    }

    public SparseArray<String> createStringSparseArray(int i10, SparseArray<String> sparseArray) {
        if (!this.f33867d.containsKey(Integer.valueOf(i10))) {
            return sparseArray;
        }
        int b7 = b(i10);
        if (b7 == 0) {
            return null;
        }
        int dataPosition = this.f33868e.dataPosition();
        SparseArray<String> sparseArray2 = new SparseArray<>();
        int a2 = a(this.f33868e.readInt());
        for (int i11 = 0; i11 < a2; i11++) {
            sparseArray2.append(this.f33868e.readInt(), this.f33868e.readString());
        }
        this.f33868e.setDataPosition(dataPosition + b7);
        return sparseArray2;
    }

    public <T> T[] createTypedArray(int i10, Parcelable.Creator<T> creator, T[] tArr) {
        if (!this.f33867d.containsKey(Integer.valueOf(i10))) {
            return tArr;
        }
        int b7 = b(i10);
        if (b7 == 0) {
            return null;
        }
        int dataPosition = this.f33868e.dataPosition();
        T[] tArr2 = (T[]) this.f33868e.createTypedArray(creator);
        this.f33868e.setDataPosition(dataPosition + b7);
        return tArr2;
    }

    public <T> ArrayList<T> createTypedList(int i10, Parcelable.Creator<T> creator, ArrayList<T> arrayList) {
        if (!this.f33867d.containsKey(Integer.valueOf(i10))) {
            return arrayList;
        }
        int b7 = b(i10);
        if (b7 == 0) {
            return null;
        }
        int dataPosition = this.f33868e.dataPosition();
        ArrayList<T> createTypedArrayList = this.f33868e.createTypedArrayList(creator);
        this.f33868e.setDataPosition(dataPosition + b7);
        return createTypedArrayList;
    }

    public <T> SparseArray<T> createTypedSparseArray(int i10, Parcelable.Creator<T> creator, SparseArray<T> sparseArray) {
        if (!this.f33867d.containsKey(Integer.valueOf(i10))) {
            return sparseArray;
        }
        int b7 = b(i10);
        if (b7 == 0) {
            return null;
        }
        int dataPosition = this.f33868e.dataPosition();
        int a2 = a(this.f33868e.readInt());
        SparseArray<T> sparseArray2 = new SparseArray<>();
        for (int i11 = 0; i11 < a2; i11++) {
            sparseArray2.append(this.f33868e.readInt(), this.f33868e.readInt() != 0 ? creator.createFromParcel(this.f33868e) : null);
        }
        this.f33868e.setDataPosition(dataPosition + b7);
        return sparseArray2;
    }

    public boolean readBoolean(int i10, boolean z5) {
        if (!this.f33867d.containsKey(Integer.valueOf(i10))) {
            return z5;
        }
        b(i10, 4);
        return this.f33868e.readInt() != 0;
    }

    public Boolean readBooleanObject(int i10, Boolean bool) {
        if (!this.f33867d.containsKey(Integer.valueOf(i10))) {
            return bool;
        }
        if (b(i10) == 0) {
            return null;
        }
        a(i10, 4);
        int readInt = this.f33868e.readInt();
        if (readInt == 0) {
            return Boolean.FALSE;
        }
        if (readInt != 1) {
            return null;
        }
        return Boolean.TRUE;
    }

    public Bundle readBundle(int i10, Bundle bundle) {
        if (!this.f33867d.containsKey(Integer.valueOf(i10))) {
            return bundle;
        }
        int b7 = b(i10);
        if (b7 == 0) {
            return null;
        }
        int dataPosition = this.f33868e.dataPosition();
        Bundle readBundle = this.f33868e.readBundle();
        this.f33868e.setDataPosition(dataPosition + b7);
        return readBundle;
    }

    public byte readByte(int i10, byte b7) {
        if (!this.f33867d.containsKey(Integer.valueOf(i10))) {
            return b7;
        }
        b(i10, 4);
        return (byte) this.f33868e.readInt();
    }

    public char readChar(int i10, char c2) {
        if (!this.f33867d.containsKey(Integer.valueOf(i10))) {
            return c2;
        }
        b(i10, 4);
        return (char) this.f33868e.readInt();
    }

    public double readDouble(int i10, double d7) {
        if (!this.f33867d.containsKey(Integer.valueOf(i10))) {
            return d7;
        }
        b(i10, 8);
        return this.f33868e.readDouble();
    }

    public Double readDoubleObject(int i10, Double d7) {
        if (!this.f33867d.containsKey(Integer.valueOf(i10))) {
            return d7;
        }
        int b7 = b(i10);
        if (b7 == 0) {
            return null;
        }
        a(b7, 8);
        return Double.valueOf(this.f33868e.readDouble());
    }

    public float readFloat(int i10, float f6) {
        if (!this.f33867d.containsKey(Integer.valueOf(i10))) {
            return f6;
        }
        b(i10, 4);
        return this.f33868e.readFloat();
    }

    public Float readFloatObject(int i10, Float f6) {
        if (!this.f33867d.containsKey(Integer.valueOf(i10))) {
            return f6;
        }
        if (b(i10) == 0) {
            return null;
        }
        a(i10, 4);
        return Float.valueOf(this.f33868e.readFloat());
    }

    public IBinder readIBinder(int i10, IBinder iBinder) {
        if (!this.f33867d.containsKey(Integer.valueOf(i10))) {
            return iBinder;
        }
        int b7 = b(i10);
        if (b7 == 0) {
            return null;
        }
        int dataPosition = this.f33868e.dataPosition();
        IBinder readStrongBinder = this.f33868e.readStrongBinder();
        this.f33868e.setDataPosition(dataPosition + b7);
        return readStrongBinder;
    }

    public int readInt(int i10, int i11) {
        if (!this.f33867d.containsKey(Integer.valueOf(i10))) {
            return i11;
        }
        b(i10, 4);
        return this.f33868e.readInt();
    }

    public Integer readIntegerObject(int i10, Integer num) {
        if (!this.f33867d.containsKey(Integer.valueOf(i10))) {
            return num;
        }
        int b7 = b(i10);
        if (b7 == 0) {
            return null;
        }
        a(b7, 4);
        return Integer.valueOf(this.f33868e.readInt());
    }

    public void readList(int i10, List list, ClassLoader classLoader) {
        if (this.f33867d.containsKey(Integer.valueOf(i10))) {
            int b7 = b(i10);
            int dataPosition = this.f33868e.dataPosition();
            if (b7 != 0) {
                this.f33868e.readList(list, classLoader);
                this.f33868e.setDataPosition(dataPosition + b7);
            }
        }
    }

    public long readLong(int i10, long j10) {
        if (!this.f33867d.containsKey(Integer.valueOf(i10))) {
            return j10;
        }
        b(i10, 8);
        return this.f33868e.readLong();
    }

    public Long readLongObject(int i10, Long l10) {
        if (!this.f33867d.containsKey(Integer.valueOf(i10))) {
            return l10;
        }
        int b7 = b(i10);
        if (b7 == 0) {
            return null;
        }
        a(b7, 8);
        return Long.valueOf(this.f33868e.readLong());
    }

    public <T extends Parcelable> T readParcelable(int i10, Parcelable.Creator<T> creator, T t9) {
        if (!this.f33867d.containsKey(Integer.valueOf(i10))) {
            return t9;
        }
        int b7 = b(i10);
        if (b7 == 0) {
            return null;
        }
        int dataPosition = this.f33868e.dataPosition();
        T createFromParcel = creator.createFromParcel(this.f33868e);
        this.f33868e.setDataPosition(dataPosition + b7);
        return createFromParcel;
    }

    public short readShort(int i10, short s6) {
        if (!this.f33867d.containsKey(Integer.valueOf(i10))) {
            return s6;
        }
        b(i10, 4);
        return (short) this.f33868e.readInt();
    }

    private void a() {
        int readInt = this.f33868e.readInt();
        int i10 = readInt & 65535;
        int readInt2 = (readInt & (-65536)) != -65536 ? (readInt >> 16) & 65535 : this.f33868e.readInt();
        if (i10 != f33866c) {
            throw new ParseException(C.p("Parse header error, not 65262. Got 0x", Integer.toHexString(i10)), this.f33868e);
        }
        int dataPosition = this.f33868e.dataPosition();
        int i11 = readInt2 + dataPosition;
        if (i11 < dataPosition || i11 > this.f33868e.dataSize()) {
            throw new ParseException(f.g(dataPosition, "invalid size, start=", i11, " end="), this.f33868e);
        }
        while (this.f33868e.dataPosition() < i11) {
            int readInt3 = this.f33868e.readInt();
            int i12 = readInt3 & 65535;
            int readInt4 = (readInt3 & (-65536)) != -65536 ? (readInt3 >> 16) & 65535 : this.f33868e.readInt();
            int dataPosition2 = this.f33868e.dataPosition();
            this.f33867d.put(Integer.valueOf(i12), new Integer[]{Integer.valueOf(dataPosition2), Integer.valueOf(readInt4)});
            this.f33868e.setDataPosition(dataPosition2 + readInt4);
        }
        if (this.f33868e.dataPosition() != i11) {
            throw new ParseException(f.f(i11, "the dataPosition is not"), this.f33868e);
        }
    }

    private int b(int i10, int i11) {
        Integer[] numArr = this.f33867d.get(Integer.valueOf(i10));
        if (numArr != null) {
            this.f33868e.setDataPosition(numArr[0].intValue());
            a(i10, i11);
            return i11;
        }
        throw new ParseException("Field is null:" + numArr, this.f33868e);
    }

    private void a(int i10, int i11) {
        Integer[] numArr = this.f33867d.get(Integer.valueOf(i10));
        if (numArr == null) {
            throw new ParseException("Field is null:" + numArr, this.f33868e);
        }
        int intValue = numArr[1].intValue();
        if (intValue == i11) {
            return;
        }
        throw new ParseException(B.q(f.k(i11, intValue, "the field size is not ", " got ", " (0x"), Integer.toHexString(intValue), ")"), this.f33868e);
    }
}
