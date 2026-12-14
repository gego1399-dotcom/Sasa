package f3;

import C2.P;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import c3.n0;
import com.adjust.sdk.network.ErrorCodes;
import java.util.Map;
import java.util.Objects;
import z2.V;
import z2.W;

/* renamed from: f3.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3269j extends W {

    /* renamed from: G, reason: collision with root package name */
    public static final C3269j f44473G = new C3269j(new C3268i());

    /* renamed from: A, reason: collision with root package name */
    public final boolean f44474A;

    /* renamed from: B, reason: collision with root package name */
    public final boolean f44475B;

    /* renamed from: C, reason: collision with root package name */
    public final boolean f44476C;

    /* renamed from: D, reason: collision with root package name */
    public final boolean f44477D;

    /* renamed from: E, reason: collision with root package name */
    public final SparseArray f44478E;

    /* renamed from: F, reason: collision with root package name */
    public final SparseBooleanArray f44479F;

    /* renamed from: x, reason: collision with root package name */
    public final boolean f44480x;

    /* renamed from: y, reason: collision with root package name */
    public final boolean f44481y;

    /* renamed from: z, reason: collision with root package name */
    public final boolean f44482z;

    static {
        j0.f.q(1000, 1001, 1002, 1003, ErrorCodes.PROTOCOL_EXCEPTION);
        j0.f.q(ErrorCodes.SOCKET_TIMEOUT_EXCEPTION, ErrorCodes.SSL_HANDSHAKE_EXCEPTION, ErrorCodes.IO_EXCEPTION, 1008, 1009);
        j0.f.q(1010, 1011, 1012, 1013, 1014);
        P.L(1015);
        P.L(1016);
        P.L(1017);
        P.L(1018);
    }

    public C3269j(C3268i c3268i) {
        super(c3268i);
        this.f44480x = c3268i.f44470x;
        this.f44481y = c3268i.f44471y;
        this.f44482z = c3268i.f44472z;
        this.f44474A = c3268i.f44464A;
        this.f44475B = c3268i.f44465B;
        this.f44476C = c3268i.f44466C;
        this.f44477D = c3268i.f44467D;
        this.f44478E = c3268i.f44468E;
        this.f44479F = c3268i.f44469F;
    }

    @Override // z2.W
    public final V a() {
        return new C3268i(this);
    }

    @Override // z2.W
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C3269j.class == obj.getClass()) {
            C3269j c3269j = (C3269j) obj;
            if (super.equals(c3269j) && this.f44480x == c3269j.f44480x && this.f44481y == c3269j.f44481y && this.f44482z == c3269j.f44482z && this.f44474A == c3269j.f44474A && this.f44475B == c3269j.f44475B && this.f44476C == c3269j.f44476C && this.f44477D == c3269j.f44477D) {
                SparseBooleanArray sparseBooleanArray = c3269j.f44479F;
                SparseBooleanArray sparseBooleanArray2 = this.f44479F;
                int size = sparseBooleanArray2.size();
                if (sparseBooleanArray.size() == size) {
                    int i10 = 0;
                    while (true) {
                        if (i10 >= size) {
                            SparseArray sparseArray = c3269j.f44478E;
                            SparseArray sparseArray2 = this.f44478E;
                            int size2 = sparseArray2.size();
                            if (sparseArray.size() == size2) {
                                for (int i11 = 0; i11 < size2; i11++) {
                                    int indexOfKey = sparseArray.indexOfKey(sparseArray2.keyAt(i11));
                                    if (indexOfKey >= 0) {
                                        Map map = (Map) sparseArray2.valueAt(i11);
                                        Map map2 = (Map) sparseArray.valueAt(indexOfKey);
                                        if (map2.size() == map.size()) {
                                            for (Map.Entry entry : map.entrySet()) {
                                                n0 n0Var = (n0) entry.getKey();
                                                if (map2.containsKey(n0Var) && Objects.equals(entry.getValue(), map2.get(n0Var))) {
                                                }
                                            }
                                        }
                                    }
                                }
                                return true;
                            }
                        } else {
                            if (sparseBooleanArray.indexOfKey(sparseBooleanArray2.keyAt(i10)) < 0) {
                                break;
                            }
                            i10++;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // z2.W
    public final int hashCode() {
        return (((((((((((((((super.hashCode() + 31) * 31) + (this.f44480x ? 1 : 0)) * 961) + (this.f44481y ? 1 : 0)) * 961) + (this.f44482z ? 1 : 0)) * 28629151) + (this.f44474A ? 1 : 0)) * 31) + (this.f44475B ? 1 : 0)) * 31) + (this.f44476C ? 1 : 0)) * 961) + (this.f44477D ? 1 : 0)) * 31;
    }
}
