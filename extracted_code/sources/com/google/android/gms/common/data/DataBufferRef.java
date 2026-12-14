package com.google.android.gms.common.data;

import android.database.CharArrayBuffer;
import android.net.Uri;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes3.dex */
public abstract class DataBufferRef {

    /* renamed from: a, reason: collision with root package name */
    public int f28946a;
    protected final DataHolder mDataHolder;
    protected int mDataRow;

    public DataBufferRef(DataHolder dataHolder, int i10) {
        DataHolder dataHolder2 = (DataHolder) Preconditions.checkNotNull(dataHolder);
        this.mDataHolder = dataHolder2;
        boolean z5 = false;
        if (i10 >= 0 && i10 < dataHolder2.getCount()) {
            z5 = true;
        }
        Preconditions.checkState(z5);
        this.mDataRow = i10;
        this.f28946a = dataHolder2.getWindowIndex(i10);
    }

    public void copyToBuffer(String str, CharArrayBuffer charArrayBuffer) {
        int i10 = this.mDataRow;
        int i11 = this.f28946a;
        DataHolder dataHolder = this.mDataHolder;
        dataHolder.c0(i10, str);
        dataHolder.f28953d[i11].copyStringToBuffer(i10, dataHolder.f28952c.getInt(str), charArrayBuffer);
    }

    public boolean equals(Object obj) {
        if (obj instanceof DataBufferRef) {
            DataBufferRef dataBufferRef = (DataBufferRef) obj;
            if (Objects.equal(Integer.valueOf(dataBufferRef.mDataRow), Integer.valueOf(this.mDataRow)) && Objects.equal(Integer.valueOf(dataBufferRef.f28946a), Integer.valueOf(this.f28946a)) && dataBufferRef.mDataHolder == this.mDataHolder) {
                return true;
            }
        }
        return false;
    }

    public boolean getBoolean(String str) {
        return this.mDataHolder.getBoolean(str, this.mDataRow, this.f28946a);
    }

    public byte[] getByteArray(String str) {
        return this.mDataHolder.getByteArray(str, this.mDataRow, this.f28946a);
    }

    public int getDataRow() {
        return this.mDataRow;
    }

    public double getDouble(String str) {
        int i10 = this.mDataRow;
        int i11 = this.f28946a;
        DataHolder dataHolder = this.mDataHolder;
        dataHolder.c0(i10, str);
        return dataHolder.f28953d[i11].getDouble(i10, dataHolder.f28952c.getInt(str));
    }

    public float getFloat(String str) {
        int i10 = this.mDataRow;
        int i11 = this.f28946a;
        DataHolder dataHolder = this.mDataHolder;
        dataHolder.c0(i10, str);
        return dataHolder.f28953d[i11].getFloat(i10, dataHolder.f28952c.getInt(str));
    }

    public int getInteger(String str) {
        return this.mDataHolder.getInteger(str, this.mDataRow, this.f28946a);
    }

    public long getLong(String str) {
        return this.mDataHolder.getLong(str, this.mDataRow, this.f28946a);
    }

    public String getString(String str) {
        return this.mDataHolder.getString(str, this.mDataRow, this.f28946a);
    }

    public boolean hasColumn(String str) {
        return this.mDataHolder.hasColumn(str);
    }

    public boolean hasNull(String str) {
        return this.mDataHolder.hasNull(str, this.mDataRow, this.f28946a);
    }

    public int hashCode() {
        return Objects.hashCode(Integer.valueOf(this.mDataRow), Integer.valueOf(this.f28946a), this.mDataHolder);
    }

    public boolean isDataValid() {
        return !this.mDataHolder.isClosed();
    }

    public Uri parseUri(String str) {
        String string = this.mDataHolder.getString(str, this.mDataRow, this.f28946a);
        if (string == null) {
            return null;
        }
        return Uri.parse(string);
    }
}
