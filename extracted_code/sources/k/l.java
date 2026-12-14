package K;

import Q0.L;
import java.util.ArrayList;
import java.util.List;
import q1.AbstractC4632d;
import q1.C4631c;
import t0.C4828i;
import t0.InterfaceC4823d;
import y.AbstractC5272o;
import y.z;

/* loaded from: classes3.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final z f8687a;

    /* renamed from: b, reason: collision with root package name */
    public final j f8688b;

    /* renamed from: c, reason: collision with root package name */
    public final L.r f8689c;

    /* renamed from: d, reason: collision with root package name */
    public final long f8690d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f8691e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ L.r f8692f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f8693g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f8694h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4823d f8695i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C4828i f8696j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f8697k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f8698l;
    public final /* synthetic */ long m;
    public final /* synthetic */ s n;

    public l(long j10, boolean z5, j jVar, L.r rVar, int i10, int i11, InterfaceC4823d interfaceC4823d, C4828i c4828i, int i12, int i13, long j11, s sVar) {
        this.f8691e = z5;
        this.f8692f = rVar;
        this.f8693g = i10;
        this.f8694h = i11;
        this.f8695i = interfaceC4823d;
        this.f8696j = c4828i;
        this.f8697k = i12;
        this.f8698l = i13;
        this.m = j11;
        this.n = sVar;
        z zVar = AbstractC5272o.f57939a;
        this.f8687a = new z();
        this.f8688b = jVar;
        this.f8689c = rVar;
        this.f8690d = AbstractC4632d.b(z5 ? C4631c.h(j10) : Integer.MAX_VALUE, z5 ? Integer.MAX_VALUE : C4631c.g(j10), 5);
    }

    public final o a(int i10, long j10) {
        j jVar = this.f8688b;
        Object d7 = jVar.d(i10);
        Object b7 = jVar.b(i10);
        z zVar = this.f8687a;
        List list = (List) zVar.b(i10);
        if (list == null) {
            L.r rVar = this.f8689c;
            j jVar2 = rVar.f9495c;
            z zVar2 = rVar.f9496d;
            List list2 = (List) zVar2.b(i10);
            if (list2 == null) {
                Object d8 = jVar2.d(i10);
                list2 = rVar.f9494b.h(d8, rVar.f9493a.a(i10, d8, jVar2.b(i10)));
                zVar2.h(i10, list2);
            }
            int size = list2.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i11 = 0; i11 < size; i11++) {
                arrayList.add(((L) list2.get(i11)).L(j10));
            }
            zVar.h(i10, arrayList);
            list = arrayList;
        }
        return new o(i10, list, this.f8691e, this.f8695i, this.f8696j, this.f8692f.f9494b.getLayoutDirection(), this.f8697k, this.f8698l, i10 != this.f8693g + (-1) ? this.f8694h : 0, this.m, d7, b7, this.n.n, j10);
    }
}
