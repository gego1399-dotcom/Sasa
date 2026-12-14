package pl;

import A.B;
import Rh.C;
import java.io.EOFException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: pl.k, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC4611k {

    /* renamed from: a, reason: collision with root package name */
    public static final char[] f54061a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static final void a(long j10, long j11, long j12) {
        if (j11 >= 0 && j12 <= j10) {
            if (j11 > j12) {
                throw new IllegalArgumentException(C.r(j0.f.n("startIndex (", j11, ") > endIndex ("), j12, ')'));
            }
            return;
        }
        StringBuilder n = j0.f.n("startIndex (", j11, ") and endIndex (");
        n.append(j12);
        n.append(") are not within the range [0..size(");
        n.append(j10);
        n.append("))");
        throw new IndexOutOfBoundsException(n.toString());
    }

    public static final int b(C4607g c4607g, byte b7, int i10, int i11) {
        if (i10 < 0 || i10 >= c4607g.b()) {
            throw new IllegalArgumentException(String.valueOf(i10).toString());
        }
        if (i10 > i11 || i11 > c4607g.b()) {
            throw new IllegalArgumentException(String.valueOf(i11).toString());
        }
        int i12 = c4607g.f54048b;
        byte[] bArr = c4607g.f54047a;
        while (i10 < i11) {
            if (bArr[i12 + i10] == b7) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public static final boolean c(C4607g c4607g) {
        Intrinsics.d(c4607g, "<this>");
        return c4607g.b() == 0;
    }

    public static final byte[] d(InterfaceC4609i interfaceC4609i, int i10) {
        Intrinsics.d(interfaceC4609i, "<this>");
        long j10 = i10;
        if (j10 >= 0) {
            return e(interfaceC4609i, i10);
        }
        throw new IllegalArgumentException(B.l("byteCount (", j10, ") < 0").toString());
    }

    public static final byte[] e(InterfaceC4609i interfaceC4609i, int i10) {
        if (i10 == -1) {
            for (long j10 = 2147483647L; interfaceC4609i.y().f54034c < 2147483647L && interfaceC4609i.request(j10); j10 *= 2) {
            }
            if (interfaceC4609i.y().f54034c >= 2147483647L) {
                throw new IllegalStateException(("Can't create an array of size " + interfaceC4609i.y().f54034c).toString());
            }
            i10 = (int) interfaceC4609i.y().f54034c;
        } else {
            interfaceC4609i.n(i10);
        }
        byte[] bArr = new byte[i10];
        C4601a y6 = interfaceC4609i.y();
        Intrinsics.d(y6, "<this>");
        long j11 = i10;
        int i11 = 0;
        a(j11, 0, j11);
        while (i11 < i10) {
            int a2 = y6.a(i11, i10, bArr);
            if (a2 == -1) {
                throw new EOFException(j0.f.e(i10, a2, "Source exhausted before reading ", " bytes. Only ", " bytes were read."));
            }
            i11 += a2;
        }
        return bArr;
    }
}
