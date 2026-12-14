package Qg;

import B5.K;
import Sh.t;
import android.content.Context;
import android.util.LongSparseArray;
import android.view.View;
import java.util.Map;
import java.util.Objects;
import ji.AbstractC3945A;
import ji.C3952b;
import ji.InterfaceC3953c;
import ji.s;
import ki.C4048b;
import kotlin.jvm.internal.Intrinsics;
import mi.C4279c;

/* loaded from: classes.dex */
public final class c extends io.flutter.plugin.platform.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12920a = 2;

    /* renamed from: b, reason: collision with root package name */
    public final Object f12921b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Sh.f binaryMessenger) {
        super(t.INSTANCE);
        Intrinsics.d(binaryMessenger, "binaryMessenger");
        this.f12921b = binaryMessenger;
    }

    @Override // io.flutter.plugin.platform.i
    public final io.flutter.plugin.platform.h create(Context context, int i10, Object obj) {
        switch (this.f12920a) {
            case 0:
                Intrinsics.d(context, "context");
                return new b(context, (i) this.f12921b);
            case 1:
                Intrinsics.d(context, "context");
                Sh.f fVar = (Sh.f) this.f12921b;
                Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                return new Wg.a(context, fVar, i10, (Map) obj);
            case 2:
                s sVar = (s) obj;
                Objects.requireNonNull(sVar);
                return new C4048b(context, ((AbstractC3945A) ((LongSparseArray) ((K) this.f12921b).f1509b).get(sVar.a())).f50072e);
            default:
                if (((Integer) obj) == null) {
                    throw new IllegalStateException("An identifier is required to retrieve a View instance.");
                }
                Object e10 = ((C4279c) this.f12921b).e(r4.intValue());
                if (e10 instanceof io.flutter.plugin.platform.h) {
                    return (io.flutter.plugin.platform.h) e10;
                }
                if (e10 instanceof View) {
                    return new C4048b((View) e10);
                }
                throw new IllegalStateException("Unable to find a PlatformView or View instance: " + obj + ", " + e10);
        }
    }

    public c(i iVar) {
        super(t.INSTANCE);
        this.f12921b = iVar;
    }

    public c(C4279c c4279c) {
        super(t.INSTANCE);
        this.f12921b = c4279c;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(K k10) {
        super(C3952b.a());
        InterfaceC3953c.f50088D0.getClass();
        this.f12921b = k10;
    }
}
