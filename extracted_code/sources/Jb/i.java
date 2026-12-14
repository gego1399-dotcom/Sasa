package jb;

import A.B;
import android.util.Base64;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final String f49997a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f49998b;

    /* renamed from: c, reason: collision with root package name */
    public final gb.d f49999c;

    public i(String str, byte[] bArr, gb.d dVar) {
        this.f49997a = str;
        this.f49998b = bArr;
        this.f49999c = dVar;
    }

    public static Bd.o a() {
        Bd.o oVar = new Bd.o(20, false);
        oVar.f1975d = gb.d.f45283a;
        return oVar;
    }

    public final i b(gb.d dVar) {
        Bd.o a2 = a();
        a2.S(this.f49997a);
        if (dVar == null) {
            throw new NullPointerException("Null priority");
        }
        a2.f1975d = dVar;
        a2.f1974c = this.f49998b;
        return a2.y();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (this.f49997a.equals(iVar.f49997a)) {
                if (Arrays.equals(this.f49998b, iVar instanceof i ? iVar.f49998b : iVar.f49998b) && this.f49999c.equals(iVar.f49999c)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f49997a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f49998b)) * 1000003) ^ this.f49999c.hashCode();
    }

    public final String toString() {
        byte[] bArr = this.f49998b;
        String encodeToString = bArr == null ? "" : Base64.encodeToString(bArr, 2);
        StringBuilder sb2 = new StringBuilder("TransportContext(");
        sb2.append(this.f49997a);
        sb2.append(", ");
        sb2.append(this.f49999c);
        sb2.append(", ");
        return B.q(sb2, encodeToString, ")");
    }
}
