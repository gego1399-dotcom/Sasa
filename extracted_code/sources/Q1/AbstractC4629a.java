package q1;

import A0.Q;
import Em.X;
import Rj.InterfaceC0848d;
import android.content.Context;
import androidx.lifecycle.InterfaceC1337k;
import androidx.lifecycle.f0;
import androidx.lifecycle.i0;
import androidx.lifecycle.l0;
import androidx.lifecycle.m0;
import androidx.lifecycle.n0;
import com.adjust.sdk.Constants;
import com.huawei.hms.android.SystemUtils;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import h0.InterfaceC3500o;
import java.net.URI;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import nc.C4417u;
import r1.AbstractC4685b;
import r1.InterfaceC4684a;
import t0.InterfaceC4837r;
import t2.AbstractC4845c;
import ul.C5008b;
import wl.s0;

/* renamed from: q1.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC4629a {
    public static final C4636h a(Context context) {
        float f6 = context.getResources().getConfiguration().fontScale;
        float f10 = context.getResources().getDisplayMetrics().density;
        InterfaceC4684a a2 = AbstractC4685b.a(f6);
        if (a2 == null) {
            a2 = new u(f6);
        }
        return new C4636h(f10, f6, a2);
    }

    public static final InterfaceC4837r b(InterfaceC4837r interfaceC4837r, Q q5) {
        return androidx.compose.ui.graphics.a.c(interfaceC4837r, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, q5, 518143);
    }

    public static final InterfaceC4837r c(InterfaceC4837r interfaceC4837r) {
        return androidx.compose.ui.graphics.a.c(interfaceC4837r, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, null, 520191);
    }

    public static final boolean d(long j10, long j11) {
        return j10 == j11;
    }

    public static String e(String url) {
        String str;
        String host;
        Intrinsics.d(url, "url");
        try {
            URI uri = new URI(url);
            String scheme = uri.getScheme();
            if (scheme != null) {
                str = scheme.toLowerCase(Locale.ROOT);
                Intrinsics.c(str, "toLowerCase(...)");
            } else {
                str = null;
            }
            if ((!Intrinsics.areEqual(str, "http") && !Intrinsics.areEqual(str, Constants.SCHEME)) || (host = uri.getHost()) == null) {
                return SystemUtils.UNKNOWN;
            }
            String str2 = host.length() != 0 ? host : null;
            return str2 == null ? SystemUtils.UNKNOWN : str2;
        } catch (Exception unused) {
            return SystemUtils.UNKNOWN;
        }
    }

    public static final InterfaceC0848d f(SerialDescriptor serialDescriptor) {
        Intrinsics.d(serialDescriptor, "<this>");
        if (serialDescriptor instanceof C5008b) {
            return ((C5008b) serialDescriptor).f56450b;
        }
        if (serialDescriptor instanceof s0) {
            return f(((s0) serialDescriptor).f57246a);
        }
        return null;
    }

    public static final void g(SerialDescriptor descriptor, C4417u c4417u) {
        Intrinsics.d(c4417u, "<this>");
        Intrinsics.d(descriptor, "descriptor");
        InterfaceC0848d f6 = f(descriptor);
        if (f6 != null) {
            C4417u.c(c4417u, f6);
        }
    }

    public static String h(long j10) {
        int i10 = (int) (j10 >> 32);
        int i11 = (int) (j10 & 4294967295L);
        if (Float.intBitsToFloat(i10) == Float.intBitsToFloat(i11)) {
            return "CornerRadius.circular(" + AbstractC4635g.e(Float.intBitsToFloat(i10)) + ')';
        }
        return "CornerRadius.elliptical(" + AbstractC4635g.e(Float.intBitsToFloat(i10)) + ", " + AbstractC4635g.e(Float.intBitsToFloat(i11)) + ')';
    }

    public static final f0 i(InterfaceC0848d modelClass, n0 n0Var, String str, i0 i0Var, AbstractC4845c extras, InterfaceC3500o interfaceC3500o) {
        l0 g8;
        if (i0Var != null) {
            m0 store = n0Var.getViewModelStore();
            Intrinsics.d(store, "store");
            Intrinsics.d(extras, "extras");
            g8 = new l0(store, i0Var, extras);
        } else if (n0Var instanceof InterfaceC1337k) {
            m0 store2 = n0Var.getViewModelStore();
            i0 factory = ((InterfaceC1337k) n0Var).getDefaultViewModelProviderFactory();
            Intrinsics.d(store2, "store");
            Intrinsics.d(factory, "factory");
            Intrinsics.d(extras, "extras");
            g8 = new l0(store2, factory, extras);
        } else {
            g8 = io.sentry.util.g.g(n0Var, null, 6);
        }
        if (str != null) {
            return g8.a(modelClass, str);
        }
        Intrinsics.d(modelClass, "modelClass");
        X x10 = g8.f21734a;
        String u = modelClass.u();
        if (u != null) {
            return x10.h(modelClass, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(u));
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }
}
