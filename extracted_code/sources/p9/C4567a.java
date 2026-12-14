package p9;

import com.checkout.components.interfaces.api.TokenizableComponent;
import com.checkout.components.interfaces.component.CardCvvComponentFactory;
import com.checkout.components.ui.model.CardScheme;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: p9.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4567a {

    /* renamed from: a, reason: collision with root package name */
    public final CardCvvComponentFactory f53888a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f53889b;

    /* renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f53890c = new LinkedHashMap();

    public C4567a(CardCvvComponentFactory cardCvvComponentFactory, boolean z5) {
        this.f53888a = cardCvvComponentFactory;
        this.f53889b = z5;
    }

    public final TokenizableComponent a(String id2, String str, String str2, Function0 function0) {
        Intrinsics.d(id2, "id");
        CardCvvComponentFactory cardCvvComponentFactory = this.f53888a;
        if (cardCvvComponentFactory == null || !b(str, str2)) {
            return null;
        }
        LinkedHashMap linkedHashMap = this.f53890c;
        Object obj = linkedHashMap.get(id2);
        if (obj == null) {
            obj = cardCvvComponentFactory.create(str, str2, function0);
            linkedHashMap.put(id2, obj);
        }
        return (TokenizableComponent) obj;
    }

    public final boolean b(String str, String str2) {
        if (this.f53888a == null) {
            return false;
        }
        List Y10 = CollectionsKt.Y(str2, str);
        if (!(Y10 instanceof Collection) || !Y10.isEmpty()) {
            Iterator it = Y10.iterator();
            while (it.hasNext()) {
                CardScheme q02 = za.i.q0(za.i.e0((String) it.next()));
                if (q02 != null && q02.getCvvRequired()) {
                    break;
                }
            }
        }
        return this.f53889b;
    }
}
