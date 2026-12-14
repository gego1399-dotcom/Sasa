package nk;

import gk.C3402B;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import mk.C4327a;
import q8.AbstractC4648a;
import sk.C4810f;
import tk.EnumC4889a;
import zk.C5431b;
import zk.C5432c;

/* loaded from: classes4.dex */
public final class p extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f53266c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f53267d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p(q qVar, int i10) {
        super(0);
        this.f53266c = i10;
        this.f53267d = qVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int collectionSizeOrDefault;
        switch (this.f53266c) {
            case 0:
                q qVar = this.f53267d;
                Km.f fVar = qVar.f53269h;
                C4810f c4810f = ((C4327a) fVar.f9360b).f52092l;
                qVar.f42759e.b();
                c4810f.getClass();
                List<String> emptyList = CollectionsKt.emptyList();
                ArrayList arrayList = new ArrayList();
                for (String str : emptyList) {
                    fk.c c2 = AbstractC4648a.c(((C4327a) fVar.f9360b).f52083c, C5431b.j(new C5432c(Hk.b.d(str).f6682a.replace('/', '.'))), qVar.f53270i);
                    Pair pair = c2 != null ? new Pair(str, c2) : null;
                    if (pair != null) {
                        arrayList.add(pair);
                    }
                }
                return kotlin.collections.y.x(arrayList);
            case 1:
                HashMap hashMap = new HashMap();
                for (Map.Entry entry : ((Map) io.sentry.config.a.M(this.f53267d.f53271j, q.n[0])).entrySet()) {
                    String str2 = (String) entry.getKey();
                    fk.c cVar = (fk.c) entry.getValue();
                    Hk.b d7 = Hk.b.d(str2);
                    Ml.g gVar = cVar.f44781b;
                    EnumC4889a enumC4889a = (EnumC4889a) gVar.f10458c;
                    int ordinal = enumC4889a.ordinal();
                    if (ordinal == 2) {
                        hashMap.put(d7, d7);
                    } else if (ordinal == 5) {
                        String str3 = (String) gVar.f10463h;
                        if (enumC4889a != EnumC4889a.MULTIFILE_CLASS_PART) {
                            str3 = null;
                        }
                        if (str3 != null) {
                            hashMap.put(d7, Hk.b.d(str3));
                        }
                    }
                }
                return hashMap;
            default:
                this.f53267d.f53268g.getClass();
                List emptyList2 = CollectionsKt.emptyList();
                collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(emptyList2, 10);
                ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault);
                Iterator it = emptyList2.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((C3402B) it.next()).f45478a);
                }
                return arrayList2;
        }
    }
}
