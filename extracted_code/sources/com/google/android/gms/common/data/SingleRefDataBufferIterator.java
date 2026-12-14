package com.google.android.gms.common.data;

/* loaded from: classes3.dex */
public class SingleRefDataBufferIterator<T> extends DataBufferIterator<T> {

    /* renamed from: c, reason: collision with root package name */
    public Object f28964c;

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0053, code lost:
    
        if (r3 < r0.mDataHolder.getCount()) goto L18;
     */
    @Override // com.google.android.gms.common.data.DataBufferIterator, java.util.Iterator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object next() {
        /*
            r5 = this;
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L6c
            int r0 = r5.f28945b
            r1 = 1
            int r0 = r0 + r1
            r5.f28945b = r0
            r2 = 0
            if (r0 != 0) goto L41
            com.google.android.gms.common.data.DataBuffer r0 = r5.f28944a
            java.lang.Object r0 = r0.get(r2)
            java.lang.Object r0 = com.google.android.gms.common.internal.Preconditions.checkNotNull(r0)
            r5.f28964c = r0
            boolean r1 = r0 instanceof com.google.android.gms.common.data.DataBufferRef
            if (r1 == 0) goto L20
            goto L69
        L20:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.Class r0 = r0.getClass()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            int r2 = r0.length()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            int r2 = r2 + 44
            r3.<init>(r2)
            java.lang.String r2 = "DataBuffer reference of type "
            java.lang.String r4 = " is not movable"
            java.lang.String r0 = Rh.C.u(r3, r2, r0, r4)
            r1.<init>(r0)
            throw r1
        L41:
            java.lang.Object r0 = r5.f28964c
            java.lang.Object r0 = com.google.android.gms.common.internal.Preconditions.checkNotNull(r0)
            com.google.android.gms.common.data.DataBufferRef r0 = (com.google.android.gms.common.data.DataBufferRef) r0
            int r3 = r5.f28945b
            if (r3 < 0) goto L58
            com.google.android.gms.common.data.DataHolder r4 = r0.mDataHolder
            int r4 = r4.getCount()
            if (r3 >= r4) goto L56
            goto L5c
        L56:
            r1 = r2
            goto L5c
        L58:
            r0.getClass()
            goto L56
        L5c:
            com.google.android.gms.common.internal.Preconditions.checkState(r1)
            r0.mDataRow = r3
            com.google.android.gms.common.data.DataHolder r1 = r0.mDataHolder
            int r1 = r1.getWindowIndex(r3)
            r0.f28946a = r1
        L69:
            java.lang.Object r0 = r5.f28964c
            return r0
        L6c:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            int r1 = r5.f28945b
            java.lang.String r2 = java.lang.String.valueOf(r1)
            int r2 = r2.length()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            int r2 = r2 + 35
            r3.<init>(r2)
            java.lang.String r2 = "Cannot advance the iterator beyond "
            java.lang.String r1 = A.B.j(r1, r2, r3)
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.data.SingleRefDataBufferIterator.next():java.lang.Object");
    }
}
