package com.google.android.gms.common.data;

import V3.C0984n;
import android.content.ContentValues;
import android.database.CursorIndexOutOfBoundsException;
import android.database.CursorWindow;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.common.internal.Asserts;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import za.f;

/* loaded from: classes3.dex */
public final class DataHolder extends AbstractSafeParcelable implements Closeable {
    public static final Parcelable.Creator<DataHolder> CREATOR = new C0984n(15);

    /* renamed from: k, reason: collision with root package name */
    public static final a f28949k = new a(new String[0]);

    /* renamed from: a, reason: collision with root package name */
    public final int f28950a;

    /* renamed from: b, reason: collision with root package name */
    public final String[] f28951b;

    /* renamed from: c, reason: collision with root package name */
    public Bundle f28952c;

    /* renamed from: d, reason: collision with root package name */
    public final CursorWindow[] f28953d;

    /* renamed from: e, reason: collision with root package name */
    public final int f28954e;

    /* renamed from: f, reason: collision with root package name */
    public final Bundle f28955f;

    /* renamed from: g, reason: collision with root package name */
    public int[] f28956g;

    /* renamed from: h, reason: collision with root package name */
    public int f28957h;

    /* renamed from: i, reason: collision with root package name */
    public int f28958i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f28959j;

    public DataHolder(Builder builder, int i10) {
        this(builder.f28960a, R(builder), i10, null);
    }

    public static CursorWindow[] R(Builder builder) {
        String[] strArr = builder.f28960a;
        if (strArr.length == 0) {
            return new CursorWindow[0];
        }
        ArrayList arrayList = builder.f28961b;
        int size = arrayList.size();
        CursorWindow cursorWindow = new CursorWindow(false);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(cursorWindow);
        cursorWindow.setNumColumns(strArr.length);
        int i10 = 0;
        boolean z5 = false;
        while (i10 < size) {
            try {
                if (!cursorWindow.allocRow()) {
                    new StringBuilder(String.valueOf(i10).length() + 61);
                    cursorWindow = new CursorWindow(false);
                    cursorWindow.setStartPosition(i10);
                    cursorWindow.setNumColumns(strArr.length);
                    arrayList2.add(cursorWindow);
                    if (!cursorWindow.allocRow()) {
                        Log.e("DataHolder", "Unable to allocate row to hold data.");
                        arrayList2.remove(cursorWindow);
                        return (CursorWindow[]) arrayList2.toArray(new CursorWindow[arrayList2.size()]);
                    }
                }
                Map map = (Map) arrayList.get(i10);
                int i11 = 0;
                boolean z6 = true;
                while (true) {
                    if (i11 < strArr.length) {
                        if (!z6) {
                            break;
                        }
                        String str = strArr[i11];
                        Object obj = map.get(str);
                        if (obj == null) {
                            z6 = cursorWindow.putNull(i10, i11);
                        } else if (obj instanceof String) {
                            z6 = cursorWindow.putString((String) obj, i10, i11);
                        } else if (obj instanceof Long) {
                            z6 = cursorWindow.putLong(((Long) obj).longValue(), i10, i11);
                        } else if (obj instanceof Integer) {
                            z6 = cursorWindow.putLong(((Integer) obj).intValue(), i10, i11);
                        } else if (obj instanceof Boolean) {
                            z6 = cursorWindow.putLong(true != ((Boolean) obj).booleanValue() ? 0L : 1L, i10, i11);
                        } else if (obj instanceof byte[]) {
                            z6 = cursorWindow.putBlob((byte[]) obj, i10, i11);
                        } else if (obj instanceof Double) {
                            z6 = cursorWindow.putDouble(((Double) obj).doubleValue(), i10, i11);
                        } else {
                            if (!(obj instanceof Float)) {
                                String obj2 = obj.toString();
                                StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 32 + obj2.length());
                                sb2.append("Unsupported object for column ");
                                sb2.append(str);
                                sb2.append(": ");
                                sb2.append(obj2);
                                throw new IllegalArgumentException(sb2.toString());
                            }
                            z6 = cursorWindow.putDouble(((Float) obj).floatValue(), i10, i11);
                        }
                        i11++;
                    } else if (z6) {
                        z5 = false;
                    }
                }
                if (z5) {
                    throw new b("Could not add the value to a new CursorWindow. The size of value may be larger than what a CursorWindow can handle.");
                }
                new StringBuilder(String.valueOf(i10).length() + 63);
                cursorWindow.freeLastRow();
                cursorWindow = new CursorWindow(false);
                cursorWindow.setStartPosition(i10);
                cursorWindow.setNumColumns(strArr.length);
                arrayList2.add(cursorWindow);
                i10--;
                z5 = true;
                i10++;
            } catch (RuntimeException e10) {
                int size2 = arrayList2.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    ((CursorWindow) arrayList2.get(i12)).close();
                }
                throw e10;
            }
        }
        return (CursorWindow[]) arrayList2.toArray(new CursorWindow[arrayList2.size()]);
    }

    public static Builder builder(String[] strArr) {
        return new Builder(strArr);
    }

    public static DataHolder empty(int i10) {
        return new DataHolder(f28949k, i10);
    }

    public void acquireReference() {
        synchronized (this) {
            try {
                int i10 = this.f28958i;
                if (i10 <= 0) {
                    throw new IllegalStateException("Attempt to acquire reference to an already-closed DataHolder");
                }
                this.f28958i = i10 + 1;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void c0(int i10, String str) {
        Bundle bundle = this.f28952c;
        if (bundle == null || !bundle.containsKey(str)) {
            throw new IllegalArgumentException("No such column: ".concat(String.valueOf(str)));
        }
        if (isClosed()) {
            throw new IllegalArgumentException("Buffer is closed.");
        }
        if (i10 < 0 || i10 >= this.f28957h) {
            throw new CursorIndexOutOfBoundsException(i10, this.f28957h);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        releaseReference();
    }

    public DataHolder copy() {
        DataHolder dataHolder;
        synchronized (this) {
            if (isClosed()) {
                throw new IllegalStateException("Cannot copy a closed DataHolder");
            }
            CursorWindow[] cursorWindowArr = this.f28953d;
            CursorWindow[] cursorWindowArr2 = (CursorWindow[]) Arrays.copyOf(cursorWindowArr, cursorWindowArr.length);
            for (int i10 = 0; i10 < cursorWindowArr2.length; i10++) {
                try {
                    cursorWindowArr2[i10].acquireReference();
                } catch (RuntimeException e10) {
                    for (int i11 = 0; i11 < i10; i11++) {
                        cursorWindowArr2[i11].releaseReference();
                    }
                    if (e10 instanceof IllegalStateException) {
                        throw new IllegalStateException("Closed CursorWindow encountered during DataHolder copy", e10);
                    }
                    throw e10;
                }
            }
            dataHolder = new DataHolder(this.f28951b, cursorWindowArr2, this.f28954e, this.f28955f);
        }
        return dataHolder;
    }

    public final void f() {
        this.f28952c = new Bundle();
        int i10 = 0;
        while (true) {
            String[] strArr = this.f28951b;
            if (i10 >= strArr.length) {
                break;
            }
            this.f28952c.putInt(strArr[i10], i10);
            i10++;
        }
        CursorWindow[] cursorWindowArr = this.f28953d;
        this.f28956g = new int[cursorWindowArr.length];
        int i11 = 0;
        for (int i12 = 0; i12 < cursorWindowArr.length; i12++) {
            this.f28956g[i12] = i11;
            i11 += cursorWindowArr[i12].getNumRows() - (i11 - cursorWindowArr[i12].getStartPosition());
        }
        this.f28957h = i11;
    }

    public final void finalize() {
        try {
            if (this.f28959j && this.f28953d.length > 0 && !isClosed()) {
                synchronized (this) {
                    try {
                        if (this.f28958i > 1) {
                            this.f28958i = 1;
                        }
                        releaseReference();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                String obj = toString();
                StringBuilder sb2 = new StringBuilder(String.valueOf(obj).length() + 178);
                sb2.append("Internal data leak within a DataBuffer object detected!  Be sure to explicitly call release() on all DataBuffer extending objects when you are done with them. (internal object: ");
                sb2.append(obj);
                sb2.append(")");
                Log.e("DataBuffer", sb2.toString());
            }
        } finally {
            super.finalize();
        }
    }

    public boolean getBoolean(String str, int i10, int i11) {
        c0(i10, str);
        return this.f28953d[i11].getLong(i10, this.f28952c.getInt(str)) == 1;
    }

    public byte[] getByteArray(String str, int i10, int i11) {
        c0(i10, str);
        return this.f28953d[i11].getBlob(i10, this.f28952c.getInt(str));
    }

    public int getCount() {
        return this.f28957h;
    }

    public int getInteger(String str, int i10, int i11) {
        c0(i10, str);
        return this.f28953d[i11].getInt(i10, this.f28952c.getInt(str));
    }

    public long getLong(String str, int i10, int i11) {
        c0(i10, str);
        return this.f28953d[i11].getLong(i10, this.f28952c.getInt(str));
    }

    public Bundle getMetadata() {
        return this.f28955f;
    }

    public int getStatusCode() {
        return this.f28954e;
    }

    public String getString(String str, int i10, int i11) {
        c0(i10, str);
        return this.f28953d[i11].getString(i10, this.f28952c.getInt(str));
    }

    public int getWindowIndex(int i10) {
        int length;
        int i11 = 0;
        Preconditions.checkState(i10 >= 0 && i10 < this.f28957h);
        while (true) {
            int[] iArr = this.f28956g;
            length = iArr.length;
            if (i11 >= length) {
                break;
            }
            if (i10 < iArr[i11]) {
                i11--;
                break;
            }
            i11++;
        }
        return i11 == length ? i11 - 1 : i11;
    }

    public boolean hasColumn(String str) {
        return this.f28952c.containsKey(str);
    }

    public boolean hasNull(String str, int i10, int i11) {
        c0(i10, str);
        return this.f28953d[i11].isNull(i10, this.f28952c.getInt(str));
    }

    public boolean isClosed() {
        boolean z5;
        synchronized (this) {
            z5 = this.f28958i <= 0;
        }
        return z5;
    }

    public void releaseReference() {
        synchronized (this) {
            try {
                int i10 = this.f28958i - 1;
                this.f28958i = i10;
                if (i10 == 0) {
                    for (CursorWindow cursorWindow : this.f28953d) {
                        cursorWindow.releaseReference();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.Q0(parcel, 1, this.f28951b, false);
        f.S0(parcel, 2, this.f28953d, i10);
        int statusCode = getStatusCode();
        f.U0(parcel, 3, 4);
        parcel.writeInt(statusCode);
        f.F0(parcel, 4, getMetadata(), false);
        f.U0(parcel, 1000, 4);
        parcel.writeInt(this.f28950a);
        f.W0(V0, parcel);
        if ((i10 & 1) != 0) {
            releaseReference();
        }
    }

    public static class Builder {

        /* renamed from: a, reason: collision with root package name */
        public final String[] f28960a;

        /* renamed from: b, reason: collision with root package name */
        public final ArrayList f28961b = new ArrayList();

        public /* synthetic */ Builder(String[] strArr) {
            this.f28960a = (String[]) Preconditions.checkNotNull(strArr);
            new HashMap();
        }

        public Builder a(HashMap hashMap) {
            Asserts.checkNotNull(hashMap);
            this.f28961b.add(hashMap);
            return this;
        }

        public DataHolder build(int i10) {
            return new DataHolder(this, i10);
        }

        public Builder withRow(ContentValues contentValues) {
            Asserts.checkNotNull(contentValues);
            HashMap hashMap = new HashMap(contentValues.size());
            for (Map.Entry<String, Object> entry : contentValues.valueSet()) {
                hashMap.put(entry.getKey(), entry.getValue());
            }
            return a(hashMap);
        }

        public DataHolder build(int i10, Bundle bundle) {
            return new DataHolder(this.f28960a, DataHolder.R(this), i10, bundle);
        }
    }

    public DataHolder(int i10, String[] strArr, CursorWindow[] cursorWindowArr, int i11, Bundle bundle) {
        this.f28958i = 1;
        this.f28959j = true;
        this.f28950a = i10;
        this.f28951b = strArr;
        this.f28953d = cursorWindowArr;
        this.f28954e = i11;
        this.f28955f = bundle;
    }

    public DataHolder(String[] strArr, CursorWindow[] cursorWindowArr, int i10, Bundle bundle) {
        this.f28958i = 1;
        this.f28959j = true;
        this.f28950a = 1;
        this.f28951b = (String[]) Preconditions.checkNotNull(strArr);
        this.f28953d = (CursorWindow[]) Preconditions.checkNotNull(cursorWindowArr);
        this.f28954e = i10;
        this.f28955f = bundle;
        f();
    }
}
