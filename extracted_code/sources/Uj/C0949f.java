package Uj;

import Qk.AbstractC0744z;
import ak.InterfaceC1168L;
import ak.InterfaceC1201t;
import gk.AbstractC3410e;
import java.lang.reflect.Method;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* renamed from: Uj.f, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0949f extends Lambda implements Function1 {

    /* renamed from: d, reason: collision with root package name */
    public static final C0949f f16309d;

    /* renamed from: e, reason: collision with root package name */
    public static final C0949f f16310e;

    /* renamed from: f, reason: collision with root package name */
    public static final C0949f f16311f;

    /* renamed from: g, reason: collision with root package name */
    public static final C0949f f16312g;

    /* renamed from: h, reason: collision with root package name */
    public static final C0949f f16313h;

    /* renamed from: i, reason: collision with root package name */
    public static final C0949f f16314i;

    /* renamed from: j, reason: collision with root package name */
    public static final C0949f f16315j;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f16316c;

    static {
        int i10 = 1;
        f16309d = new C0949f(i10, 0);
        f16310e = new C0949f(i10, 1);
        f16311f = new C0949f(i10, 2);
        f16312g = new C0949f(i10, 3);
        f16313h = new C0949f(i10, 4);
        f16314i = new C0949f(i10, 5);
        f16315j = new C0949f(i10, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0949f(int i10, int i11) {
        super(i10);
        this.f16316c = i11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f16316c) {
            case 0:
                Class<?> returnType = ((Method) obj).getReturnType();
                Intrinsics.c(returnType, "it.returnType");
                return AbstractC3410e.b(returnType);
            case 1:
                Class it = (Class) obj;
                Intrinsics.c(it, "it");
                return AbstractC3410e.b(it);
            case 2:
                InterfaceC1201t descriptor = (InterfaceC1201t) obj;
                Intrinsics.d(descriptor, "descriptor");
                return Bk.o.f2115c.w(descriptor) + " | " + y0.c(descriptor).k();
            case 3:
                InterfaceC1168L descriptor2 = (InterfaceC1168L) obj;
                Intrinsics.d(descriptor2, "descriptor");
                return Bk.o.f2115c.w(descriptor2) + " | " + y0.b(descriptor2).o();
            case 4:
                Bk.t tVar = x0.f16403a;
                AbstractC0744z type = ((dk.S) obj).getType();
                Intrinsics.c(type, "it.type");
                return x0.e(type);
            case 5:
                Bk.t tVar2 = x0.f16403a;
                AbstractC0744z type2 = ((dk.S) obj).getType();
                Intrinsics.c(type2, "it.type");
                return x0.e(type2);
            default:
                Class it2 = (Class) obj;
                Intrinsics.c(it2, "it");
                return AbstractC3410e.b(it2);
        }
    }
}
