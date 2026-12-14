package e0;

import A.C0046o;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.jvm.functions.Function2;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import p0.C4557b;

/* renamed from: e0.k1, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC3121k1 {

    /* renamed from: a, reason: collision with root package name */
    public static final float f43666a = 16;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(t0.InterfaceC4837r r22, p0.C4557b r23, kotlin.jvm.functions.Function2 r24, kotlin.jvm.functions.Function2 r25, kotlin.jvm.functions.Function2 r26, int r27, long r28, long r30, I.p0 r32, p0.C4557b r33, h0.InterfaceC3500o r34, int r35, int r36) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e0.AbstractC3121k1.a(t0.r, p0.b, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, int, long, long, I.p0, p0.b, h0.o, int, int):void");
    }

    public static final void b(int i10, C4557b c4557b, C4557b c4557b2, Function2 function2, Function2 function22, I.p0 p0Var, Function2 function23, InterfaceC3500o interfaceC3500o, int i11) {
        int i12;
        C4557b c4557b3;
        I.p0 p0Var2;
        Function2 function24;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-975511942);
        if ((i11 & 6) == 0) {
            i12 = (c3507s.d(i10) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c3507s.h(c4557b) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            c4557b3 = c4557b2;
            i12 |= c3507s.h(c4557b3) ? 256 : 128;
        } else {
            c4557b3 = c4557b2;
        }
        if ((i11 & 3072) == 0) {
            i12 |= c3507s.h(function2) ? 2048 : 1024;
        }
        if ((i11 & 24576) == 0) {
            i12 |= c3507s.h(function22) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        }
        if ((196608 & i11) == 0) {
            p0Var2 = p0Var;
            i12 |= c3507s.f(p0Var2) ? 131072 : 65536;
        } else {
            p0Var2 = p0Var;
        }
        if ((1572864 & i11) == 0) {
            function24 = function23;
            i12 |= c3507s.h(function24) ? 1048576 : 524288;
        } else {
            function24 = function23;
        }
        if ((i12 & 599187) == 599186 && c3507s.z()) {
            c3507s.Q();
        } else {
            boolean z5 = ((i12 & 896) == 256) | ((i12 & 112) == 32) | ((i12 & 7168) == 2048) | ((458752 & i12) == 131072) | ((57344 & i12) == 16384) | ((i12 & 14) == 4) | ((3670016 & i12) == 1048576);
            Object K5 = c3507s.K();
            if (z5 || K5 == C3498n.f45850a) {
                C0046o c0046o = new C0046o(c4557b, function2, function22, i10, p0Var2, function24, c4557b3);
                c3507s.g0(c0046o);
                K5 = c0046o;
            }
            Q0.j0.b(null, (Function2) K5, c3507s, 0, 1);
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new D(i10, c4557b, c4557b2, function2, function22, p0Var, function23, i11);
        }
    }
}
