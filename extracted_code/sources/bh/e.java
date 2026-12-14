package bh;

import Em.X;
import Rh.C;
import Rh.J;
import Sh.n;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.o;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ e f23138a = new e();

    /* renamed from: b, reason: collision with root package name */
    public static final Lazy f23139b = LazyKt.lazy(new b6.l(19));

    public static void a(e eVar, Sh.f binaryMessenger, final Eg.b bVar) {
        eVar.getClass();
        Intrinsics.d(binaryMessenger, "binaryMessenger");
        String concat = "".length() > 0 ? ".".concat("") : "";
        String p10 = C.p("dev.flutter.pigeon.com.talabat.performance.kit.PerformanceApi.getDeviceClass", concat);
        Lazy lazy = f23139b;
        Object obj = null;
        X x10 = new X(binaryMessenger, p10, (n) lazy.getValue(), obj, 3);
        if (bVar != null) {
            final int i10 = 0;
            x10.q(new Sh.b() { // from class: bh.d
                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    List v02;
                    EnumC1525c enumC1525c;
                    List v03;
                    List v04;
                    switch (i10) {
                        case 0:
                            try {
                                int ordinal = ((dh.g) new dh.i(((Eg.b) bVar).f4282a).f42640c.getValue()).ordinal();
                                if (ordinal == 0) {
                                    enumC1525c = EnumC1525c.f23132e;
                                } else if (ordinal == 1) {
                                    enumC1525c = EnumC1525c.f23131d;
                                } else if (ordinal == 2) {
                                    enumC1525c = EnumC1525c.f23130c;
                                } else {
                                    if (ordinal != 3) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    enumC1525c = EnumC1525c.f23133f;
                                }
                                v02 = o.h(enumC1525c);
                            } catch (Throwable th2) {
                                v02 = za.i.v0(th2);
                            }
                            j10.k(v02);
                            return;
                        case 1:
                            try {
                                ((Eg.b) bVar).getClass();
                                long j11 = Vb.c.f16992d;
                                long j12 = Vb.c.f16993e;
                                v03 = o.h(new C1523a(j11, j12, j11 > 0 ? null : Vb.c.f16994f, j12 <= 0 ? Vb.c.f16995g : null));
                            } catch (Throwable th3) {
                                v03 = za.i.v0(th3);
                            }
                            j10.k(v03);
                            return;
                        default:
                            try {
                                ((Eg.b) bVar).getClass();
                                Vb.c.f16992d = 0L;
                                Vb.c.f16994f = "App is hot restarted";
                                Vb.c.f16993e = 0L;
                                Vb.c.f16995g = "App is hot restarted";
                                v04 = o.h(null);
                            } catch (Throwable th4) {
                                v04 = za.i.v0(th4);
                            }
                            j10.k(v04);
                            return;
                    }
                }
            });
        } else {
            x10.q(null);
        }
        X x11 = new X(binaryMessenger, C.p("dev.flutter.pigeon.com.talabat.performance.kit.PerformanceApi.getAppStartupTime", concat), (n) lazy.getValue(), obj, 3);
        if (bVar != null) {
            final int i11 = 1;
            x11.q(new Sh.b() { // from class: bh.d
                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    List v02;
                    EnumC1525c enumC1525c;
                    List v03;
                    List v04;
                    switch (i11) {
                        case 0:
                            try {
                                int ordinal = ((dh.g) new dh.i(((Eg.b) bVar).f4282a).f42640c.getValue()).ordinal();
                                if (ordinal == 0) {
                                    enumC1525c = EnumC1525c.f23132e;
                                } else if (ordinal == 1) {
                                    enumC1525c = EnumC1525c.f23131d;
                                } else if (ordinal == 2) {
                                    enumC1525c = EnumC1525c.f23130c;
                                } else {
                                    if (ordinal != 3) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    enumC1525c = EnumC1525c.f23133f;
                                }
                                v02 = o.h(enumC1525c);
                            } catch (Throwable th2) {
                                v02 = za.i.v0(th2);
                            }
                            j10.k(v02);
                            return;
                        case 1:
                            try {
                                ((Eg.b) bVar).getClass();
                                long j11 = Vb.c.f16992d;
                                long j12 = Vb.c.f16993e;
                                v03 = o.h(new C1523a(j11, j12, j11 > 0 ? null : Vb.c.f16994f, j12 <= 0 ? Vb.c.f16995g : null));
                            } catch (Throwable th3) {
                                v03 = za.i.v0(th3);
                            }
                            j10.k(v03);
                            return;
                        default:
                            try {
                                ((Eg.b) bVar).getClass();
                                Vb.c.f16992d = 0L;
                                Vb.c.f16994f = "App is hot restarted";
                                Vb.c.f16993e = 0L;
                                Vb.c.f16995g = "App is hot restarted";
                                v04 = o.h(null);
                            } catch (Throwable th4) {
                                v04 = za.i.v0(th4);
                            }
                            j10.k(v04);
                            return;
                    }
                }
            });
        } else {
            x11.q(null);
        }
        X x12 = new X(binaryMessenger, C.p("dev.flutter.pigeon.com.talabat.performance.kit.PerformanceApi.eraseStartupTime", concat), (n) lazy.getValue(), obj, 3);
        if (bVar == null) {
            x12.q(null);
        } else {
            final int i12 = 2;
            x12.q(new Sh.b() { // from class: bh.d
                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    List v02;
                    EnumC1525c enumC1525c;
                    List v03;
                    List v04;
                    switch (i12) {
                        case 0:
                            try {
                                int ordinal = ((dh.g) new dh.i(((Eg.b) bVar).f4282a).f42640c.getValue()).ordinal();
                                if (ordinal == 0) {
                                    enumC1525c = EnumC1525c.f23132e;
                                } else if (ordinal == 1) {
                                    enumC1525c = EnumC1525c.f23131d;
                                } else if (ordinal == 2) {
                                    enumC1525c = EnumC1525c.f23130c;
                                } else {
                                    if (ordinal != 3) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    enumC1525c = EnumC1525c.f23133f;
                                }
                                v02 = o.h(enumC1525c);
                            } catch (Throwable th2) {
                                v02 = za.i.v0(th2);
                            }
                            j10.k(v02);
                            return;
                        case 1:
                            try {
                                ((Eg.b) bVar).getClass();
                                long j11 = Vb.c.f16992d;
                                long j12 = Vb.c.f16993e;
                                v03 = o.h(new C1523a(j11, j12, j11 > 0 ? null : Vb.c.f16994f, j12 <= 0 ? Vb.c.f16995g : null));
                            } catch (Throwable th3) {
                                v03 = za.i.v0(th3);
                            }
                            j10.k(v03);
                            return;
                        default:
                            try {
                                ((Eg.b) bVar).getClass();
                                Vb.c.f16992d = 0L;
                                Vb.c.f16994f = "App is hot restarted";
                                Vb.c.f16993e = 0L;
                                Vb.c.f16995g = "App is hot restarted";
                                v04 = o.h(null);
                            } catch (Throwable th4) {
                                v04 = za.i.v0(th4);
                            }
                            j10.k(v04);
                            return;
                    }
                }
            });
        }
    }
}
