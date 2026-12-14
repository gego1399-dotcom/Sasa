package He;

import android.content.Context;
import android.os.Process;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class E {

    /* renamed from: a, reason: collision with root package name */
    public final Context f6326a;

    /* renamed from: b, reason: collision with root package name */
    public final Lazy f6327b;

    /* renamed from: c, reason: collision with root package name */
    public final int f6328c;

    /* renamed from: d, reason: collision with root package name */
    public final Lazy f6329d;

    /* renamed from: e, reason: collision with root package name */
    public final Lazy f6330e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f6331f;

    public E(Context appContext, k0 uuidGenerator) {
        Intrinsics.d(appContext, "appContext");
        Intrinsics.d(uuidGenerator, "uuidGenerator");
        this.f6326a = appContext;
        final int i10 = 0;
        this.f6327b = LazyKt.lazy(new Function0(this) { // from class: He.D

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ E f6325b;

            {
                this.f6325b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i10) {
                    case 0:
                        return ((F) this.f6325b.f6330e.getValue()).f6332a;
                    default:
                        return G.b(this.f6325b.f6326a);
                }
            }
        });
        this.f6328c = Process.myPid();
        this.f6329d = LazyKt.lazy(new B5.Y(2, uuidGenerator));
        final int i11 = 1;
        this.f6330e = LazyKt.lazy(new Function0(this) { // from class: He.D

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ E f6325b;

            {
                this.f6325b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i11) {
                    case 0:
                        return ((F) this.f6325b.f6330e.getValue()).f6332a;
                    default:
                        return G.b(this.f6325b.f6326a);
                }
            }
        });
    }

    public final String a() {
        return (String) this.f6327b.getValue();
    }

    public final Map b(Map map) {
        Lazy lazy = this.f6329d;
        if (map == null) {
            return kotlin.collections.z.m(new Pair(a(), new C(Process.myPid(), (String) lazy.getValue())));
        }
        LinkedHashMap A9 = kotlin.collections.y.A(map);
        A9.put(a(), new C(Process.myPid(), (String) lazy.getValue()));
        return kotlin.collections.y.y(A9);
    }
}
