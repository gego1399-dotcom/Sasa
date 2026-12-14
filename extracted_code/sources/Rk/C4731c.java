package rk;

import Qk.AbstractC0722c;
import Qk.AbstractC0738t;
import Qk.AbstractC0744z;
import Qk.C;
import Qk.F;
import Qk.e0;
import ak.InterfaceC1183b;
import ak.InterfaceC1184c;
import androidx.appcompat.widget.C1216a;
import java.util.ArrayList;
import java.util.Collection;
import jk.EnumC3973b;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lk.InterfaceC4171a;
import ok.C4541f;

/* renamed from: rk.c, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4731c {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01d3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x021e  */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v31 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static androidx.appcompat.widget.C1216a c(Qk.F r18, io.sentry.android.replay.capture.f r19, int r20, int r21, boolean r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 679
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: rk.C4731c.c(Qk.F, io.sentry.android.replay.capture.f, int, int, boolean, boolean):androidx.appcompat.widget.a");
    }

    public static C3.h d(e0 e0Var, io.sentry.android.replay.capture.f fVar, int i10, boolean z5) {
        AbstractC0744z abstractC0744z;
        Object obj = null;
        if (AbstractC0722c.j(e0Var)) {
            return new C3.h(1, 12, null);
        }
        if (!(e0Var instanceof AbstractC0738t)) {
            if (!(e0Var instanceof F)) {
                throw new NoWhenBranchMatchedException();
            }
            C1216a c2 = c((F) e0Var, fVar, i10, 3, false, z5);
            AbstractC0744z abstractC0744z2 = (F) c2.f20477c;
            if (c2.f20476b) {
                abstractC0744z2 = AbstractC0722c.B(e0Var, abstractC0744z2);
            }
            return new C3.h(c2.f20475a, 12, abstractC0744z2);
        }
        boolean z6 = e0Var instanceof C4541f;
        AbstractC0738t abstractC0738t = (AbstractC0738t) e0Var;
        F f6 = abstractC0738t.f13055c;
        F f10 = abstractC0738t.f13054b;
        C1216a c4 = c(f10, fVar, i10, 1, z6, z5);
        C1216a c10 = c(abstractC0738t.f13055c, fVar, i10, 2, z6, z5);
        F f11 = (F) c10.f20477c;
        F f12 = (F) c4.f20477c;
        if (f12 != null || f11 != null) {
            if (!c4.f20476b) {
                F f13 = f12;
                if (!c10.f20476b) {
                    if (z6) {
                        F f14 = f12;
                        if (f12 == null) {
                            f14 = f10;
                        }
                        if (f11 != null) {
                            f6 = f11;
                        }
                        obj = new C4541f(f14, f6);
                    } else {
                        if (f12 == null) {
                            f13 = f10;
                        }
                        if (f11 != null) {
                            f6 = f11;
                        }
                        obj = C.a(f13, f6);
                    }
                }
            }
            if (f11 != null) {
                if (f12 == null) {
                    f12 = f11;
                }
                abstractC0744z = C.a(f12, f11);
            } else {
                Intrinsics.checkNotNull(f12);
                abstractC0744z = f12;
            }
            obj = AbstractC0722c.B(e0Var, abstractC0744z);
        }
        return new C3.h(c4.f20475a, 12, obj);
    }

    public AbstractC0744z a(InterfaceC4171a interfaceC4171a, InterfaceC1183b interfaceC1183b, boolean z5, Km.f fVar, EnumC3973b enumC3973b, C4747s c4747s, boolean z6, Function1 function1) {
        int collectionSizeOrDefault;
        C4746r c4746r = new C4746r(interfaceC1183b, z5, fVar, enumC3973b, false);
        AbstractC0744z abstractC0744z = (AbstractC0744z) function1.invoke(interfaceC4171a);
        Collection overriddenDescriptors = interfaceC4171a.k();
        Intrinsics.c(overriddenDescriptors, "overriddenDescriptors");
        Collection<InterfaceC1184c> collection = overriddenDescriptors;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(collection, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        for (InterfaceC1184c it : collection) {
            Intrinsics.c(it, "it");
            arrayList.add((AbstractC0744z) function1.invoke(it));
        }
        return b(c4746r, abstractC0744z, arrayList, c4747s, z6);
    }

    /* JADX WARN: Code restructure failed: missing block: B:233:0x0233, code lost:
    
        if (r0 == false) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x0238, code lost:
    
        if (r0 == false) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:239:0x0246, code lost:
    
        if (r13.compareTo(r14) <= 0) goto L154;
     */
    /* JADX WARN: Removed duplicated region for block: B:112:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x03a6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x03d7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02f5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x034e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public Qk.AbstractC0744z b(rk.C4746r r32, Qk.AbstractC0744z r33, java.util.List r34, rk.C4747s r35, boolean r36) {
        /*
            Method dump skipped, instructions count: 1039
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: rk.C4731c.b(rk.r, Qk.z, java.util.List, rk.s, boolean):Qk.z");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x030c A[EDGE_INSN: B:125:0x030c->B:126:0x030c BREAK  A[LOOP:3: B:114:0x02dc->B:123:0x0308], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0296 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02a1  */
    /* JADX WARN: Type inference failed for: r21v0, types: [rk.c] */
    /* JADX WARN: Type inference failed for: r3v3, types: [ak.b, ak.c, ak.j] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v6, types: [lk.a] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.ArrayList e(Km.f r22, java.util.Collection r23) {
        /*
            Method dump skipped, instructions count: 799
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: rk.C4731c.e(Km.f, java.util.Collection):java.util.ArrayList");
    }
}
