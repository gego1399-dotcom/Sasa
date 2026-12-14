package Wj;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import jk.AbstractC3960B;
import kotlin.collections.CollectionsKt;
import zk.C5431b;
import zk.C5432c;

/* loaded from: classes4.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final LinkedHashSet f18033a;

    /* renamed from: b, reason: collision with root package name */
    public static final C5431b f18034b;

    static {
        List listOf = CollectionsKt.listOf(AbstractC3960B.f50157a, AbstractC3960B.f50164h, AbstractC3960B.f50165i, AbstractC3960B.f50159c, AbstractC3960B.f50160d, AbstractC3960B.f50162f);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = listOf.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(C5431b.j((C5432c) it.next()));
        }
        f18033a = linkedHashSet;
        f18034b = C5431b.j(AbstractC3960B.f50163g);
    }
}
