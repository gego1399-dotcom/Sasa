package androidx.preference;

import android.content.res.TypedArray;

/* loaded from: classes3.dex */
public class EditTextPreference extends DialogPreference {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public EditTextPreference(android.content.Context r4, android.util.AttributeSet r5) {
        /*
            r3 = this;
            r0 = 2130969058(0x7f0401e2, float:1.7546787E38)
            r1 = 16842898(0x1010092, float:2.3693967E-38)
            int r0 = H1.b.c(r4, r0, r1)
            r3.<init>(r4, r5, r0)
            int[] r1 = a4.AbstractC1124b.f19800c
            r2 = 0
            android.content.res.TypedArray r4 = r4.obtainStyledAttributes(r5, r1, r0, r2)
            boolean r5 = r4.getBoolean(r2, r2)
            boolean r5 = r4.getBoolean(r2, r5)
            if (r5 == 0) goto L2e
            a4.a r5 = a4.C1123a.f19795b
            if (r5 != 0) goto L2a
            a4.a r5 = new a4.a
            r0 = 0
            r5.<init>(r0)
            a4.C1123a.f19795b = r5
        L2a:
            a4.a r5 = a4.C1123a.f19795b
            r3.f21908g = r5
        L2e:
            r4.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.preference.EditTextPreference.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    @Override // androidx.preference.Preference
    public final Object c(TypedArray typedArray, int i10) {
        return typedArray.getString(i10);
    }
}
