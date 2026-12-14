package g3;

import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class u {

    /* renamed from: g, reason: collision with root package name */
    public static final O1.b f45198g = new O1.b(6);

    /* renamed from: h, reason: collision with root package name */
    public static final O1.b f45199h = new O1.b(7);

    /* renamed from: d, reason: collision with root package name */
    public int f45203d;

    /* renamed from: e, reason: collision with root package name */
    public int f45204e;

    /* renamed from: f, reason: collision with root package name */
    public int f45205f;

    /* renamed from: b, reason: collision with root package name */
    public final t[] f45201b = new t[5];

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f45200a = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public int f45202c = -1;

    public final void a(float f6, int i10) {
        t tVar;
        int i11 = this.f45202c;
        ArrayList arrayList = this.f45200a;
        if (i11 != 1) {
            Collections.sort(arrayList, f45198g);
            this.f45202c = 1;
        }
        int i12 = this.f45205f;
        t[] tVarArr = this.f45201b;
        if (i12 > 0) {
            int i13 = i12 - 1;
            this.f45205f = i13;
            tVar = tVarArr[i13];
        } else {
            tVar = new t();
        }
        int i14 = this.f45203d;
        this.f45203d = i14 + 1;
        tVar.f45195a = i14;
        tVar.f45196b = i10;
        tVar.f45197c = f6;
        arrayList.add(tVar);
        this.f45204e += i10;
        while (true) {
            int i15 = this.f45204e;
            if (i15 <= 2000) {
                return;
            }
            int i16 = i15 - 2000;
            t tVar2 = (t) arrayList.get(0);
            int i17 = tVar2.f45196b;
            if (i17 <= i16) {
                this.f45204e -= i17;
                arrayList.remove(0);
                int i18 = this.f45205f;
                if (i18 < 5) {
                    this.f45205f = i18 + 1;
                    tVarArr[i18] = tVar2;
                }
            } else {
                tVar2.f45196b = i17 - i16;
                this.f45204e -= i16;
            }
        }
    }

    public final float b() {
        int i10 = this.f45202c;
        ArrayList arrayList = this.f45200a;
        if (i10 != 0) {
            Collections.sort(arrayList, f45199h);
            this.f45202c = 0;
        }
        float f6 = 0.5f * this.f45204e;
        int i11 = 0;
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            t tVar = (t) arrayList.get(i12);
            i11 += tVar.f45196b;
            if (i11 >= f6) {
                return tVar.f45197c;
            }
        }
        if (arrayList.isEmpty()) {
            return Float.NaN;
        }
        return ((t) j0.f.d(1, arrayList)).f45197c;
    }
}
