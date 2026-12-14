package I3;

import Ak.K;
import P4.y;
import Rd.C0816n0;
import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.identity.F;
import com.google.android.gms.internal.identity.zzem;
import i1.q;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import tc.C4874j;
import uk.P;
import uk.Q;
import uk.X;

/* loaded from: classes3.dex */
public final class k implements H3.e, q, RemoteCall {

    /* renamed from: a, reason: collision with root package name */
    public List f7471a;

    public /* synthetic */ k(List list) {
        this.f7471a = list;
    }

    public C0816n0 a() {
        List list = this.f7471a;
        if (list != null) {
            return new C0816n0(list);
        }
        throw new IllegalStateException("Missing required properties: rolloutAssignments");
    }

    @Override // com.google.android.gms.common.api.internal.RemoteCall
    public void accept(Object obj, Object obj2) {
        List list = this.f7471a;
        Preconditions.checkNotNull(list, "geofence can't be null.");
        Preconditions.checkArgument(!list.isEmpty(), "Geofences must contains at least one id.");
        ((F) obj).h(new zzem(list, null, ""), (C4874j) obj2);
    }

    public Q b(int i10) {
        return (Q) this.f7471a.get(i10);
    }

    @Override // H3.e
    public int c(long j10) {
        return j10 < 0 ? 0 : -1;
    }

    public void d(List list) {
        if (list == null) {
            throw new NullPointerException("Null rolloutAssignments");
        }
        this.f7471a = list;
    }

    @Override // H3.e
    public List f(long j10) {
        return j10 >= 0 ? this.f7471a : Collections.EMPTY_LIST;
    }

    @Override // H3.e
    public long i(int i10) {
        y.k(i10 == 0);
        return 0L;
    }

    @Override // H3.e
    public int n() {
        return 1;
    }

    @Override // i1.q
    public int o(int i10) {
        List list = this.f7471a;
        int i11 = 0;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((Number) it.next()).intValue() < i10 && (i11 = i11 + 1) < 0) {
                    CollectionsKt.B0();
                    throw null;
                }
            }
        }
        return i10 - i11;
    }

    @Override // i1.q
    public int r(int i10) {
        List list = this.f7471a;
        int i11 = 0;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((Number) it.next()).intValue() < i10 && (i11 = i11 + 1) < 0) {
                    CollectionsKt.B0();
                    throw null;
                }
            }
        }
        return i10 + i11;
    }

    public k(X typeTable) {
        int collectionSizeOrDefault;
        Intrinsics.d(typeTable, "typeTable");
        List list = typeTable.f56147c;
        if ((typeTable.f56146b & 1) == 1) {
            int i10 = typeTable.f56148d;
            Intrinsics.c(list, "typeTable.typeList");
            List list2 = list;
            collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10);
            ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
            int i11 = 0;
            for (Object obj : list2) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Q q5 = (Q) obj;
                if (i11 >= i10) {
                    q5.getClass();
                    P p10 = Q.p(q5);
                    p10.f56068d |= 2;
                    p10.f56070f = true;
                    q5 = p10.e();
                    if (!q5.isInitialized()) {
                        throw new K();
                    }
                }
                arrayList.add(q5);
                i11 = i12;
            }
            list = arrayList;
        }
        Intrinsics.c(list, "run {\n        val origin… else originalTypes\n    }");
        this.f7471a = list;
    }

    public k() {
    }
}
