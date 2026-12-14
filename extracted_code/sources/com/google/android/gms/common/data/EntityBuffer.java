package com.google.android.gms.common.data;

import Rh.C;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public abstract class EntityBuffer<T> extends AbstractDataBuffer<T> {

    /* renamed from: a, reason: collision with root package name */
    public boolean f28962a;

    /* renamed from: b, reason: collision with root package name */
    public ArrayList f28963b;

    public EntityBuffer(DataHolder dataHolder) {
        super(dataHolder);
        this.f28962a = false;
    }

    public final void R() {
        synchronized (this) {
            try {
                if (!this.f28962a) {
                    int count = ((DataHolder) Preconditions.checkNotNull(this.mDataHolder)).getCount();
                    ArrayList arrayList = new ArrayList();
                    this.f28963b = arrayList;
                    if (count > 0) {
                        arrayList.add(0);
                        String primaryDataMarkerColumn = getPrimaryDataMarkerColumn();
                        String string = this.mDataHolder.getString(primaryDataMarkerColumn, 0, this.mDataHolder.getWindowIndex(0));
                        for (int i10 = 1; i10 < count; i10++) {
                            int windowIndex = this.mDataHolder.getWindowIndex(i10);
                            String string2 = this.mDataHolder.getString(primaryDataMarkerColumn, i10, windowIndex);
                            if (string2 == null) {
                                StringBuilder sb2 = new StringBuilder(String.valueOf(primaryDataMarkerColumn).length() + 42 + String.valueOf(i10).length() + 14 + String.valueOf(windowIndex).length());
                                sb2.append("Missing value for markerColumn: ");
                                sb2.append(primaryDataMarkerColumn);
                                sb2.append(", at row: ");
                                sb2.append(i10);
                                sb2.append(", for window: ");
                                sb2.append(windowIndex);
                                throw new NullPointerException(sb2.toString());
                            }
                            if (!string2.equals(string)) {
                                this.f28963b.add(Integer.valueOf(i10));
                                string = string2;
                            }
                        }
                    }
                    this.f28962a = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final int f(int i10) {
        if (i10 < 0 || i10 >= this.f28963b.size()) {
            throw new IllegalArgumentException(C.t(new StringBuilder(String.valueOf(i10).length() + 42), "Position ", i10, " is out of bounds for this buffer"));
        }
        return ((Integer) this.f28963b.get(i10)).intValue();
    }

    @Override // com.google.android.gms.common.data.DataBuffer
    public final T get(int i10) {
        int intValue;
        int intValue2;
        R();
        int f6 = f(i10);
        int i11 = 0;
        if (i10 >= 0 && i10 != this.f28963b.size()) {
            if (i10 == this.f28963b.size() - 1) {
                intValue = ((DataHolder) Preconditions.checkNotNull(this.mDataHolder)).getCount();
                intValue2 = ((Integer) this.f28963b.get(i10)).intValue();
            } else {
                intValue = ((Integer) this.f28963b.get(i10 + 1)).intValue();
                intValue2 = ((Integer) this.f28963b.get(i10)).intValue();
            }
            int i12 = intValue - intValue2;
            if (i12 == 1) {
                int f10 = f(i10);
                int windowIndex = ((DataHolder) Preconditions.checkNotNull(this.mDataHolder)).getWindowIndex(f10);
                String childDataMarkerColumn = getChildDataMarkerColumn();
                if (childDataMarkerColumn == null || this.mDataHolder.getString(childDataMarkerColumn, f10, windowIndex) != null) {
                    i11 = 1;
                }
            } else {
                i11 = i12;
            }
        }
        return getEntry(f6, i11);
    }

    public String getChildDataMarkerColumn() {
        return null;
    }

    @Override // com.google.android.gms.common.data.AbstractDataBuffer, com.google.android.gms.common.data.DataBuffer
    public int getCount() {
        R();
        return this.f28963b.size();
    }

    public abstract T getEntry(int i10, int i11);

    public abstract String getPrimaryDataMarkerColumn();
}
