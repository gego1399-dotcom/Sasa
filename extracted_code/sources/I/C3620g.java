package i;

import java.util.ArrayList;
import java.util.LinkedHashMap;

/* renamed from: i.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3620g extends AbstractC3615b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC3621h f46497a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f46498b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j.b f46499c;

    public C3620g(AbstractC3621h abstractC3621h, String str, j.b bVar) {
        this.f46497a = abstractC3621h;
        this.f46498b = str;
        this.f46499c = bVar;
    }

    @Override // i.AbstractC3615b
    public final void a(Object obj) {
        AbstractC3621h abstractC3621h = this.f46497a;
        ArrayList arrayList = abstractC3621h.f46503d;
        LinkedHashMap linkedHashMap = abstractC3621h.f46501b;
        String str = this.f46498b;
        Object obj2 = linkedHashMap.get(str);
        j.b bVar = this.f46499c;
        if (obj2 == null) {
            throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + bVar + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
        }
        int intValue = ((Number) obj2).intValue();
        arrayList.add(str);
        try {
            abstractC3621h.b(intValue, bVar, obj);
        } catch (Exception e10) {
            arrayList.remove(str);
            throw e10;
        }
    }

    public final void b() {
        this.f46497a.f(this.f46498b);
    }
}
