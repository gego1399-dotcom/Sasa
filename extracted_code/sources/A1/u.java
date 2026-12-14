package a1;

import A0.Q;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes3.dex */
public final class u extends Lambda implements Function2 {

    /* renamed from: d, reason: collision with root package name */
    public static final u f19680d;

    /* renamed from: e, reason: collision with root package name */
    public static final u f19681e;

    /* renamed from: f, reason: collision with root package name */
    public static final u f19682f;

    /* renamed from: g, reason: collision with root package name */
    public static final u f19683g;

    /* renamed from: h, reason: collision with root package name */
    public static final u f19684h;

    /* renamed from: i, reason: collision with root package name */
    public static final u f19685i;

    /* renamed from: j, reason: collision with root package name */
    public static final u f19686j;

    /* renamed from: k, reason: collision with root package name */
    public static final u f19687k;

    /* renamed from: l, reason: collision with root package name */
    public static final u f19688l;
    public static final u m;
    public static final u n;

    /* renamed from: o, reason: collision with root package name */
    public static final u f19689o;

    /* renamed from: p, reason: collision with root package name */
    public static final u f19690p;

    /* renamed from: q, reason: collision with root package name */
    public static final u f19691q;

    /* renamed from: r, reason: collision with root package name */
    public static final u f19692r;

    /* renamed from: s, reason: collision with root package name */
    public static final u f19693s;

    /* renamed from: t, reason: collision with root package name */
    public static final u f19694t;
    public static final u u;

    /* renamed from: v, reason: collision with root package name */
    public static final u f19695v;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f19696c;

    static {
        int i10 = 2;
        f19680d = new u(i10, 0);
        f19681e = new u(i10, 1);
        f19682f = new u(i10, 2);
        f19683g = new u(i10, 3);
        f19684h = new u(i10, 4);
        f19685i = new u(i10, 5);
        f19686j = new u(i10, 6);
        f19687k = new u(i10, 7);
        f19688l = new u(i10, 8);
        m = new u(i10, 9);
        n = new u(i10, 10);
        f19689o = new u(i10, 11);
        f19690p = new u(i10, 12);
        f19691q = new u(i10, 13);
        f19692r = new u(i10, 14);
        f19693s = new u(i10, 15);
        f19694t = new u(i10, 16);
        u = new u(i10, 17);
        f19695v = new u(i10, 18);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u(int i10, int i11) {
        super(i10);
        this.f19696c = i11;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str;
        kotlin.e eVar;
        switch (this.f19696c) {
            case 0:
                return (u0.d) obj;
            case 1:
                List list = (List) obj;
                List list2 = (List) obj2;
                if (list == null) {
                    return list2;
                }
                ArrayList I02 = CollectionsKt.I0(list);
                I02.addAll(list2);
                return I02;
            case 2:
                return (u0.l) obj;
            case 3:
                return (Unit) obj;
            case 4:
                return (Unit) obj;
            case 5:
                throw new IllegalStateException("merge function called on unmergeable property IsDialog. A dialog should not be a child of a clickable/focusable node.");
            case 6:
                throw new IllegalStateException("merge function called on unmergeable property IsPopup. A popup should not be a child of a clickable/focusable node.");
            case 7:
                return (Unit) obj;
            case 8:
                throw new IllegalStateException("merge function called on unmergeable property PaneTitle.");
            case 9:
                C1108h c1108h = (C1108h) obj;
                int i10 = ((C1108h) obj2).f19627a;
                return c1108h;
            case 10:
                return (Q) obj;
            case 11:
                return (String) obj;
            case 12:
                List list3 = (List) obj;
                List list4 = (List) obj2;
                if (list3 == null) {
                    return list4;
                }
                ArrayList I03 = CollectionsKt.I0(list3);
                I03.addAll(list4);
                return I03;
            case 13:
                Float f6 = (Float) obj;
                ((Number) obj2).floatValue();
                return f6;
            case 14:
                return (String) obj;
            case 15:
                Boolean bool = (Boolean) obj;
                ((Boolean) obj2).booleanValue();
                return bool;
            case 16:
                C1101a c1101a = (C1101a) obj;
                C1101a c1101a2 = (C1101a) obj2;
                if (c1101a == null || (str = c1101a.f19614a) == null) {
                    str = c1101a2.f19614a;
                }
                if (c1101a == null || (eVar = c1101a.f19615b) == null) {
                    eVar = c1101a2.f19615b;
                }
                return new C1101a(str, eVar);
            case 17:
                return obj == null ? obj2 : obj;
            default:
                Object valueOf = Float.valueOf(BitmapDescriptorFactory.HUE_RED);
                C1117q c1117q = (C1117q) obj2;
                C1111k c1111k = ((C1117q) obj).f19669d;
                z zVar = v.f19728s;
                C1112l c1112l = C1112l.f19660e;
                Object g8 = c1111k.f19655a.g(zVar);
                if (g8 == null) {
                    c1112l.getClass();
                    g8 = valueOf;
                }
                float floatValue = ((Number) g8).floatValue();
                C1111k c1111k2 = c1117q.f19669d;
                C1112l c1112l2 = C1112l.f19661f;
                Object g9 = c1111k2.f19655a.g(zVar);
                if (g9 == null) {
                    c1112l2.getClass();
                } else {
                    valueOf = g9;
                }
                return Integer.valueOf(Float.compare(floatValue, ((Number) valueOf).floatValue()));
        }
    }
}
