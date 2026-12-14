package nk;

import ak.AbstractC1204w;
import ak.InterfaceC1173Q;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import mk.C4327a;
import mk.InterfaceC4331e;

/* renamed from: nk.g, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4447g extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f53235c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f53236d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4447g(j jVar, int i10) {
        super(0);
        this.f53235c = i10;
        this.f53236d = jVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int collectionSizeOrDefault;
        switch (this.f53235c) {
            case 0:
                return AbstractC1204w.c(this.f53236d);
            case 1:
                j jVar = this.f53236d;
                gk.r rVar = jVar.f53240h;
                ArrayList typeParameters = rVar.getTypeParameters();
                collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(typeParameters, 10);
                ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
                Iterator it = typeParameters.iterator();
                while (it.hasNext()) {
                    gk.F f6 = (gk.F) it.next();
                    InterfaceC1173Q c2 = ((InterfaceC4331e) jVar.f53242j.f9361c).c(f6);
                    if (c2 == null) {
                        throw new AssertionError("Parameter " + f6 + " surely belongs to class " + rVar + ", so it must be resolved");
                    }
                    arrayList.add(c2);
                }
                return arrayList;
            default:
                j jVar2 = this.f53236d;
                if (Gk.e.f(jVar2) == null) {
                    return null;
                }
                ((C4327a) jVar2.f53239g.f9360b).f52100w.getClass();
                return null;
        }
    }
}
