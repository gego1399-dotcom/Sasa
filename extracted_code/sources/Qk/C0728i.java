package Qk;

import ak.C1171O;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* renamed from: Qk.i, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0728i extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f13038c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractC0729j f13039d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0728i(AbstractC0729j abstractC0729j, int i10) {
        super(1);
        this.f13038c = i10;
        this.f13039d = abstractC0729j;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f13038c) {
            case 0:
                AbstractC0744z it = (AbstractC0744z) obj;
                Intrinsics.d(it, "it");
                this.f13039d.h(it);
                break;
            default:
                C0726g supertypes = (C0726g) obj;
                Intrinsics.d(supertypes, "supertypes");
                AbstractC0729j abstractC0729j = this.f13039d;
                C1171O d7 = abstractC0729j.d();
                Collection superTypes = supertypes.f13035a;
                new Mk.k(1, abstractC0729j);
                new C0728i(abstractC0729j, 0);
                d7.getClass();
                Intrinsics.d(superTypes, "superTypes");
                if (superTypes.isEmpty()) {
                    AbstractC0744z b7 = abstractC0729j.b();
                    Collection h6 = b7 != null ? kotlin.collections.o.h(b7) : null;
                    if (h6 == null) {
                        h6 = CollectionsKt.emptyList();
                    }
                    superTypes = h6;
                }
                List list = superTypes instanceof List ? (List) superTypes : null;
                if (list == null) {
                    list = CollectionsKt.G0(superTypes);
                }
                List g8 = abstractC0729j.g(list);
                Intrinsics.d(g8, "<set-?>");
                supertypes.f13036b = g8;
                break;
        }
        return Unit.INSTANCE;
    }
}
