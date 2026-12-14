package com.incognia.internal;

/* loaded from: classes4.dex */
public abstract class sq {
    /* JADX WARN: Removed duplicated region for block: B:10:0x0047 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String b(android.graphics.drawable.Drawable r4) {
        /*
            boolean r0 = r4 instanceof android.graphics.drawable.BitmapDrawable
            r1 = 0
            r2 = 0
            if (r0 == 0) goto L19
            android.graphics.drawable.BitmapDrawable r4 = (android.graphics.drawable.BitmapDrawable) r4
            android.graphics.Bitmap r0 = r4.getBitmap()
            if (r0 == 0) goto L19
            android.graphics.Bitmap r4 = r4.getBitmap()
            r0 = 50
            android.graphics.Bitmap r4 = android.graphics.Bitmap.createScaledBitmap(r4, r0, r0, r1)
            goto L1a
        L19:
            r4 = r2
        L1a:
            if (r4 == 0) goto L47
            int r0 = r4.getRowBytes()
            int r2 = r4.getHeight()
            int r2 = r2 * r0
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.allocate(r2)
            r4.copyPixelsToBuffer(r0)
            byte[] r4 = r0.array()
            com.incognia.internal.t9 r0 = new com.incognia.internal.t9
            r0.<init>()
            r0.b(r4)
            byte[] r4 = r0.b()
            com.incognia.internal.Cv r0 = com.incognia.internal.Cv.f35284b
            java.lang.String r2 = ""
            r3 = 30
            java.lang.String r4 = kotlin.collections.ArraysKt.R(r4, r2, r1, r0, r3)
            return r4
        L47:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.incognia.internal.sq.b(android.graphics.drawable.Drawable):java.lang.String");
    }
}
