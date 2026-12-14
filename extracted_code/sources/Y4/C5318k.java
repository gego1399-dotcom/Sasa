package y4;

import java.util.ArrayList;

/* renamed from: y4.k, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5318k extends v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f58294a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f58295b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f58296c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f58297d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C5320m f58298e;

    public C5318k(C5320m c5320m, Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2) {
        this.f58298e = c5320m;
        this.f58294a = obj;
        this.f58295b = arrayList;
        this.f58296c = obj2;
        this.f58297d = arrayList2;
    }

    @Override // y4.v, y4.s
    public final void d(u uVar) {
        uVar.B(this);
    }

    @Override // y4.v, y4.s
    public final void e(u uVar) {
        C5320m c5320m = this.f58298e;
        Object obj = this.f58294a;
        if (obj != null) {
            c5320m.z(obj, this.f58295b, null);
        }
        Object obj2 = this.f58296c;
        if (obj2 != null) {
            c5320m.z(obj2, this.f58297d, null);
        }
    }
}
