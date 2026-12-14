package q1;

import A0.M;
import I.AbstractC0467j;
import I.c0;
import I.g0;
import I.i0;
import I.j0;
import Rh.C;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.InterfaceC0877l;
import W9.p;
import androidx.lifecycle.f0;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.ui.utils.extensions.Utils;
import e0.AbstractC3105f0;
import e0.AbstractC3106f1;
import e0.AbstractC3144w;
import e0.C3142v;
import h0.C3474b;
import h0.C3497m0;
import h0.C3507s;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import q1.j;
import q1.q;
import q1.s;
import t0.AbstractC4820a;
import t0.C4822c;
import t0.C4834o;
import t0.InterfaceC4837r;
import ug.C4928b;
import ug.EnumC4932d;
import ug.EnumC4933e;
import ug.EnumC4934f;

/* loaded from: classes3.dex */
public abstract class j {
    public static final void a(final int i10, final DesignTokens designTokens, final W9.p pVar, final Function0 onClick, final long j10, final InterfaceC4837r interfaceC4837r, InterfaceC3500o interfaceC3500o, final int i11) {
        int i12;
        Intrinsics.d(onClick, "onClick");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(2118788885);
        if ((i11 & 6) == 0) {
            i12 = (c3507s.d(i10) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= (i11 & 64) == 0 ? c3507s.f(designTokens) : c3507s.h(designTokens) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= (i11 & 512) == 0 ? c3507s.f(pVar) : c3507s.h(pVar) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= c3507s.h(onClick) ? 2048 : 1024;
        }
        if ((i11 & 24576) == 0) {
            i12 |= c3507s.e(j10) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        }
        if ((196608 & i11) == 0) {
            i12 |= c3507s.f(interfaceC4837r) ? 131072 : 65536;
        }
        if (c3507s.N(i12 & 1, (74899 & i12) != 74898)) {
            InterfaceC4837r d7 = interfaceC4837r.d(androidx.compose.foundation.layout.c.f20740a);
            Utils utils = Utils.INSTANCE;
            O.f buttonShape = utils.toButtonShape(designTokens);
            float f6 = 16;
            float f10 = 12;
            c0 c0Var = new c0(f6, f10, f6, f10);
            c0 c0Var2 = AbstractC3144w.f43781a;
            C3142v a2 = AbstractC3144w.a(j10, M.d(utils.inverseColor(designTokens)), M.d(utils.disabledColor(designTokens)), M.d(utils.disabledColor(designTokens)), c3507s);
            c3507s = c3507s;
            AbstractC3106f1.a(onClick, d7, false, buttonShape, a2, null, c0Var, p0.h.d(1138935557, new Kj.n() { // from class: x9.a
                @Override // Kj.n
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    j0 Button = (j0) obj;
                    InterfaceC3500o interfaceC3500o2 = (InterfaceC3500o) obj2;
                    int intValue = ((Integer) obj3).intValue();
                    Intrinsics.d(Button, "$this$Button");
                    C3507s c3507s2 = (C3507s) interfaceC3500o2;
                    if (c3507s2.N(intValue & 1, (intValue & 17) != 16)) {
                        i0 a10 = g0.a(AbstractC0467j.g(6), C4822c.f54981k, c3507s2, 54);
                        int hashCode = Long.hashCode(c3507s2.f45926T);
                        InterfaceC3489i0 l10 = c3507s2.l();
                        InterfaceC4837r c2 = AbstractC4820a.c(c3507s2, C4834o.f54997a);
                        C0876k c0876k = InterfaceC0877l.f14859d0;
                        c0876k.getClass();
                        C0874j c0874j = C0876k.f14845b;
                        c3507s2.Z();
                        if (c3507s2.f45925S) {
                            c3507s2.k(c0874j);
                        } else {
                            c3507s2.j0();
                        }
                        C0872i d8 = q.d(c0876k, c3507s2, a10, c3507s2, l10);
                        if (c3507s2.f45925S || !Intrinsics.areEqual(c3507s2.K(), Integer.valueOf(hashCode))) {
                            s.b(hashCode, c3507s2, hashCode, d8);
                        }
                        C3474b.q(c3507s2, c2, C0876k.f14847d);
                        AbstractC3105f0.a(Ol.d.G(i10, c3507s2, 0), null, null, M.d(Utils.INSTANCE.inverseColor(designTokens)), c3507s2, 48, 4);
                        p pVar2 = pVar;
                        Ol.d.c(pVar2.f17848a, pVar2.f17849b, c3507s2, 0);
                        c3507s2.p(true);
                    } else {
                        c3507s2.Q();
                    }
                    return Unit.INSTANCE;
                }
            }, c3507s), c3507s, ((i12 >> 9) & 14) | 817889280, 356);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new Function2() { // from class: x9.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    j.a(i10, designTokens, pVar, onClick, j10, interfaceC4837r, (InterfaceC3500o) obj, C3474b.t(i11 | 1));
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static final long b(float f6, float f10) {
        return (Float.floatToRawIntBits(f10) & 4294967295L) | (Float.floatToRawIntBits(f6) << 32);
    }

    public static final long c(float f6, float f10) {
        return (Float.floatToRawIntBits(f10) & 4294967295L) | (Float.floatToRawIntBits(f6) << 32);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x00f8, code lost:
    
        if ((r18[r5] & 192) == 128) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x008e, code lost:
    
        if ((r18[r5] & 192) == 128) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String d(int r16, int r17, byte[] r18) {
        /*
            Method dump skipped, instructions count: 424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: q1.j.d(int, int, byte[]):java.lang.String");
    }

    public static f0 e(Class modelClass) {
        Intrinsics.d(modelClass, "modelClass");
        try {
            Constructor declaredConstructor = modelClass.getDeclaredConstructor(null);
            if (!Modifier.isPublic(declaredConstructor.getModifiers())) {
                throw new RuntimeException(C.o("Cannot create an instance of ", modelClass));
            }
            try {
                Object newInstance = declaredConstructor.newInstance(null);
                Intrinsics.checkNotNull(newInstance);
                return (f0) newInstance;
            } catch (IllegalAccessException e10) {
                throw new RuntimeException(C.o("Cannot create an instance of ", modelClass), e10);
            } catch (InstantiationException e11) {
                throw new RuntimeException(C.o("Cannot create an instance of ", modelClass), e11);
            }
        } catch (NoSuchMethodException e12) {
            throw new RuntimeException(C.o("Cannot create an instance of ", modelClass), e12);
        }
    }

    public static C4928b f(List list) {
        return new C4928b((Boolean) list.get(0), (EnumC4933e) list.get(1), (Long) list.get(2), (List) list.get(3), (EnumC4932d) list.get(4), (EnumC4934f) list.get(5), (Boolean) list.get(6));
    }
}
