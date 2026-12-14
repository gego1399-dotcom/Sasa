package q1;

import S0.C0872i;
import android.content.Context;
import h0.C3507s;
import h0.InterfaceC3500o;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import o2.C4479d;
import ug.C4926a;
import ug.C4935g;
import ug.C4945q;
import xj.C5218b;

/* loaded from: classes3.dex */
public abstract class s {
    public static final long a(float f6, float f10) {
        return (Float.floatToRawIntBits(f10) & 4294967295L) | (Float.floatToRawIntBits(f6) << 32);
    }

    public static void b(int i10, InterfaceC3500o interfaceC3500o, int i11, C0872i c0872i) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.g0(Integer.valueOf(i10));
        c3507s.b(Integer.valueOf(i11), c0872i);
    }

    public static final float c(float f6) {
        float intBitsToFloat = Float.intBitsToFloat(((int) ((Float.floatToRawIntBits(f6) & 8589934591L) / 3)) + 709952852);
        float f10 = intBitsToFloat - ((intBitsToFloat - (f6 / (intBitsToFloat * intBitsToFloat))) * 0.33333334f);
        return f10 - ((f10 - (f6 / (f10 * f10))) * 0.33333334f);
    }

    public static C4945q d(List list) {
        return new C4945q((C4935g) list.get(0), (C4926a) list.get(1));
    }

    public static final long e(long j10) {
        float intBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32)) / 2.0f;
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L)) / 2.0f;
        return (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
    }

    public static final String f(Context context, boolean z5, C4479d c4479d) {
        Intrinsics.d(context, "context");
        C5218b g8 = kotlin.collections.o.g();
        g8.addAll(xa.b.f57504a);
        Set set = (Set) c4479d.f53358b;
        if (set != null) {
            g8.addAll(set);
        }
        return v.h.d(context, kotlin.collections.o.a(g8), z5);
    }

    public static final float g(float f6, float f10, float f11) {
        return (f11 * f10) + ((1 - f11) * f6);
    }

    public static final int h(float f6, int i10, int i11) {
        return i10 + ((int) Math.round((i11 - i10) * f6));
    }

    public static final void i(v.j jVar, Context context, C4479d c4479d) {
        Intrinsics.d(context, "context");
        jVar.f56537a.setPackage(f(context, true, c4479d));
    }

    public static final void j(v.j jVar, Context context, C4479d c4479d) {
        Intrinsics.d(context, "context");
        jVar.f56537a.setPackage(f(context, false, c4479d));
    }

    public static final long k(long j10) {
        return (Float.floatToRawIntBits((int) (j10 & 4294967295L)) & 4294967295L) | (Float.floatToRawIntBits((int) (j10 >> 32)) << 32);
    }
}
