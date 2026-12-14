package wk;

import Ak.r;
import i0.J;

/* renamed from: wk.c, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C5124c extends J {

    /* renamed from: d, reason: collision with root package name */
    public final r[] f57089d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C5124c(int r5, Ak.r[] r6) {
        /*
            r4 = this;
            if (r6 == 0) goto L35
            int r0 = r6.length
            r1 = 1
            int r0 = r0 - r1
            if (r0 != 0) goto L8
            goto L12
        L8:
            r2 = 31
        La:
            if (r2 < 0) goto L1d
            int r3 = r1 << r2
            r3 = r3 & r0
            if (r3 == 0) goto L1a
            int r1 = r1 + r2
        L12:
            r0 = 1
            r2 = 0
            r4.<init>(r5, r1, r0, r2)
            r4.f57089d = r6
            return
        L1a:
            int r2 = r2 + (-1)
            goto La
        L1d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Empty enum: "
            r0.<init>(r1)
            java.lang.Class r6 = r6.getClass()
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            r5.<init>(r6)
            throw r5
        L35:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "Argument for @NotNull parameter 'enumEntries' of kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$EnumLiteFlagField.bitWidth must not be null"
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: wk.C5124c.<init>(int, Ak.r[]):void");
    }

    public final Object e(int i10) {
        int i11 = (1 << this.f46521c) - 1;
        int i12 = this.f46520b;
        int i13 = (i10 & (i11 << i12)) >> i12;
        for (r rVar : this.f57089d) {
            if (rVar.getNumber() == i13) {
                return rVar;
            }
        }
        return null;
    }
}
