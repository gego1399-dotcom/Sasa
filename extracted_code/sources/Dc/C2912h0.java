package dc;

import Ak.C0111h;
import Gl.InterfaceC0408e;
import Mk.C0604d;
import Rj.InterfaceC0848d;
import a4.C1123a;
import android.widget.EditText;
import com.google.common.util.concurrent.ListenableFuture;
import com.huawei.hms.android.SystemUtils;
import de.C2954e;
import de.C2957h;
import de.C2963n;
import dl.C3056n;
import dl.C3058o;
import f1.InterfaceC3250d;
import fk.C3318b;
import gk.AbstractC3410e;
import i3.C3667c;
import ib.C3736o;
import ib.C3740s;
import ib.C3744w;
import ib.EnumC3711A;
import ib.EnumC3718H;
import ib.EnumC3719I;
import j2.C3903a;
import j2.C3911i;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.ref.ReferenceQueue;
import java.lang.reflect.Method;
import java.net.SocketTimeoutException;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import md.InterfaceC4249z;
import nf.C4430a;
import o2.C4479d;
import pi.AbstractC4599j;
import q8.AbstractC4648a;
import r4.InterfaceC4698d;
import r4.InterfaceC4699e;
import rh.C4724c;
import rh.InterfaceC4723b;
import rh.InterfaceC4725d;
import rk.C4745q;
import sk.C4809e;
import ti.C4887a;
import tj.AbstractC4888a;
import wk.InterfaceC5126e;
import wl.C5151g0;
import wl.InterfaceC5153h0;
import xi.InterfaceC5216g;
import y.C5278v;
import zk.C5431b;

/* renamed from: dc.h0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2912h0 implements be.u, ge.g, InterfaceC3250d, InterfaceC4723b, InterfaceC4249z, InterfaceC4699e, InterfaceC0408e, Mk.e, InterfaceC5126e, InterfaceC5153h0, InterfaceC5216g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42118a;

    /* renamed from: b, reason: collision with root package name */
    public Object f42119b;

    /* renamed from: c, reason: collision with root package name */
    public Object f42120c;

    public /* synthetic */ C2912h0(int i10, Object obj, Object obj2) {
        this.f42118a = i10;
        this.f42120c = obj;
        this.f42119b = obj2;
    }

    public void A(Long l10) {
        this.f42119b = l10;
    }

    public Triple B(int i10) {
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        boolean z5 = false;
        while (i10 != -1) {
            uk.J j10 = (uk.J) ((uk.K) this.f42120c).f56040b.get(i10);
            String str = (String) ((uk.L) this.f42119b).f56046b.get(j10.f56033d);
            uk.I i11 = j10.f56034e;
            Intrinsics.checkNotNull(i11);
            int ordinal = i11.ordinal();
            if (ordinal == 0) {
                linkedList2.addFirst(str);
            } else if (ordinal == 1) {
                linkedList.addFirst(str);
            } else if (ordinal == 2) {
                linkedList2.addFirst(str);
                z5 = true;
            }
            i10 = j10.f56032c;
        }
        return new Triple(linkedList, linkedList2, Boolean.valueOf(z5));
    }

    @Override // wl.InterfaceC5153h0
    public Object a(InterfaceC0848d interfaceC0848d, ArrayList arrayList) {
        int collectionSizeOrDefault;
        Object m66constructorimpl;
        Object putIfAbsent;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f42120c;
        Class A9 = A2.k.A(interfaceC0848d);
        Object obj = concurrentHashMap.get(A9);
        if (obj == null && (putIfAbsent = concurrentHashMap.putIfAbsent(A9, (obj = new C5151g0()))) != null) {
            obj = putIfAbsent;
        }
        C5151g0 c5151g0 = (C5151g0) obj;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10);
        ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new wl.O((Rj.y) it.next()));
        }
        ConcurrentHashMap concurrentHashMap2 = c5151g0.f57204a;
        Object obj2 = concurrentHashMap2.get(arrayList2);
        if (obj2 == null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                m66constructorimpl = Result.m66constructorimpl((KSerializer) ((Function2) this.f42119b).invoke(interfaceC0848d, arrayList));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
            }
            Result m65boximpl = Result.m65boximpl(m66constructorimpl);
            Object putIfAbsent2 = concurrentHashMap2.putIfAbsent(arrayList2, m65boximpl);
            obj2 = putIfAbsent2 == null ? m65boximpl : putIfAbsent2;
        }
        Intrinsics.c(obj2, "getOrPut(...)");
        return ((Result) obj2).getValue();
    }

    @Override // f1.InterfaceC3250d
    public int b(int i10) {
        CharSequence charSequence = (CharSequence) this.f42119b;
        do {
            i10 = ((C0111h) this.f42120c).u(i10);
            if (i10 == -1 || i10 == charSequence.length()) {
                return -1;
            }
        } while (Character.isWhitespace(charSequence.charAt(i10)));
        return i10;
    }

    @Override // r4.InterfaceC4699e
    public void c(InterfaceC4698d interfaceC4698d) {
        AbstractC4599j.b(interfaceC4698d, (Object[]) this.f42120c);
    }

    @Override // md.InterfaceC4249z
    public ListenableFuture call() {
        md.F f6 = (md.F) this.f42119b;
        int i10 = md.F.f51790e;
        if (f6.compareAndSet(md.E.f51786a, md.E.f51788c)) {
            return ((InterfaceC4249z) this.f42120c).call();
        }
        md.N n = md.N.f51801h;
        return n != null ? n : new md.N();
    }

    @Override // f1.InterfaceC3250d
    public int d(int i10) {
        do {
            i10 = ((C0111h) this.f42120c).v(i10);
            if (i10 == -1) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.f42119b).charAt(i10)));
        return i10;
    }

    @Override // r4.InterfaceC4699e
    public String e() {
        return (String) this.f42119b;
    }

    @Override // f1.InterfaceC3250d
    public int f(int i10) {
        do {
            i10 = ((C0111h) this.f42120c).u(i10);
            if (i10 == -1) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.f42119b).charAt(i10 - 1)));
        return i10;
    }

    @Override // wk.InterfaceC5126e
    public boolean g(int i10) {
        return ((Boolean) B(i10).getThird()).booleanValue();
    }

    @Override // wj.InterfaceC5121a
    public Object get() {
        switch (this.f42118a) {
            case 16:
                C1123a c1123a = (C1123a) this.f42119b;
                V9.h hVar = new V9.h();
                L8.a aVar = (L8.a) ((ie.i) this.f42120c).get();
                c1123a.getClass();
                return new V9.d(hVar, aVar);
            default:
                U9.b supportedSchemesRepository = (U9.b) ((C4724c) this.f42119b).f54621a;
                O8.a resourceProvider = (O8.a) ((InterfaceC4725d) this.f42120c).get();
                Intrinsics.d(supportedSchemesRepository, "supportedSchemesRepository");
                Intrinsics.d(resourceProvider, "resourceProvider");
                D7.c cVar = new D7.c(resourceProvider);
                A.s0 s0Var = new A.s0(17, resourceProvider);
                new Tc.e(28);
                Y.i iVar = new Y.i();
                iVar.f18534a = supportedSchemesRepository;
                iVar.f18535b = resourceProvider;
                return new D7.a(cVar, s0Var, iVar);
        }
    }

    @Override // wk.InterfaceC5126e
    public String getString(int i10) {
        String str = (String) ((uk.L) this.f42119b).f56046b.get(i10);
        Intrinsics.c(str, "strings.getString(index)");
        return str;
    }

    @Override // ge.g
    public boolean h(Object obj) {
        de.I i10 = (de.I) obj;
        C2957h c2957h = (C2957h) this.f42120c;
        i10.getClass();
        C2957h c2957h2 = i10.f42351b;
        if (((List) this.f42119b).contains(Long.valueOf(i10.f42350a))) {
            return false;
        }
        return c2957h2.t(c2957h) || c2957h.t(c2957h2);
    }

    @Override // Gl.InterfaceC0408e
    public void i(Kl.j jVar, IOException iOException) {
        Object obj;
        C3056n c3056n = (C3056n) this.f42120c;
        c3056n.getClass();
        if (C3056n.f43014g.get(c3056n) instanceof C3058o) {
            return;
        }
        Result.Companion companion = Result.INSTANCE;
        Bi.d request = (Bi.d) this.f42119b;
        if (iOException instanceof si.f) {
            Throwable cause = iOException.getCause();
            if (cause != null) {
                iOException = cause;
            }
        } else if (iOException instanceof SocketTimeoutException) {
            String message = iOException.getMessage();
            if (message == null || !StringsKt.w1(message, "connect", true)) {
                iOException = ui.N.a(request, iOException);
            } else {
                Am.b bVar = ui.N.f55875a;
                Intrinsics.d(request, "request");
                StringBuilder sb2 = new StringBuilder("Connect timeout has expired [url=");
                sb2.append(request.f2043a);
                sb2.append(", connect_timeout=");
                ui.L l10 = (ui.L) request.a();
                if (l10 == null || (obj = l10.f55872b) == null) {
                    obj = SystemUtils.UNKNOWN;
                }
                sb2.append(obj);
                sb2.append(" ms]");
                iOException = new C4887a(sb2.toString(), iOException);
            }
        }
        c3056n.resumeWith(Result.m66constructorimpl(ResultKt.createFailure(iOException)));
    }

    @Override // wk.InterfaceC5126e
    public String j(int i10) {
        Triple B10 = B(i10);
        List list = (List) B10.f50801a;
        String T7 = CollectionsKt.T((List) B10.f50802b, ".", null, null, null, 62);
        if (list.isEmpty()) {
            return T7;
        }
        return CollectionsKt.T(list, "/", null, null, null, 62) + '/' + T7;
    }

    @Override // Mk.e
    public C0604d k(C5431b classId) {
        Intrinsics.d(classId, "classId");
        C3318b c3318b = (C3318b) this.f42119b;
        C4809e c4809e = (C4809e) this.f42120c;
        Intrinsics.d(c4809e.c().f10374c, "<this>");
        fk.c c2 = AbstractC4648a.c(c3318b, classId, yk.f.f58555g);
        if (c2 == null) {
            return null;
        }
        Intrinsics.areEqual(AbstractC3410e.a(c2.f44780a), classId);
        return c4809e.f(c2);
    }

    @Override // Gl.InterfaceC0408e
    public void l(Kl.j jVar, Gl.I i10) {
        if (jVar.f9321o) {
            return;
        }
        ((C3056n) this.f42120c).resumeWith(Result.m66constructorimpl(i10));
    }

    @Override // xi.InterfaceC5216g, Ul.a
    public void log(String message) {
        C4479d c4479d = (C4479d) this.f42119b;
        Intrinsics.d(message, "message");
        Method method = (Method) this.f42120c;
        if (method == null) {
            c4479d.log(message);
            return;
        }
        try {
            method.invoke(null, "Ktor Client", message);
        } catch (Throwable unused) {
            c4479d.log(message);
        }
    }

    @Override // f1.InterfaceC3250d
    public int m(int i10) {
        do {
            i10 = ((C0111h) this.f42120c).v(i10);
            if (i10 == -1 || i10 == 0) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.f42119b).charAt(i10 - 1)));
        return i10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a7, code lost:
    
        r1.f55243b = java.lang.Integer.parseInt(r3.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b7, code lost:
    
        throw new tj.b("invalid payload");
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00e8, code lost:
    
        if (r0.isNull(0) == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00ea, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00ec, code lost:
    
        if (r0 == null) goto L61;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void n(java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 416
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dc.C2912h0.n(java.lang.String):void");
    }

    public void o(byte[] bArr) {
        C4745q c4745q = (C4745q) this.f42119b;
        if (c4745q == null) {
            throw new RuntimeException("got binary data when not reconstructing a packet");
        }
        ((ArrayList) c4745q.f54677c).add(bArr);
        int size = ((ArrayList) c4745q.f54677c).size();
        tj.e eVar = (tj.e) c4745q.f54676b;
        if (size == eVar.f55246e) {
            ArrayList arrayList = (ArrayList) c4745q.f54677c;
            byte[][] bArr2 = (byte[][]) arrayList.toArray(new byte[arrayList.size()][]);
            Logger logger = AbstractC4888a.f55239a;
            eVar.f55245d = AbstractC4888a.b(eVar.f55245d, bArr2);
            eVar.f55246e = -1;
            c4745q.f54676b = null;
            c4745q.f54677c = new ArrayList();
        } else {
            eVar = null;
        }
        if (eVar != null) {
            this.f42119b = null;
            lj.f fVar = (lj.f) this.f42120c;
            if (fVar != null) {
                fVar.f51490a.a("packet", eVar);
            }
        }
    }

    @Override // be.u
    public void p(String str, String str2) {
        ((C2963n) this.f42120c).f42415b.m(((de.M) this.f42119b).c(de.p.c(str, str2)));
    }

    public hi.i q() {
        hi.i iVar = new hi.i();
        Long l10 = (Long) this.f42119b;
        if (l10 == null) {
            throw new IllegalStateException("Nonnull field \"textureId\" is null.");
        }
        iVar.f46407a = l10;
        Long l11 = (Long) this.f42120c;
        if (l11 == null) {
            throw new IllegalStateException("Nonnull field \"position\" is null.");
        }
        iVar.f46408b = l11;
        return iVar;
    }

    public C3736o r() {
        return new C3736o((C3740s) this.f42119b, (EnumC3711A) this.f42120c);
    }

    public C3744w s() {
        return new C3744w((EnumC3719I) this.f42119b, (EnumC3718H) this.f42120c);
    }

    public void t() {
        String str = (String) this.f42119b;
        if (((FileChannel) this.f42120c) != null) {
            return;
        }
        try {
            File file = new File(str);
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            FileChannel channel = new FileOutputStream(file).getChannel();
            this.f42120c = channel;
            if (channel != null) {
                channel.lock();
            }
        } catch (Throwable th2) {
            FileChannel fileChannel = (FileChannel) this.f42120c;
            if (fileChannel != null) {
                fileChannel.close();
            }
            this.f42120c = null;
            throw new IllegalStateException(A.B.m("Unable to lock file: '", str, "'."), th2);
        }
    }

    public String toString() {
        switch (this.f42118a) {
            case 17:
                return ((InterfaceC4249z) this.f42120c).toString();
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004f A[Catch: Exception -> 0x0029, CancellationException -> 0x002b, TryCatch #2 {CancellationException -> 0x002b, Exception -> 0x0029, blocks: (B:10:0x0025, B:11:0x0049, B:13:0x004f, B:16:0x0052, B:18:0x0056, B:20:0x0060, B:21:0x0065, B:25:0x0038), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0052 A[Catch: Exception -> 0x0029, CancellationException -> 0x002b, TryCatch #2 {CancellationException -> 0x002b, Exception -> 0x0029, blocks: (B:10:0x0025, B:11:0x0049, B:13:0x004f, B:16:0x0052, B:18:0x0056, B:20:0x0060, B:21:0x0065, B:25:0x0038), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object u(com.checkout.components.insight.data.dto.Events r5, Cj.c r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof u8.C4911d
            if (r0 == 0) goto L13
            r0 = r6
            u8.d r0 = (u8.C4911d) r0
            int r1 = r0.f55407l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f55407l = r1
            goto L18
        L13:
            u8.d r0 = new u8.d
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f55405j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f55407l
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            kotlin.ResultKt.a(r6)     // Catch: java.lang.Exception -> L29 java.util.concurrent.CancellationException -> L2b
            goto L49
        L29:
            r5 = move-exception
            goto L66
        L2b:
            r5 = move-exception
            goto L6c
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            kotlin.ResultKt.a(r6)
            java.lang.Object r6 = r4.f42119b     // Catch: java.lang.Exception -> L29 java.util.concurrent.CancellationException -> L2b
            E8.a r6 = (E8.a) r6     // Catch: java.lang.Exception -> L29 java.util.concurrent.CancellationException -> L2b
            java.lang.Object r2 = r4.f42120c     // Catch: java.lang.Exception -> L29 java.util.concurrent.CancellationException -> L2b
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Exception -> L29 java.util.concurrent.CancellationException -> L2b
            r0.f55407l = r3     // Catch: java.lang.Exception -> L29 java.util.concurrent.CancellationException -> L2b
            java.lang.Object r6 = r6.a(r2, r5, r0)     // Catch: java.lang.Exception -> L29 java.util.concurrent.CancellationException -> L2b
            if (r6 != r1) goto L49
            return r1
        L49:
            D8.c r6 = (D8.c) r6     // Catch: java.lang.Exception -> L29 java.util.concurrent.CancellationException -> L2b
            boolean r5 = r6 instanceof D8.b     // Catch: java.lang.Exception -> L29 java.util.concurrent.CancellationException -> L2b
            if (r5 == 0) goto L52
            v8.h r5 = v8.h.f56683a     // Catch: java.lang.Exception -> L29 java.util.concurrent.CancellationException -> L2b
            return r5
        L52:
            boolean r5 = r6 instanceof D8.a     // Catch: java.lang.Exception -> L29 java.util.concurrent.CancellationException -> L2b
            if (r5 == 0) goto L60
            v8.j r5 = new v8.j     // Catch: java.lang.Exception -> L29 java.util.concurrent.CancellationException -> L2b
            D8.a r6 = (D8.a) r6     // Catch: java.lang.Exception -> L29 java.util.concurrent.CancellationException -> L2b
            int r6 = r6.f3411a     // Catch: java.lang.Exception -> L29 java.util.concurrent.CancellationException -> L2b
            r5.<init>(r6)     // Catch: java.lang.Exception -> L29 java.util.concurrent.CancellationException -> L2b
            return r5
        L60:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException     // Catch: java.lang.Exception -> L29 java.util.concurrent.CancellationException -> L2b
            r5.<init>()     // Catch: java.lang.Exception -> L29 java.util.concurrent.CancellationException -> L2b
            throw r5     // Catch: java.lang.Exception -> L29 java.util.concurrent.CancellationException -> L2b
        L66:
            v8.i r6 = new v8.i
            r6.<init>(r5)
            return r6
        L6c:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: dc.C2912h0.u(com.checkout.components.insight.data.dto.Events, Cj.c):java.lang.Object");
    }

    public void v(EnumC3718H enumC3718H) {
        this.f42120c = enumC3718H;
    }

    public void w(EnumC3719I enumC3719I) {
        this.f42119b = enumC3719I;
    }

    public void x(Long l10) {
        this.f42120c = l10;
    }

    public void y(C3740s c3740s) {
        this.f42119b = c3740s;
    }

    public void z() {
        this.f42120c = EnumC3711A.f47016a;
    }

    public /* synthetic */ C2912h0(int i10, Object obj, Object obj2, boolean z5) {
        this.f42118a = i10;
        this.f42119b = obj;
        this.f42120c = obj2;
    }

    public /* synthetic */ C2912h0(int i10, boolean z5) {
        this.f42118a = i10;
    }

    public C2912h0(int i10) {
        this.f42118a = i10;
        switch (i10) {
            case 6:
                this.f42119b = new ie.i(16);
                this.f42120c = new C5278v(16);
                break;
            default:
                this.f42119b = new ConcurrentHashMap(16, 0.75f, 10);
                this.f42120c = new ReferenceQueue();
                break;
        }
    }

    public C2912h0(E8.a sendLogsUseCase, String publicKey) {
        this.f42118a = 26;
        Intrinsics.d(sendLogsUseCase, "sendLogsUseCase");
        Intrinsics.d(publicKey, "publicKey");
        this.f42119b = sendLogsUseCase;
        this.f42120c = publicKey;
    }

    public C2912h0(C2910g0 c2910g0) {
        this.f42118a = 0;
        this.f42120c = c2910g0;
        this.f42119b = new HandlerC2887F(c2910g0.f42098a.getMainLooper(), new P6.g(2, this));
    }

    public C2912h0(C4430a c4430a, C4724c c4724c, InterfaceC4725d interfaceC4725d) {
        this.f42118a = 21;
        this.f42119b = c4724c;
        this.f42120c = interfaceC4725d;
    }

    public C2912h0(uk.L strings, uk.K qualifiedNames) {
        this.f42118a = 27;
        Intrinsics.d(strings, "strings");
        Intrinsics.d(qualifiedNames, "qualifiedNames");
        this.f42119b = strings;
        this.f42120c = qualifiedNames;
    }

    public C2912h0(String query, Object[] objArr) {
        this.f42118a = 22;
        Intrinsics.d(query, "query");
        this.f42119b = query;
        this.f42120c = objArr;
    }

    public C2912h0(Bi.d requestData, C3056n c3056n) {
        this.f42118a = 23;
        Intrinsics.d(requestData, "requestData");
        this.f42119b = requestData;
        this.f42120c = c3056n;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2912h0(String query, int i10) {
        this(query, (Object[]) null);
        this.f42118a = i10;
        switch (i10) {
            case 22:
                Intrinsics.d(query, "query");
                break;
            default:
                Intrinsics.d(query, "filename");
                this.f42119b = query.concat(".lck");
                break;
        }
    }

    public C2912h0(C2954e c2954e) {
        this.f42118a = 12;
        this.f42119b = c2954e.f42379b;
        this.f42120c = c2954e.b("EventRaiser");
    }

    public C2912h0(Class cls, C4479d c4479d) {
        Method method;
        this.f42118a = 29;
        this.f42119b = c4479d;
        try {
            method = cls.getDeclaredMethod("i", String.class, String.class);
        } catch (Throwable unused) {
            method = null;
        }
        this.f42120c = method;
    }

    public C2912h0(A8.a aVar) {
        this.f42118a = 20;
        this.f42119b = aVar;
        this.f42120c = new ArrayList();
    }

    public C2912h0(Function2 function2) {
        this.f42118a = 28;
        this.f42119b = function2;
        this.f42120c = new ConcurrentHashMap();
    }

    public C2912h0(EditText editText) {
        this.f42118a = 14;
        this.f42119b = editText;
        C3911i c3911i = new C3911i(editText);
        this.f42120c = c3911i;
        editText.addTextChangedListener(c3911i);
        if (C3903a.f49748b == null) {
            synchronized (C3903a.f49747a) {
                try {
                    if (C3903a.f49748b == null) {
                        C3903a c3903a = new C3903a();
                        try {
                            C3903a.f49749c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, C3903a.class.getClassLoader());
                        } catch (Throwable unused) {
                        }
                        C3903a.f49748b = c3903a;
                    }
                } finally {
                }
            }
        }
        editText.setEditableFactory(C3903a.f49748b);
    }

    public C2912h0(boolean z5, List list, C2957h c2957h) {
        this.f42118a = 3;
        this.f42119b = list;
        this.f42120c = c2957h;
    }

    public C2912h0(C3667c c3667c) {
        this.f42118a = 9;
        this.f42120c = c3667c;
    }
}
