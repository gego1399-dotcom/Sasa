package i;

import java.util.ArrayList;
import java.util.LinkedHashMap;

/* renamed from: i.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3619f extends AbstractC3615b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC3621h f46494a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f46495b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j.b f46496c;

    public C3619f(AbstractC3621h abstractC3621h, String str, j.b bVar) {
        this.f46494a = abstractC3621h;
        this.f46495b = str;
        this.f46496c = bVar;
    }

    @Override // i.AbstractC3615b
    public final void a(Object obj) {
        AbstractC3621h abstractC3621h = this.f46494a;
        ArrayList arrayList = abstractC3621h.f46503d;
        LinkedHashMap linkedHashMap = abstractC3621h.f46501b;
        String str = this.f46495b;
        Object obj2 = linkedHashMap.get(str);
        j.b bVar = this.f46496c;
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
}
