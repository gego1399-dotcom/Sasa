package X3;

import A.K;
import B.V0;
import Rh.C;
import V3.W;
import android.os.Bundle;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.y;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.w;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.p;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import r0.m;
import ul.j;
import ul.k;

/* loaded from: classes3.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static final i f18241a = new i(true, 5);

    /* renamed from: b, reason: collision with root package name */
    public static final i f18242b = new i(true, 1);

    /* renamed from: c, reason: collision with root package name */
    public static final i f18243c = new i(false, 3);

    /* renamed from: d, reason: collision with root package name */
    public static final i f18244d = new i(true, 2);

    /* renamed from: e, reason: collision with root package name */
    public static final i f18245e = new i(true, 4);

    /* renamed from: f, reason: collision with root package name */
    public static final i f18246f = new i(true, 6);

    /* renamed from: g, reason: collision with root package name */
    public static final i f18247g = new i(false, 7);

    /* renamed from: h, reason: collision with root package name */
    public static final a f18248h;

    /* renamed from: i, reason: collision with root package name */
    public static final a f18249i;

    static {
        boolean z5 = true;
        f18248h = new a(z5, 1);
        f18249i = new a(z5, 0);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00b2, code lost:
    
        if (r9 == null) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final V3.W a(kotlinx.serialization.descriptors.SerialDescriptor r8, java.util.Map r9) {
        /*
            Method dump skipped, instructions count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X3.d.a(kotlinx.serialization.descriptors.SerialDescriptor, java.util.Map):V3.W");
    }

    public static final Object b(KSerializer kSerializer, Bundle bundle, LinkedHashMap linkedHashMap) {
        Intrinsics.d(kSerializer, "<this>");
        return kSerializer.deserialize(new e(bundle, linkedHashMap));
    }

    public static final int c(KSerializer kSerializer) {
        int hashCode = kSerializer.getDescriptor().h().hashCode();
        int d7 = kSerializer.getDescriptor().d();
        for (int i10 = 0; i10 < d7; i10++) {
            hashCode = (hashCode * 31) + kSerializer.getDescriptor().e(i10).hashCode();
        }
        return hashCode;
    }

    public static final String d(Object route, LinkedHashMap linkedHashMap) {
        Intrinsics.d(route, "route");
        KSerializer i10 = m.i(w.f50902a.b(route.getClass()));
        f fVar = new f(i10, linkedHashMap);
        i10.serialize(fVar, route);
        Map y6 = y.y(fVar.f18257f);
        V0 v02 = new V0(i10);
        K k10 = new K(1, y6, v02);
        int d7 = i10.getDescriptor().d();
        for (int i11 = 0; i11 < d7; i11++) {
            String e10 = i10.getDescriptor().e(i11);
            W w6 = (W) linkedHashMap.get(e10);
            if (w6 == null) {
                throw new IllegalStateException(C.i(']', "Cannot locate NavType for argument [", e10).toString());
            }
            k10.invoke(Integer.valueOf(i11), e10, w6);
        }
        return ((String) v02.f1077b) + ((String) v02.f1078c) + ((String) v02.f1079d);
    }

    public static final Class e(SerialDescriptor serialDescriptor) {
        String k12 = p.k1(serialDescriptor.h(), "?", "");
        try {
            return Class.forName(k12);
        } catch (ClassNotFoundException unused) {
            if (StringsKt.w1(k12, ".", false)) {
                return Class.forName(new Regex("(\\.+)(?!.*\\.)").d(k12, "\\$"));
            }
            throw new IllegalArgumentException("Cannot find class with name \"" + serialDescriptor.h() + "\". Ensure that the serialName for this argument is the default fully qualified name");
        }
    }

    public static final boolean f(SerialDescriptor serialDescriptor) {
        Intrinsics.d(serialDescriptor, "<this>");
        return Intrinsics.areEqual(serialDescriptor.l(), k.f56473k) && serialDescriptor.isInline() && serialDescriptor.d() == 1;
    }

    public static final int g(SerialDescriptor serialDescriptor) {
        String k12 = p.k1(serialDescriptor.h(), "?", "");
        if (Intrinsics.areEqual(serialDescriptor.l(), j.f56472k)) {
            return serialDescriptor.b() ? 21 : 20;
        }
        if (Intrinsics.areEqual(k12, "kotlin.Int")) {
            return serialDescriptor.b() ? 2 : 1;
        }
        if (Intrinsics.areEqual(k12, "kotlin.Boolean")) {
            return serialDescriptor.b() ? 4 : 3;
        }
        if (Intrinsics.areEqual(k12, "kotlin.Double")) {
            return serialDescriptor.b() ? 6 : 5;
        }
        if (Intrinsics.areEqual(k12, "kotlin.Double")) {
            return 5;
        }
        if (Intrinsics.areEqual(k12, "kotlin.Float")) {
            return serialDescriptor.b() ? 8 : 7;
        }
        if (Intrinsics.areEqual(k12, "kotlin.Long")) {
            return serialDescriptor.b() ? 10 : 9;
        }
        if (Intrinsics.areEqual(k12, "kotlin.String")) {
            return serialDescriptor.b() ? 12 : 11;
        }
        if (Intrinsics.areEqual(k12, "kotlin.IntArray")) {
            return 13;
        }
        if (Intrinsics.areEqual(k12, "kotlin.DoubleArray")) {
            return 15;
        }
        if (Intrinsics.areEqual(k12, "kotlin.BooleanArray")) {
            return 14;
        }
        if (Intrinsics.areEqual(k12, "kotlin.FloatArray")) {
            return 16;
        }
        if (Intrinsics.areEqual(k12, "kotlin.LongArray")) {
            return 17;
        }
        if (Intrinsics.areEqual(k12, "kotlin.Array")) {
            return 18;
        }
        return p.m1(k12, "kotlin.collections.ArrayList", false) ? 19 : 22;
    }

    public static final String h(String str, String str2, String str3, String str4) {
        return C.u(j0.f.p("Route ", str3, " could not find any NavType for argument ", str, " of type "), str2, " - typeMap received was ", str4);
    }
}
