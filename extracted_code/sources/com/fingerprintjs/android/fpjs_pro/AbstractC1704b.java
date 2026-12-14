package com.fingerprintjs.android.fpjs_pro;

import Ak.C0111h;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.internal.J;
import com.google.android.gms.internal.measurement.AbstractC2135c0;
import com.google.android.gms.internal.measurement.C2290r6;
import com.google.android.gms.internal.measurement.InterfaceC2344x0;
import com.google.protobuf.AbstractC2680t;
import com.huawei.hms.maps.utils.LogM;
import com.huawei.hms.support.log.HMSLog;
import dc.AbstractC2931r0;
import dl.C3031a0;
import dl.InterfaceC3053l0;
import dl.w0;
import g0.AbstractC3328c;
import java.util.Random;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: com.fingerprintjs.android.fpjs_pro.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC1704b {
    public static int[] _values() {
        return AbstractC3328c.e(9);
    }

    public static /* synthetic */ int a(Object obj) {
        if (obj instanceof String) {
            return 2;
        }
        if (obj instanceof Boolean) {
            return 1;
        }
        if (obj instanceof Long) {
            return 3;
        }
        if (obj instanceof Double) {
            return 4;
        }
        throw new AssertionError("invalid tag type: ".concat(String.valueOf(obj.getClass())));
    }

    public static int b() {
        return new Random().nextInt();
    }

    public static int c(int i10, int i11, int i12) {
        return AbstractC2135c0.n0(i10) + i11 + i12;
    }

    public static int d(int i10, int i11, int i12, int i13) {
        return ((i10 - i11) - i12) % i13;
    }

    public static int e(W9.p pVar, int i10, int i11) {
        return (pVar.hashCode() + i10) * i11;
    }

    public static InterfaceC2344x0 f(InterfaceC2344x0 interfaceC2344x0) {
        int size = interfaceC2344x0.size();
        return interfaceC2344x0.h(size + size);
    }

    public static String g(String str, int i10, String str2, String str3) {
        StringBuilder sb2 = new StringBuilder(i10);
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
        return sb2.toString();
    }

    public static void h(int i10, int i11) {
        new StringBuilder(i10);
        AbstractC2931r0.c(i11);
    }

    public static void i(int i10, String str, String str2) {
        HMSLog.i(str2, str + i10);
    }

    public static void j(RemoteException remoteException, StringBuilder sb2, String str) {
        sb2.append(remoteException.toString());
        LogM.e(str, sb2.toString());
    }

    public static /* synthetic */ void k(InterfaceC2344x0 interfaceC2344x0) {
        if (interfaceC2344x0 != null) {
            throw new ClassCastException();
        }
    }

    public static void l(StringBuilder sb2, String str, String str2) {
        sb2.append(str);
        Log.e(str2, sb2.toString());
    }

    public static /* synthetic */ void m(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, w0 w0Var, C3031a0 c3031a0, InterfaceC3053l0 interfaceC3053l0) {
        while (!atomicReferenceFieldUpdater.compareAndSet(w0Var, c3031a0, interfaceC3053l0) && atomicReferenceFieldUpdater.get(w0Var) == c3031a0) {
        }
    }

    public static /* synthetic */ boolean n(AtomicReference atomicReference, J j10) {
        while (!atomicReference.compareAndSet(null, j10)) {
            if (atomicReference.get() != null) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean o(AtomicReferenceArray atomicReferenceArray, C2290r6 c2290r6) {
        while (!atomicReferenceArray.compareAndSet(2, null, c2290r6)) {
            if (atomicReferenceArray.get(2) != null) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean p(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, fl.i iVar, il.s sVar, fl.q qVar) {
        while (!atomicReferenceFieldUpdater.compareAndSet(iVar, sVar, qVar)) {
            if (atomicReferenceFieldUpdater.get(iVar) != sVar) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean q(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, fl.i iVar, il.s sVar, il.s sVar2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(iVar, sVar, sVar2)) {
            if (atomicReferenceFieldUpdater.get(iVar) != sVar) {
                return false;
            }
        }
        return true;
    }

    public static int r(int i10, int i11, int i12) {
        return C0111h.c0(i10) + i11 + i12;
    }

    public static int s(int i10, int i11, int i12, int i13) {
        return AbstractC2135c0.n0(i10) + i11 + i12 + i13;
    }

    public static void t(RemoteException remoteException, StringBuilder sb2, String str) {
        sb2.append(remoteException.toString());
        LogM.d(str, sb2.toString());
    }

    public static int u(int i10, int i11, int i12, int i13) {
        return ((i10 + i11) - i12) + i13;
    }

    public static int v(int i10, int i11, int i12, int i13) {
        return C0111h.c0(i10) + i11 + i12 + i13;
    }

    public static int w(int i10, int i11, int i12, int i13) {
        return AbstractC2680t.F0(i10) + i11 + i12 + i13;
    }

    public static /* synthetic */ String x(int i10) {
        switch (i10) {
            case 1:
                return "AZTEC";
            case 2:
                return "CODABAR";
            case 3:
                return "CODE_39";
            case 4:
                return "CODE_93";
            case 5:
                return "CODE_128";
            case 6:
                return "DATA_MATRIX";
            case 7:
                return "EAN_8";
            case 8:
                return "EAN_13";
            case 9:
                return "ITF";
            case 10:
                return "MAXICODE";
            case 11:
                return "PDF_417";
            case 12:
                return "QR_CODE";
            case 13:
                return "RSS_14";
            case 14:
                return "RSS_EXPANDED";
            case 15:
                return "UPC_A";
            case 16:
                return "UPC_E";
            case 17:
                return "UPC_EAN_EXTENSION";
            default:
                return "null";
        }
    }
}
