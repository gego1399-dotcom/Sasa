package ve;

import java.util.Map;

/* loaded from: classes3.dex */
public final /* synthetic */ class f implements se.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56825a;

    @Override // se.InterfaceC4801a
    public final void a(Object obj, Object obj2) {
        switch (this.f56825a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                se.e eVar = (se.e) obj2;
                eVar.f(g.f56827g, entry.getKey());
                eVar.f(g.f56828h, entry.getValue());
                return;
            default:
                throw new se.b("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
