package C7;

import B5.T;
import Z9.c;
import com.checkout.components.interfaces.model.CardMetadata;
import com.checkout.components.ui.model.CardScheme;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.o;
import kotlin.collections.t;
import kotlin.collections.z;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.p;

/* loaded from: classes3.dex */
public final class b implements P8.b {

    /* renamed from: b, reason: collision with root package name */
    public static final Lazy f2635b = LazyKt.lazy(new T(23));

    /* renamed from: a, reason: collision with root package name */
    public final U9.b f2636a;

    public b(U9.b bVar) {
        this.f2636a = bVar;
    }

    @Override // P8.b
    public final Object a(Object obj) {
        List<String> localSchemes;
        CardScheme cardScheme;
        Object obj2;
        Object obj3;
        int collectionSizeOrDefault;
        CardMetadata cardMetadata = (CardMetadata) obj;
        if (cardMetadata != null) {
            U9.b bVar = this.f2636a;
            if (bVar.b().contains(CardScheme.CARTES_BANCAIRES) && (localSchemes = cardMetadata.getLocalSchemes()) != null) {
                String lowerCase = "CARTES_BANCAIRES".toLowerCase(Locale.ROOT);
                Intrinsics.c(lowerCase, "toLowerCase(...)");
                if (localSchemes.contains(lowerCase)) {
                    Iterator<E> it = CardScheme.getEntries().iterator();
                    while (true) {
                        cardScheme = null;
                        if (!it.hasNext()) {
                            obj2 = null;
                            break;
                        }
                        obj2 = it.next();
                        if (p.e1(((CardScheme) obj2).name(), cardMetadata.getScheme(), true)) {
                            break;
                        }
                    }
                    CardScheme cardScheme2 = (CardScheme) obj2;
                    Iterator<E> it2 = CardScheme.getEntries().iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            obj3 = null;
                            break;
                        }
                        obj3 = it2.next();
                        if (p.e1(((CardScheme) obj3).name(), cardMetadata.getSchemeLocal(), true)) {
                            break;
                        }
                    }
                    CardScheme cardScheme3 = (CardScheme) obj3;
                    if (cardScheme2 != null || cardScheme3 != null) {
                        Lazy lazy = f2635b;
                        if ((CollectionsKt.D((List) lazy.getValue(), cardScheme2) || CollectionsKt.D((List) lazy.getValue(), cardScheme3)) && (CollectionsKt.D(bVar.b(), cardScheme2) || CollectionsKt.D(bVar.b(), cardScheme3))) {
                            if (CollectionsKt.D(bVar.b(), cardScheme2)) {
                                cardScheme = cardScheme2;
                            } else if (CollectionsKt.D(bVar.b(), cardScheme3)) {
                                cardScheme = cardScheme3;
                            }
                            if (cardScheme != null) {
                                int i10 = a.f2634a[cardScheme.ordinal()];
                                List emptyList = i10 != 1 ? i10 != 2 ? i10 != 3 ? CollectionsKt.emptyList() : CollectionsKt.listOf(CardScheme.CARTES_BANCAIRES, CardScheme.MASTERCARD) : CollectionsKt.listOf(CardScheme.CARTES_BANCAIRES, CardScheme.VISA) : o.h(CardScheme.CARTES_BANCAIRES);
                                collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(emptyList, 10);
                                int l10 = z.l(collectionSizeOrDefault);
                                if (l10 < 16) {
                                    l10 = 16;
                                }
                                LinkedHashMap linkedHashMap = new LinkedHashMap(l10);
                                for (Object obj4 : emptyList) {
                                    linkedHashMap.put(obj4, new c(((CardScheme) obj4).getImageId(), null, 16, 30, null, 242));
                                }
                                return linkedHashMap;
                            }
                        }
                    }
                }
            }
        }
        return t.f50853a;
    }
}
