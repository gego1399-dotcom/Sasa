package dk;

import ak.AbstractC1204w;
import ak.InterfaceC1160D;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import zk.C5432c;

/* loaded from: classes4.dex */
public final class v extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f42908c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f42909d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v(w wVar, int i10) {
        super(0);
        this.f42908c = i10;
        this.f42909d = wVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int collectionSizeOrDefault;
        switch (this.f42908c) {
            case 0:
                w wVar = this.f42909d;
                C3001A c3001a = wVar.f42911c;
                c3001a.c3();
                return Boolean.valueOf(AbstractC1204w.h((C3016l) c3001a.f42752k.getValue(), wVar.f42912d));
            case 1:
                w wVar2 = this.f42909d;
                C3001A c3001a2 = wVar2.f42911c;
                c3001a2.c3();
                return AbstractC1204w.i((C3016l) c3001a2.f42752k.getValue(), wVar2.f42912d);
            default:
                w wVar3 = this.f42909d;
                Pk.i iVar = wVar3.f42914f;
                Rj.x[] xVarArr = w.f42910h;
                boolean booleanValue = ((Boolean) io.sentry.config.a.M(iVar, xVarArr[1])).booleanValue();
                C5432c c5432c = wVar3.f42912d;
                C3001A c3001a3 = wVar3.f42911c;
                if (booleanValue) {
                    return Jk.n.f8587b;
                }
                List list = (List) io.sentry.config.a.M(wVar3.f42913e, xVarArr[0]);
                collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10);
                ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((InterfaceC1160D) it.next()).n0());
                }
                return Cm.l.t("package view scope for " + c5432c + " in " + c3001a3.getName(), CollectionsKt.plus(arrayList, new M(c3001a3, c5432c)));
        }
    }
}
