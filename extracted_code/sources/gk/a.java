package Gk;

import ak.InterfaceC1184c;
import dk.S;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;

/* loaded from: classes4.dex */
public final class a implements Zk.b {

    /* renamed from: b, reason: collision with root package name */
    public static final a f5782b = new a(0);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5783a;

    public /* synthetic */ a(int i10) {
        this.f5783a = i10;
    }

    @Override // Zk.b
    public final Iterable d(Object obj) {
        int collectionSizeOrDefault;
        switch (this.f5783a) {
            case 0:
                int i10 = e.f5788a;
                Collection k10 = ((S) obj).k();
                collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(k10, 10);
                ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
                Iterator it = ((ArrayList) k10).iterator();
                while (it.hasNext()) {
                    arrayList.add(((S) it.next()).c3());
                }
                return arrayList;
            default:
                InterfaceC1184c interfaceC1184c = (InterfaceC1184c) obj;
                Collection k11 = interfaceC1184c != null ? interfaceC1184c.k() : null;
                if (k11 == null) {
                    k11 = CollectionsKt.emptyList();
                }
                return k11;
        }
    }
}
