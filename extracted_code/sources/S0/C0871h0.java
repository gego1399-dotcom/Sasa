package S0;

import B.V0;
import android.net.Uri;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeCoordinator;
import com.google.android.gms.internal.measurement.AbstractC2135c0;
import com.google.android.gms.internal.measurement.AbstractC2245n0;
import com.google.android.gms.internal.measurement.AbstractC2332v8;
import com.google.android.gms.internal.measurement.AbstractC2339w5;
import com.google.android.gms.internal.measurement.B7;
import com.google.android.gms.internal.measurement.C2125b0;
import com.google.android.gms.internal.measurement.C2235m0;
import com.google.android.gms.internal.measurement.C2282q7;
import com.google.android.gms.internal.measurement.C2371z7;
import com.google.android.gms.internal.measurement.H7;
import com.google.android.gms.internal.measurement.L7;
import com.google.android.gms.internal.measurement.M2;
import com.google.android.gms.internal.measurement.O0;
import com.google.android.gms.internal.measurement.O7;
import com.google.android.gms.internal.measurement.P6;
import com.google.android.gms.internal.measurement.RunnableC2243m8;
import com.google.android.gms.internal.measurement.S7;
import com.google.android.gms.internal.measurement.i9;
import com.google.android.recaptcha.internal.I7;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4836q;
import t0.InterfaceC4835p;
import t0.InterfaceC4837r;
import y.C5247E;

/* renamed from: S0.h0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0871h0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14814a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f14815b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f14816c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f14817d;

    /* renamed from: e, reason: collision with root package name */
    public Object f14818e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f14819f;

    /* renamed from: g, reason: collision with root package name */
    public Object f14820g;

    /* renamed from: h, reason: collision with root package name */
    public Object f14821h;

    /* renamed from: i, reason: collision with root package name */
    public Object f14822i;

    /* renamed from: j, reason: collision with root package name */
    public final Object f14823j;

    /* renamed from: k, reason: collision with root package name */
    public Object f14824k;

    public C0871h0(String str, md.P p10, S7 s72, Executor executor, C2282q7 c2282q7, gd.o oVar, L7 l72) {
        this.f14814a = 2;
        this.f14822i = new Object();
        this.f14823j = new I7(26);
        this.f14824k = null;
        this.f14815b = str;
        this.f14816c = md.M.c(p10);
        this.f14817d = s72;
        this.f14818e = new md.Y(executor);
        this.f14819f = c2282q7;
        this.f14820g = oVar;
        this.f14821h = l72;
    }

    public static final void a(C0871h0 c0871h0, AbstractC4836q abstractC4836q, NodeCoordinator nodeCoordinator) {
        for (AbstractC4836q abstractC4836q2 = abstractC4836q.f55002e; abstractC4836q2 != null; abstractC4836q2 = abstractC4836q2.f55002e) {
            if (abstractC4836q2 == ((C0869g0) c0871h0.f14816c)) {
                LayoutNode v10 = ((LayoutNode) c0871h0.f14815b).v();
                nodeCoordinator.f20992r = v10 != null ? (androidx.compose.ui.node.a) v10.f20938E.f14817d : null;
                c0871h0.f14818e = nodeCoordinator;
                return;
            } else {
                if ((abstractC4836q2.f55000c & 2) != 0) {
                    return;
                }
                abstractC4836q2.J0(nodeCoordinator);
            }
        }
    }

    public static AbstractC4836q b(InterfaceC4835p interfaceC4835p, AbstractC4836q abstractC4836q) {
        AbstractC4836q abstractC4836q2;
        if (interfaceC4835p instanceof AbstractC0863d0) {
            abstractC4836q2 = ((AbstractC0863d0) interfaceC4835p).h();
            abstractC4836q2.f55000c = l0.f(abstractC4836q2);
        } else {
            C0862d c0862d = new C0862d();
            c0862d.f55000c = l0.d(interfaceC4835p);
            c0862d.f14782o = interfaceC4835p;
            c0862d.f14784q = new HashSet();
            abstractC4836q2 = c0862d;
        }
        if (abstractC4836q2.n) {
            P0.a.b("A ModifierNodeElement cannot return an already attached node from create() ");
        }
        abstractC4836q2.f55006i = true;
        AbstractC4836q abstractC4836q3 = abstractC4836q.f55003f;
        if (abstractC4836q3 != null) {
            abstractC4836q3.f55002e = abstractC4836q2;
            abstractC4836q2.f55003f = abstractC4836q3;
        }
        abstractC4836q.f55003f = abstractC4836q2;
        abstractC4836q2.f55002e = abstractC4836q;
        return abstractC4836q2;
    }

    public static AbstractC4836q c(AbstractC4836q abstractC4836q) {
        boolean z5 = abstractC4836q.n;
        if (z5) {
            C5247E c5247e = l0.f14860a;
            if (!z5) {
                P0.a.b("autoInvalidateRemovedNode called on unattached node");
            }
            l0.a(abstractC4836q, -1, 2);
            abstractC4836q.H0();
            abstractC4836q.B0();
        }
        AbstractC4836q abstractC4836q2 = abstractC4836q.f55003f;
        AbstractC4836q abstractC4836q3 = abstractC4836q.f55002e;
        if (abstractC4836q2 != null) {
            abstractC4836q2.f55002e = abstractC4836q3;
            abstractC4836q.f55003f = null;
        }
        if (abstractC4836q3 != null) {
            abstractC4836q3.f55003f = abstractC4836q2;
            abstractC4836q.f55002e = null;
        }
        Intrinsics.checkNotNull(abstractC4836q3);
        return abstractC4836q3;
    }

    public static void r(InterfaceC4835p interfaceC4835p, InterfaceC4835p interfaceC4835p2, AbstractC4836q abstractC4836q) {
        if ((interfaceC4835p instanceof AbstractC0863d0) && (interfaceC4835p2 instanceof AbstractC0863d0)) {
            Intrinsics.b(abstractC4836q, "null cannot be cast to non-null type T of androidx.compose.ui.node.NodeChainKt.updateUnsafe");
            ((AbstractC0863d0) interfaceC4835p2).i(abstractC4836q);
            if (abstractC4836q.n) {
                l0.c(abstractC4836q);
                return;
            } else {
                abstractC4836q.f55007j = true;
                return;
            }
        }
        if (!(abstractC4836q instanceof C0862d)) {
            P0.a.b("Unknown Modifier.Node type");
            return;
        }
        C0862d c0862d = (C0862d) abstractC4836q;
        if (c0862d.n) {
            c0862d.L0();
        }
        c0862d.f14782o = interfaceC4835p2;
        c0862d.f55000c = l0.d(interfaceC4835p2);
        if (c0862d.n) {
            c0862d.K0(false);
        }
        if (abstractC4836q.n) {
            l0.c(abstractC4836q);
        } else {
            abstractC4836q.f55007j = true;
        }
    }

    public Integer d() {
        return (Integer) this.f14816c;
    }

    public Double e() {
        return (Double) this.f14818e;
    }

    public Integer f() {
        return (Integer) this.f14821h;
    }

    public Boolean g() {
        return (Boolean) this.f14819f;
    }

    public Integer h() {
        return (Integer) this.f14820g;
    }

    public Integer i() {
        return (Integer) this.f14822i;
    }

    public Boolean j() {
        return (Boolean) this.f14824k;
    }

    public Integer k() {
        return (Integer) this.f14823j;
    }

    public Double l() {
        return (Double) this.f14815b;
    }

    public Double m() {
        return (Double) this.f14817d;
    }

    public boolean n(int i10) {
        return (i10 & ((AbstractC4836q) this.f14820g).f55001d) != 0;
    }

    public void o() {
        for (AbstractC4836q abstractC4836q = (AbstractC4836q) this.f14820g; abstractC4836q != null; abstractC4836q = abstractC4836q.f55003f) {
            abstractC4836q.G0();
            if (abstractC4836q.f55006i) {
                C5247E c5247e = l0.f14860a;
                if (!abstractC4836q.n) {
                    P0.a.b("autoInvalidateInsertedNode called on unattached node");
                }
                l0.a(abstractC4836q, -1, 1);
            }
            if (abstractC4836q.f55007j) {
                l0.c(abstractC4836q);
            }
            abstractC4836q.f55006i = false;
            abstractC4836q.f55007j = false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0193, code lost:
    
        r27 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0198, code lost:
    
        r25 = r22 + (r25 & r27);
        r22 = r11;
        r11 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01a2, code lost:
    
        if (r14 <= r7) goto L185;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01a4, code lost:
    
        if (r11 <= r15) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x01a6, code lost:
    
        r27 = r11;
        r28 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01b2, code lost:
    
        if (r0.c(r14 - 1, r27 - 1) == false) goto L186;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x01b4, code lost:
    
        r14 = r14 - 1;
        r11 = r27 - 1;
        r13 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x01bf, code lost:
    
        r20[r17 + r28] = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x01c3, code lost:
    
        if (r24 == 0) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x01c5, code lost:
    
        r11 = r19 - r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x01c7, code lost:
    
        if (r11 < r12) goto L182;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x01c9, code lost:
    
        if (r11 > r3) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x01cf, code lost:
    
        if (r16[r17 + r11] < r14) goto L184;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x01d1, code lost:
    
        r26[r33] = r14;
        r11 = 1;
        r26[1] = r27;
        r26[r32] = r22;
        r26[3] = r25;
        r26[4] = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0266, code lost:
    
        r13 = r28 + 2;
        r11 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x01bb, code lost:
    
        r27 = r11;
        r28 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0196, code lost:
    
        r27 = r33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x018f, code lost:
    
        r25 = r33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x017d, code lost:
    
        r11 = r20[(r13 + 1) + r17];
        r14 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0170, code lost:
    
        r24 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x017b, code lost:
    
        r24 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x026c, code lost:
    
        r3 = r3 + 1;
        r12 = r20;
        r11 = r21;
        r13 = r26;
        r14 = r29;
        r35 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0156, code lost:
    
        r11 = r33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00d2, code lost:
    
        if (r16[(r11 + 1) + r17] > r16[(r25 - 1) + r17]) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x014c, code lost:
    
        r26 = r13;
        r29 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0152, code lost:
    
        if ((r19 & 1) != 0) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0154, code lost:
    
        r11 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0158, code lost:
    
        r13 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0159, code lost:
    
        if (r13 > r3) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x015b, code lost:
    
        if (r13 == r12) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x015d, code lost:
    
        if (r13 == r3) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x015f, code lost:
    
        r24 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x016d, code lost:
    
        if (r20[(r13 + 1) + r17] >= r20[(r13 - 1) + r17]) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0172, code lost:
    
        r11 = r20[(r13 - 1) + r17];
        r14 = r11 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0184, code lost:
    
        r22 = r10 - ((r6 - r14) - r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x018a, code lost:
    
        if (r3 == 0) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x018c, code lost:
    
        r25 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0191, code lost:
    
        if (r14 != r11) goto L76;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void p(int r32, j0.e r33, j0.e r34, t0.AbstractC4836q r35, boolean r36) {
        /*
            Method dump skipped, instructions count: 962
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: S0.C0871h0.p(int, j0.e, j0.e, t0.q, boolean):void");
    }

    public void q() {
        androidx.compose.ui.node.b bVar;
        LayoutNode layoutNode = (LayoutNode) this.f14815b;
        NodeCoordinator nodeCoordinator = (androidx.compose.ui.node.a) this.f14817d;
        for (AbstractC4836q abstractC4836q = ((F0) this.f14819f).f55002e; abstractC4836q != null; abstractC4836q = abstractC4836q.f55002e) {
            C c2 = AbstractC0880o.c(abstractC4836q);
            if (c2 != null) {
                NodeCoordinator nodeCoordinator2 = abstractC4836q.f55005h;
                if (nodeCoordinator2 != null) {
                    androidx.compose.ui.node.b bVar2 = (androidx.compose.ui.node.b) nodeCoordinator2;
                    C c4 = bVar2.f21004R;
                    bVar2.r1(c2);
                    bVar = bVar2;
                    if (c4 != abstractC4836q) {
                        s0 s0Var = bVar2.f20989J;
                        bVar = bVar2;
                        if (s0Var != null) {
                            ((T0.D0) s0Var).invalidate();
                            bVar = bVar2;
                        }
                    }
                } else {
                    androidx.compose.ui.node.b bVar3 = new androidx.compose.ui.node.b(layoutNode, c2);
                    abstractC4836q.J0(bVar3);
                    bVar = bVar3;
                }
                nodeCoordinator.f20992r = bVar;
                bVar.f20991q = nodeCoordinator;
                nodeCoordinator = bVar;
            } else {
                abstractC4836q.J0(nodeCoordinator);
            }
        }
        LayoutNode v10 = layoutNode.v();
        nodeCoordinator.f20992r = v10 != null ? (androidx.compose.ui.node.a) v10.f20938E.f14817d : null;
        this.f14818e = nodeCoordinator;
    }

    public ListenableFuture s(P6 p62, Executor executor) {
        ListenableFuture listenableFuture;
        synchronized (this.f14822i) {
            ListenableFuture listenableFuture2 = (ListenableFuture) this.f14824k;
            if (listenableFuture2 != null && listenableFuture2.isDone()) {
                try {
                    md.M.a((ListenableFuture) this.f14824k);
                } catch (ExecutionException unused) {
                    this.f14824k = null;
                }
            }
            if (((ListenableFuture) this.f14824k) == null) {
                this.f14824k = md.M.c(((I7) this.f14823j).L(AbstractC2332v8.a(new O7(this, 0)), (md.Y) this.f14818e));
            }
            listenableFuture = (ListenableFuture) this.f14824k;
        }
        return ((I7) this.f14823j).L(AbstractC2332v8.a(new V0(this, listenableFuture, p62, executor, 28)), md.D.f51784a);
    }

    public com.google.android.gms.internal.measurement.M t(Uri uri) {
        S7 s72 = (S7) this.f14817d;
        String str = (String) this.f14815b;
        C2282q7 c2282q7 = (C2282q7) this.f14819f;
        try {
            try {
                L7 l72 = (L7) this.f14821h;
                StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 5);
                sb2.append("Read ");
                sb2.append(str);
                String sb3 = sb2.toString();
                l72.getClass();
                RunnableC2243m8 a2 = L7.a(sb3);
                try {
                    InputStream d7 = AbstractC2339w5.d(c2282q7.b(uri));
                    try {
                        AbstractC2245n0 a10 = ((C2235m0) ((O0) s72.f29969a.r(7))).a(d7, s72.f29970b);
                        if (d7 != null) {
                            d7.close();
                        }
                        a2.close();
                        return a10;
                    } finally {
                    }
                } catch (Throwable th2) {
                    try {
                        a2.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            } catch (FileNotFoundException e10) {
                i9 b7 = c2282q7.b(uri);
                if (((H7) b7.f30257a).b((Uri) b7.f30260d)) {
                    throw e10;
                }
                return s72.f29969a;
            }
        } catch (IOException e11) {
            throw Rj.J.U(c2282q7, uri, e11, str);
        }
    }

    public String toString() {
        switch (this.f14814a) {
            case 0:
                StringBuilder sb2 = new StringBuilder("[");
                AbstractC4836q abstractC4836q = (AbstractC4836q) this.f14820g;
                F0 f02 = (F0) this.f14819f;
                if (abstractC4836q == f02) {
                    sb2.append("]");
                } else {
                    while (true) {
                        if (abstractC4836q != null && abstractC4836q != f02) {
                            sb2.append(String.valueOf(abstractC4836q));
                            if (abstractC4836q.f55003f == f02) {
                                sb2.append("]");
                            } else {
                                sb2.append(",");
                                abstractC4836q = abstractC4836q.f55003f;
                            }
                        }
                    }
                }
                String sb3 = sb2.toString();
                Intrinsics.c(sb3, "toString(...)");
                return sb3;
            default:
                return super.toString();
        }
    }

    public void u(Uri uri, Object obj) {
        String str = (String) this.f14815b;
        C2282q7 c2282q7 = (C2282q7) this.f14819f;
        Uri build = uri.buildUpon().path(String.valueOf(uri.getPath()).concat(".tmp")).build();
        try {
            L7 l72 = (L7) this.f14821h;
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 6);
            sb2.append("Write ");
            sb2.append(str);
            String sb3 = sb2.toString();
            l72.getClass();
            RunnableC2243m8 a2 = L7.a(sb3);
            try {
                M2 m22 = new M2(2);
                try {
                    i9 b7 = c2282q7.b(build);
                    ArrayList c2 = b7.c(((H7) b7.f30257a).e((Uri) b7.f30260d));
                    new M2[]{m22}[0].c(c2);
                    OutputStream outputStream = (OutputStream) c2.get(0);
                    try {
                        com.google.android.gms.internal.measurement.M m = (com.google.android.gms.internal.measurement.M) obj;
                        m.getClass();
                        AbstractC2245n0 abstractC2245n0 = (AbstractC2245n0) m;
                        int l10 = abstractC2245n0.l();
                        boolean z5 = AbstractC2135c0.f30164b;
                        if (l10 > 4096) {
                            l10 = 4096;
                        }
                        C2125b0 c2125b0 = new C2125b0(outputStream, l10);
                        abstractC2245n0.d(c2125b0);
                        c2125b0.Q0();
                        if (((B7) m22.f29821c) == null) {
                            throw new C2371z7("Cannot sync underlying stream");
                        }
                        ((OutputStream) m22.f29820b).flush();
                        ((B7) m22.f29821c).f29609a.getFD().sync();
                        outputStream.close();
                        a2.close();
                        i9 b8 = c2282q7.b(build);
                        i9 b10 = c2282q7.b(uri);
                        H7 h72 = (H7) b8.f30257a;
                        if (h72 != ((H7) b10.f30257a)) {
                            throw new C2371z7("Cannot rename file across backends");
                        }
                        h72.g((Uri) b8.f30260d, (Uri) b10.f30260d);
                    } catch (Throwable th2) {
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                        }
                        throw th2;
                    }
                } catch (IOException e10) {
                    throw Rj.J.U(c2282q7, uri, e10, str);
                }
            } finally {
            }
        } catch (IOException e11) {
            i9 b11 = c2282q7.b(build);
            if (((H7) b11.f30257a).b((Uri) b11.f30260d)) {
                try {
                    i9 b12 = c2282q7.b(build);
                    ((H7) b12.f30257a).f((Uri) b12.f30260d);
                } catch (IOException e12) {
                    e11.addSuppressed(e12);
                }
            }
            throw e11;
        }
    }

    public C0871h0(Double d7, Integer num, Double d8, Double d10, Boolean bool, Integer num2, Integer num3, Integer num4, Integer num5, Boolean bool2) {
        this.f14814a = 1;
        this.f14815b = d7;
        this.f14816c = num;
        this.f14817d = d8;
        this.f14818e = d10;
        this.f14819f = bool;
        this.f14820g = num2;
        this.f14821h = num3;
        this.f14822i = num4;
        this.f14823j = num5;
        this.f14824k = bool2;
    }

    public C0871h0(LayoutNode layoutNode) {
        this.f14814a = 0;
        this.f14815b = layoutNode;
        C0869g0 c0869g0 = new C0869g0();
        c0869g0.f55001d = -1;
        this.f14816c = c0869g0;
        androidx.compose.ui.node.a aVar = new androidx.compose.ui.node.a(layoutNode);
        this.f14817d = aVar;
        this.f14818e = aVar;
        F0 f02 = aVar.f21001R;
        this.f14819f = f02;
        this.f14820g = f02;
        this.f14823j = new j0.e(new InterfaceC4837r[16]);
    }
}
