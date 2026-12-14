package Ig;

import Vl.AbstractC1011b;
import Vl.C1019j;
import Vl.C1022m;
import java.io.IOException;

/* loaded from: classes4.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public final String[] f8057a;

    /* renamed from: b, reason: collision with root package name */
    public final Vl.z f8058b;

    public w(String[] strArr, Vl.z zVar) {
        this.f8057a = strArr;
        this.f8058b = zVar;
    }

    public static w a(String... strArr) {
        try {
            C1022m[] c1022mArr = new C1022m[strArr.length];
            C1019j c1019j = new C1019j();
            for (int i10 = 0; i10 < strArr.length; i10++) {
                A.T(c1019j, strArr[i10]);
                c1019j.readByte();
                c1022mArr[i10] = c1019j.X0(c1019j.f17162b);
            }
            return new w((String[]) strArr.clone(), AbstractC1011b.g(c1022mArr));
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }
}
