package Uj;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* renamed from: Uj.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0944b extends Lambda implements Function1 {

    /* renamed from: d, reason: collision with root package name */
    public static final C0944b f16292d;

    /* renamed from: e, reason: collision with root package name */
    public static final C0944b f16293e;

    /* renamed from: f, reason: collision with root package name */
    public static final C0944b f16294f;

    /* renamed from: g, reason: collision with root package name */
    public static final C0944b f16295g;

    /* renamed from: h, reason: collision with root package name */
    public static final C0944b f16296h;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f16297c;

    static {
        int i10 = 1;
        f16292d = new C0944b(i10, 0);
        f16293e = new C0944b(i10, 1);
        f16294f = new C0944b(i10, 2);
        f16295g = new C0944b(i10, 3);
        f16296h = new C0944b(i10, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0944b(int i10, int i11) {
        super(i10);
        this.f16297c = i11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f16297c) {
            case 0:
                Class it = (Class) obj;
                Intrinsics.d(it, "it");
                return za.i.p(AbstractC0946c.a(it), CollectionsKt.emptyList(), false, CollectionsKt.emptyList());
            case 1:
                Intrinsics.d((Class) obj, "it");
                return new ConcurrentHashMap();
            case 2:
                Class it2 = (Class) obj;
                Intrinsics.d(it2, "it");
                return za.i.p(AbstractC0946c.a(it2), CollectionsKt.emptyList(), true, CollectionsKt.emptyList());
            case 3:
                Class it3 = (Class) obj;
                Intrinsics.d(it3, "it");
                return new A(it3);
            default:
                Class it4 = (Class) obj;
                Intrinsics.d(it4, "it");
                return new T(it4);
        }
    }
}
