package Ll;

import Gl.D;
import Gl.I;
import Gl.u;
import Gl.v;
import Kl.j;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class f implements u {

    /* renamed from: a, reason: collision with root package name */
    public final j f9899a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f9900b;

    /* renamed from: c, reason: collision with root package name */
    public final int f9901c;

    /* renamed from: d, reason: collision with root package name */
    public final Kl.e f9902d;

    /* renamed from: e, reason: collision with root package name */
    public final D f9903e;

    /* renamed from: f, reason: collision with root package name */
    public final int f9904f;

    /* renamed from: g, reason: collision with root package name */
    public final int f9905g;

    /* renamed from: h, reason: collision with root package name */
    public final int f9906h;

    /* renamed from: i, reason: collision with root package name */
    public int f9907i;

    public f(j jVar, ArrayList arrayList, int i10, Kl.e eVar, D request, int i11, int i12, int i13) {
        Intrinsics.d(request, "request");
        this.f9899a = jVar;
        this.f9900b = arrayList;
        this.f9901c = i10;
        this.f9902d = eVar;
        this.f9903e = request;
        this.f9904f = i11;
        this.f9905g = i12;
        this.f9906h = i13;
    }

    public static f a(f fVar, int i10, Kl.e eVar, D d7, int i11) {
        if ((i11 & 1) != 0) {
            i10 = fVar.f9901c;
        }
        int i12 = i10;
        if ((i11 & 2) != 0) {
            eVar = fVar.f9902d;
        }
        Kl.e eVar2 = eVar;
        if ((i11 & 4) != 0) {
            d7 = fVar.f9903e;
        }
        D request = d7;
        int i13 = fVar.f9904f;
        int i14 = fVar.f9905g;
        int i15 = fVar.f9906h;
        Intrinsics.d(request, "request");
        return new f(fVar.f9899a, fVar.f9900b, i12, eVar2, request, i13, i14, i15);
    }

    public final I b(D request) {
        Intrinsics.d(request, "request");
        ArrayList arrayList = this.f9900b;
        int size = arrayList.size();
        int i10 = this.f9901c;
        if (i10 >= size) {
            throw new IllegalStateException("Check failed.");
        }
        this.f9907i++;
        Kl.e eVar = this.f9902d;
        if (eVar != null) {
            if (!((Kl.f) eVar.f9293c).b(request.f5829a)) {
                throw new IllegalStateException(("network interceptor " + arrayList.get(i10 - 1) + " must retain the same host and port").toString());
            }
            if (this.f9907i != 1) {
                throw new IllegalStateException(("network interceptor " + arrayList.get(i10 - 1) + " must call proceed() exactly once").toString());
            }
        }
        int i11 = i10 + 1;
        f a2 = a(this, i11, null, request, 58);
        v vVar = (v) arrayList.get(i10);
        I intercept = vVar.intercept(a2);
        if (intercept == null) {
            throw new NullPointerException("interceptor " + vVar + " returned null");
        }
        if (eVar != null && i11 < arrayList.size() && a2.f9907i != 1) {
            throw new IllegalStateException(("network interceptor " + vVar + " must call proceed() exactly once").toString());
        }
        if (intercept.f5858g != null) {
            return intercept;
        }
        throw new IllegalStateException(("interceptor " + vVar + " returned a response with no body").toString());
    }
}
