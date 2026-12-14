package com.fingerprintjs.android.fpjs_pro_internal;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.fingerprintjs.android.fpjs_pro_internal.P28427;
import com.fingerprintjs.android.fpjs_pro_internal.Y0;
import java.io.FileNotFoundException;
import java.lang.reflect.Method;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/az;", "Lcom/fingerprintjs/android/fpjs_pro_internal/Z0;", "b", "vD14832N6715"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class az implements Z0 {

    /* renamed from: b, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: c, reason: collision with root package name */
    public static final String f27926c = P28427.A0.f27335e.vD14832N6715();

    /* renamed from: a, reason: collision with root package name */
    public final String f27927a;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/az$vD14832N6715;", "", "", "component5", "Ljava/lang/String;", "vD14832N6715"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* renamed from: com.fingerprintjs.android.fpjs_pro_internal.az$vD14832N6715, reason: from kotlin metadata */
    public static final class Companion {

        /* renamed from: a, reason: collision with root package name */
        public static final long f27928a;

        /* renamed from: b, reason: collision with root package name */
        public static int f27929b;

        /* renamed from: c, reason: collision with root package name */
        public static int f27930c;

        /* renamed from: d, reason: collision with root package name */
        public static int f27931d;

        /* renamed from: e, reason: collision with root package name */
        public static int f27932e;

        /* renamed from: f, reason: collision with root package name */
        public static final byte[] f27933f = null;

        static {
            c();
            f27931d = 0;
            f27932e = 1;
            f27929b = 0;
            f27930c = 1;
            f27928a = -6907659608755725283L;
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public static void D8871(long j10, long j11) {
            f27929b = (f27930c + 51) % 128;
            long j12 = j10 ^ (j11 << 32);
            af.class.getField("a").get(null);
            f27930c = (f27929b + 77) % 128;
            try {
                Object[] objArr = {Long.valueOf(j12)};
                Object[] objArr2 = new Object[1];
                b(18199 - View.MeasureSpec.makeMeasureSpec(0, 0), "牥㕥ﱑꜣ渪ᄯ\ud8ff", objArr2);
                Method method = Long.class.getMethod((String) objArr2[0], Long.TYPE);
                method.setAccessible(true);
                Object invoke = method.invoke(null, objArr);
                Object obj = ae.class.getField("INSTANCE").get(null);
                Method method2 = ae.class.getMethod("D8871", null);
                method2.setAccessible(true);
                Object invoke2 = method2.invoke(obj, null);
                Object[] objArr3 = new Object[1];
                b(3697 - (ViewConfiguration.getFadingEdgeLength() >> 16), "爡籖滈", objArr3);
                Object[] objArr4 = {(String) objArr3[0], invoke};
                Object[] objArr5 = new Object[1];
                b(41999 - (ViewConfiguration.getEdgeSlop() >> 16), "牣황㩹", objArr5);
                Method method3 = Map.class.getMethod((String) objArr5[0], Object.class, Object.class);
                method3.setAccessible(true);
                method3.invoke(invoke2, objArr4);
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        }

        public static String a(byte b7, int i10, int i11) {
            int i12 = (i10 * 4) + 116;
            int i13 = i11 * 2;
            int i14 = (b7 * 2) + 4;
            byte[] bArr = new byte[i13 + 1];
            byte[] bArr2 = f27933f;
            int i15 = -1;
            if (bArr2 == null) {
                i14++;
                i12 = i14 + (-i12);
            }
            while (true) {
                i15++;
                bArr[i15] = (byte) i12;
                if (i15 == i13) {
                    return new String(bArr, 0);
                }
                byte b8 = bArr2[i14];
                i14++;
                i12 += -b8;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x01dd  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x01de  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static void b(int r28, java.lang.String r29, java.lang.Object[] r30) {
            /*
                Method dump skipped, instructions count: 493
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.az.Companion.b(int, java.lang.String, java.lang.Object[]):void");
        }

        public static void c() {
            f27933f = new byte[]{47, 121, 24, 35};
        }
    }

    public az(String str) {
        this.f27927a = str != null ? j0.f.i(str, "/", f27926c) : null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized N14263A23323 a(String str) {
        try {
            try {
                Object[] objArr = {0L, new X0(this, str), 1, null};
                Object e10 = am.e(853678683);
                if (e10 == null) {
                    e10 = am.c((char) (40619 - KeyEvent.keyCodeFromString("")), TextUtils.indexOf("", "", 0, 0) + 52, 221 - TextUtils.lastIndexOf("", '0', 0, 0), 991024125, "component5", new Class[]{Long.TYPE, Function0.class, Integer.TYPE, Object.class});
                }
                N14263A23323 D8871 = bk.D8871((N14263A23323) ((Method) e10).invoke(null, objArr));
                if (D8871 instanceof component8) {
                    return D8871;
                }
                if (D8871 instanceof setTopP6481) {
                    return new setTopP6481(((Throwable) ((setTopP6481) D8871).vD14832N6715) instanceof FileNotFoundException ? Y0.b.f27856a : Y0.a.f27855a);
                }
                throw new NoWhenBranchMatchedException();
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th2;
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    public final synchronized N14263A23323 b(String str, byte[] bArr) {
        Object[] objArr;
        Object e10;
        try {
            try {
                objArr = new Object[]{0L, new W0(this, str, bArr), 1, null};
                e10 = am.e(853678683);
                if (e10 == null) {
                    e10 = am.c((char) (40618 - ExpandableListView.getPackedPositionChild(0L)), Color.argb(0, 0, 0, 0) + 52, 222 - (ViewConfiguration.getJumpTapTimeout() >> 16), 991024125, "component5", new Class[]{Long.TYPE, Function0.class, Integer.TYPE, Object.class});
                }
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th2;
            }
        } catch (Throwable th3) {
            throw th3;
        }
        return (N14263A23323) ((Method) e10).invoke(null, objArr);
    }
}
