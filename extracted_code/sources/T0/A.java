package T0;

import R1.C0747b;
import android.os.Bundle;

/* loaded from: classes3.dex */
public final class A extends P2.u {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f15167c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0747b f15168d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ A(C0747b c0747b, int i10) {
        super(7, (byte) 0);
        this.f15167c = i10;
        this.f15168d = c0747b;
    }

    @Override // P2.u
    public void N(int i10, S1.f fVar, String str, Bundle bundle) {
        switch (this.f15167c) {
            case 0:
                ((E) this.f15168d).k(i10, fVar, str, bundle);
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x013e, code lost:
    
        if (a1.C1117q.j(4, r5).isEmpty() != false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:582:0x0809, code lost:
    
        if (r6 == false) goto L362;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0cff  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x065f  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x06bb  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x06dd  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x06f1  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0781  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0810  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x082c  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0838  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x084d  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x085a  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x087b  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x08df  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0904  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x0982  */
    /* JADX WARN: Removed duplicated region for block: B:552:0x0d0c  */
    /* JADX WARN: Removed duplicated region for block: B:554:0x0913  */
    /* JADX WARN: Type inference failed for: r3v48, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v49, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v50, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v51, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v55, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v56, types: [java.util.ArrayList] */
    @Override // P2.u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final S1.f Q(int r51) {
        /*
            Method dump skipped, instructions count: 3382
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: T0.A.Q(int):S1.f");
    }

    @Override // P2.u
    public final S1.f R(int i10) {
        switch (this.f15167c) {
            case 0:
                E e10 = (E) this.f15168d;
                if (i10 != 1) {
                    if (i10 == 2) {
                        return Q(e10.n);
                    }
                    throw new IllegalArgumentException(j0.f.f(i10, "Unknown focus type: "));
                }
                int i11 = e10.f15235o;
                if (i11 == Integer.MIN_VALUE) {
                    return null;
                }
                return Q(i11);
            default:
                Z1.a aVar = (Z1.a) this.f15168d;
                int i12 = i10 == 2 ? aVar.f19086k : aVar.f19087l;
                if (i12 == Integer.MIN_VALUE) {
                    return null;
                }
                return Q(i12);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x0323, code lost:
    
        if (((java.lang.Boolean) r1.invoke(java.lang.Float.valueOf(r3), java.lang.Float.valueOf(r4))).booleanValue() == true) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x0204, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:412:0x06bb, code lost:
    
        if (r0 != 16) goto L420;
     */
    /* JADX WARN: Removed duplicated region for block: B:154:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x03e1  */
    @Override // P2.u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean V(int r27, int r28, android.os.Bundle r29) {
        /*
            Method dump skipped, instructions count: 2190
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: T0.A.V(int, int, android.os.Bundle):boolean");
    }
}
