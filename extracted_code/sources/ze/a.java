package Ze;

import ci.C1632k;
import java.util.LinkedHashSet;
import jc.c;
import jc.d;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f19309a = new LinkedHashSet();

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f19310b;

    /* renamed from: c, reason: collision with root package name */
    public jc.b f19311c;

    /* renamed from: d, reason: collision with root package name */
    public c f19312d;

    /* renamed from: e, reason: collision with root package name */
    public d f19313e;

    /* renamed from: f, reason: collision with root package name */
    public C1632k f19314f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b f19315g;

    public a(b bVar) {
        this.f19315g = bVar;
        this.f19310b = bVar;
    }

    public final void a() {
        LinkedHashSet linkedHashSet = this.f19309a;
        for (Object obj : linkedHashSet) {
            b bVar = this.f19310b;
            bVar.getClass();
            b.h(obj);
            bVar.f19316a.remove(obj);
        }
        linkedHashSet.clear();
    }
}
