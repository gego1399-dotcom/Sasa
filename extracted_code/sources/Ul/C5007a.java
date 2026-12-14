package ul;

import Rh.C;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* renamed from: ul.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C5007a {

    /* renamed from: a, reason: collision with root package name */
    public final String f56442a;

    /* renamed from: b, reason: collision with root package name */
    public List f56443b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f56444c;

    /* renamed from: d, reason: collision with root package name */
    public final HashSet f56445d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f56446e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f56447f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f56448g;

    public C5007a(String serialName) {
        Intrinsics.d(serialName, "serialName");
        this.f56442a = serialName;
        this.f56443b = CollectionsKt.emptyList();
        this.f56444c = new ArrayList();
        this.f56445d = new HashSet();
        this.f56446e = new ArrayList();
        this.f56447f = new ArrayList();
        this.f56448g = new ArrayList();
    }

    public static void a(C5007a c5007a, String elementName, SerialDescriptor descriptor) {
        List annotations = CollectionsKt.emptyList();
        c5007a.getClass();
        Intrinsics.d(elementName, "elementName");
        Intrinsics.d(descriptor, "descriptor");
        Intrinsics.d(annotations, "annotations");
        if (!c5007a.f56445d.add(elementName)) {
            StringBuilder v10 = C.v("Element with name '", elementName, "' is already registered in ");
            v10.append(c5007a.f56442a);
            throw new IllegalArgumentException(v10.toString().toString());
        }
        c5007a.f56444c.add(elementName);
        c5007a.f56446e.add(descriptor);
        c5007a.f56447f.add(annotations);
        c5007a.f56448g.add(false);
    }
}
