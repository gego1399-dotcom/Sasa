package z4;

/* loaded from: classes3.dex */
public abstract class k extends j {

    /* renamed from: a, reason: collision with root package name */
    public I1.c[] f59023a;

    /* renamed from: b, reason: collision with root package name */
    public String f59024b;

    /* renamed from: c, reason: collision with root package name */
    public int f59025c;

    public k() {
        this.f59023a = null;
        this.f59025c = 0;
    }

    public I1.c[] getPathData() {
        return this.f59023a;
    }

    public String getPathName() {
        return this.f59024b;
    }

    public void setPathData(I1.c[] cVarArr) {
        I1.c[] cVarArr2 = this.f59023a;
        boolean z5 = false;
        if (cVarArr2 != null && cVarArr != null && cVarArr2.length == cVarArr.length) {
            int i10 = 0;
            while (true) {
                if (i10 >= cVarArr2.length) {
                    z5 = true;
                    break;
                }
                I1.c cVar = cVarArr2[i10];
                char c2 = cVar.f6921a;
                I1.c cVar2 = cVarArr[i10];
                if (c2 != cVar2.f6921a || cVar.f6922b.length != cVar2.f6922b.length) {
                    break;
                } else {
                    i10++;
                }
            }
        }
        if (!z5) {
            this.f59023a = kotlin.jvm.internal.j.v(cVarArr);
            return;
        }
        I1.c[] cVarArr3 = this.f59023a;
        for (int i11 = 0; i11 < cVarArr.length; i11++) {
            cVarArr3[i11].f6921a = cVarArr[i11].f6921a;
            int i12 = 0;
            while (true) {
                float[] fArr = cVarArr[i11].f6922b;
                if (i12 < fArr.length) {
                    cVarArr3[i11].f6922b[i12] = fArr[i12];
                    i12++;
                }
            }
        }
    }

    public k(k kVar) {
        this.f59023a = null;
        this.f59025c = 0;
        this.f59024b = kVar.f59024b;
        this.f59023a = kotlin.jvm.internal.j.v(kVar.f59023a);
    }
}
