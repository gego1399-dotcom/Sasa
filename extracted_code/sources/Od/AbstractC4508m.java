package od;

import Ad.Y;
import Ad.a0;
import Ad.b0;
import Ad.r0;
import O4.M;
import com.google.crypto.tink.shaded.protobuf.AbstractC2606a;
import com.google.crypto.tink.shaded.protobuf.AbstractC2615j;
import com.google.crypto.tink.shaded.protobuf.C2613h;
import com.google.crypto.tink.shaded.protobuf.F;
import g0.AbstractC3328c;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Logger;
import nc.C4419v;
import nc.J0;
import vd.C5055c;

/* renamed from: od.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4508m {

    /* renamed from: a, reason: collision with root package name */
    public static final Logger f53471a = Logger.getLogger(AbstractC4508m.class.getName());

    /* renamed from: b, reason: collision with root package name */
    public static final AtomicReference f53472b = new AtomicReference(new C4500e());

    /* renamed from: c, reason: collision with root package name */
    public static final ConcurrentHashMap f53473c = new ConcurrentHashMap();

    /* renamed from: d, reason: collision with root package name */
    public static final ConcurrentHashMap f53474d = new ConcurrentHashMap();

    /* renamed from: e, reason: collision with root package name */
    public static final ConcurrentHashMap f53475e;

    /* renamed from: f, reason: collision with root package name */
    public static final ConcurrentHashMap f53476f;

    static {
        new ConcurrentHashMap();
        f53475e = new ConcurrentHashMap();
        f53476f = new ConcurrentHashMap();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0051, code lost:
    
        r6 = (java.util.Map.Entry) r5.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0061, code lost:
    
        if (od.AbstractC4508m.f53476f.containsKey(r6.getKey()) == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0088, code lost:
    
        throw new java.security.GeneralSecurityException("Attempted to register a new key template " + ((java.lang.String) r6.getKey()) + " from an existing key manager of type " + r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0089, code lost:
    
        r4 = r5.entrySet().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0095, code lost:
    
        if (r4.hasNext() == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0097, code lost:
    
        r5 = (java.util.Map.Entry) r4.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00a7, code lost:
    
        if (od.AbstractC4508m.f53476f.containsKey(r5.getKey()) != false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00c6, code lost:
    
        throw new java.security.GeneralSecurityException("Attempted overwrite of a registered key template " + ((java.lang.String) r5.getKey()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0041, code lost:
    
        if (((od.C4500e) od.AbstractC4508m.f53472b.get()).f53457a.containsKey(r4) == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0043, code lost:
    
        r5 = r5.entrySet().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x004f, code lost:
    
        if (r5.hasNext() == false) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized void a(java.lang.String r4, java.util.Map r5, boolean r6) {
        /*
            java.lang.String r0 = "New keys are already disallowed for key type "
            java.lang.Class<od.m> r1 = od.AbstractC4508m.class
            monitor-enter(r1)
            if (r6 == 0) goto L31
            java.util.concurrent.ConcurrentHashMap r2 = od.AbstractC4508m.f53474d     // Catch: java.lang.Throwable -> L2e
            boolean r3 = r2.containsKey(r4)     // Catch: java.lang.Throwable -> L2e
            if (r3 == 0) goto L31
            java.lang.Object r2 = r2.get(r4)     // Catch: java.lang.Throwable -> L2e
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch: java.lang.Throwable -> L2e
            boolean r2 = r2.booleanValue()     // Catch: java.lang.Throwable -> L2e
            if (r2 == 0) goto L1c
            goto L31
        L1c:
            java.security.GeneralSecurityException r5 = new java.security.GeneralSecurityException     // Catch: java.lang.Throwable -> L2e
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2e
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L2e
            r6.append(r4)     // Catch: java.lang.Throwable -> L2e
            java.lang.String r4 = r6.toString()     // Catch: java.lang.Throwable -> L2e
            r5.<init>(r4)     // Catch: java.lang.Throwable -> L2e
            throw r5     // Catch: java.lang.Throwable -> L2e
        L2e:
            r4 = move-exception
            goto Lc7
        L31:
            if (r6 == 0) goto Lc9
            java.util.concurrent.atomic.AtomicReference r6 = od.AbstractC4508m.f53472b     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r6 = r6.get()     // Catch: java.lang.Throwable -> L2e
            od.e r6 = (od.C4500e) r6     // Catch: java.lang.Throwable -> L2e
            java.util.concurrent.ConcurrentHashMap r6 = r6.f53457a     // Catch: java.lang.Throwable -> L2e
            boolean r6 = r6.containsKey(r4)     // Catch: java.lang.Throwable -> L2e
            if (r6 == 0) goto L89
            java.util.Set r5 = r5.entrySet()     // Catch: java.lang.Throwable -> L2e
            java.util.Iterator r5 = r5.iterator()     // Catch: java.lang.Throwable -> L2e
        L4b:
            boolean r6 = r5.hasNext()     // Catch: java.lang.Throwable -> L2e
            if (r6 == 0) goto Lc9
            java.lang.Object r6 = r5.next()     // Catch: java.lang.Throwable -> L2e
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6     // Catch: java.lang.Throwable -> L2e
            java.util.concurrent.ConcurrentHashMap r0 = od.AbstractC4508m.f53476f     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r2 = r6.getKey()     // Catch: java.lang.Throwable -> L2e
            boolean r0 = r0.containsKey(r2)     // Catch: java.lang.Throwable -> L2e
            if (r0 == 0) goto L64
            goto L4b
        L64:
            java.security.GeneralSecurityException r5 = new java.security.GeneralSecurityException     // Catch: java.lang.Throwable -> L2e
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2e
            r0.<init>()     // Catch: java.lang.Throwable -> L2e
            java.lang.String r2 = "Attempted to register a new key template "
            r0.append(r2)     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r6 = r6.getKey()     // Catch: java.lang.Throwable -> L2e
            java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Throwable -> L2e
            r0.append(r6)     // Catch: java.lang.Throwable -> L2e
            java.lang.String r6 = " from an existing key manager of type "
            r0.append(r6)     // Catch: java.lang.Throwable -> L2e
            r0.append(r4)     // Catch: java.lang.Throwable -> L2e
            java.lang.String r4 = r0.toString()     // Catch: java.lang.Throwable -> L2e
            r5.<init>(r4)     // Catch: java.lang.Throwable -> L2e
            throw r5     // Catch: java.lang.Throwable -> L2e
        L89:
            java.util.Set r4 = r5.entrySet()     // Catch: java.lang.Throwable -> L2e
            java.util.Iterator r4 = r4.iterator()     // Catch: java.lang.Throwable -> L2e
        L91:
            boolean r5 = r4.hasNext()     // Catch: java.lang.Throwable -> L2e
            if (r5 == 0) goto Lc9
            java.lang.Object r5 = r4.next()     // Catch: java.lang.Throwable -> L2e
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5     // Catch: java.lang.Throwable -> L2e
            java.util.concurrent.ConcurrentHashMap r6 = od.AbstractC4508m.f53476f     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r0 = r5.getKey()     // Catch: java.lang.Throwable -> L2e
            boolean r6 = r6.containsKey(r0)     // Catch: java.lang.Throwable -> L2e
            if (r6 != 0) goto Laa
            goto L91
        Laa:
            java.security.GeneralSecurityException r4 = new java.security.GeneralSecurityException     // Catch: java.lang.Throwable -> L2e
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2e
            r6.<init>()     // Catch: java.lang.Throwable -> L2e
            java.lang.String r0 = "Attempted overwrite of a registered key template "
            r6.append(r0)     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r5 = r5.getKey()     // Catch: java.lang.Throwable -> L2e
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.Throwable -> L2e
            r6.append(r5)     // Catch: java.lang.Throwable -> L2e
            java.lang.String r5 = r6.toString()     // Catch: java.lang.Throwable -> L2e
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L2e
            throw r4     // Catch: java.lang.Throwable -> L2e
        Lc7:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L2e
            throw r4
        Lc9:
            monitor-exit(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: od.AbstractC4508m.a(java.lang.String, java.util.Map, boolean):void");
    }

    public static Object b(String str, AbstractC2615j abstractC2615j, Class cls) {
        C4500e c4500e = (C4500e) f53472b.get();
        c4500e.getClass();
        C4499d a2 = c4500e.a(str);
        Set keySet = ((Map) a2.f53455a.f11088b).keySet();
        M m = a2.f53455a;
        if (!keySet.contains(cls)) {
            StringBuilder sb2 = new StringBuilder("Primitive type ");
            sb2.append(cls.getName());
            sb2.append(" not supported by key manager of type ");
            sb2.append(m.getClass());
            sb2.append(", supported primitives: ");
            Set<Class> keySet2 = ((Map) m.f11088b).keySet();
            StringBuilder sb3 = new StringBuilder();
            boolean z5 = true;
            for (Class cls2 : keySet2) {
                if (!z5) {
                    sb3.append(", ");
                }
                sb3.append(cls2.getCanonicalName());
                z5 = false;
            }
            sb2.append(sb3.toString());
            throw new GeneralSecurityException(sb2.toString());
        }
        try {
            if (!((Map) m.f11088b).keySet().contains(cls) && !Void.class.equals(cls)) {
                throw new IllegalArgumentException("Given internalKeyMananger " + m.toString() + " does not support primitive class " + cls.getName());
            }
            try {
                AbstractC2606a h6 = m.h(abstractC2615j);
                if (Void.class.equals(cls)) {
                    throw new GeneralSecurityException("Cannot create a primitive for Void");
                }
                m.i(h6);
                return m.e(h6, cls);
            } catch (F e10) {
                throw new GeneralSecurityException("Failures parsing proto of type ".concat(((Class) m.f11087a).getName()), e10);
            }
        } catch (IllegalArgumentException e11) {
            throw new GeneralSecurityException("Primitive type not supported", e11);
        }
    }

    public static Object c(String str, byte[] bArr) {
        C2613h c2613h = AbstractC2615j.f32940b;
        return b(str, AbstractC2615j.r(0, bArr.length, bArr), InterfaceC4496a.class);
    }

    public static synchronized Y d(b0 b0Var) {
        Y o3;
        synchronized (AbstractC4508m.class) {
            M m = ((C4500e) f53472b.get()).a(b0Var.r()).f53455a;
            J0 j02 = new J0(m, (Class) m.f11089c);
            if (!((Boolean) f53474d.get(b0Var.r())).booleanValue()) {
                throw new GeneralSecurityException("newKey-operation not permitted for key type " + b0Var.r());
            }
            o3 = j02.o(b0Var.s());
        }
        return o3;
    }

    public static synchronized void e(M m, boolean z5) {
        synchronized (AbstractC4508m.class) {
            try {
                AtomicReference atomicReference = f53472b;
                C4500e c4500e = new C4500e((C4500e) atomicReference.get());
                c4500e.b(m);
                String d7 = m.d();
                a(d7, z5 ? m.f().t() : Collections.EMPTY_MAP, z5);
                if (!((C4500e) atomicReference.get()).f53457a.containsKey(d7)) {
                    f53473c.put(d7, new C4419v(8));
                    if (z5) {
                        f(d7, m.f().t());
                    }
                }
                f53474d.put(d7, Boolean.valueOf(z5));
                atomicReference.set(c4500e);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void f(String str, Map map) {
        r0 r0Var;
        for (Map.Entry entry : map.entrySet()) {
            String str2 = (String) entry.getKey();
            byte[] c2 = ((AbstractC2606a) ((C5055c) entry.getValue()).f56794a).c();
            int i10 = ((C5055c) entry.getValue()).f56795b;
            a0 t9 = b0.t();
            t9.c();
            b0.m((b0) t9.f32986b, str);
            C2613h r5 = AbstractC2615j.r(0, c2.length, c2);
            t9.c();
            b0.n((b0) t9.f32986b, r5);
            int d7 = AbstractC3328c.d(i10);
            if (d7 == 0) {
                r0Var = r0.TINK;
            } else if (d7 == 1) {
                r0Var = r0.LEGACY;
            } else if (d7 == 2) {
                r0Var = r0.RAW;
            } else {
                if (d7 != 3) {
                    throw new IllegalArgumentException("Unknown output prefix type");
                }
                r0Var = r0.CRUNCHY;
            }
            t9.c();
            b0.o((b0) t9.f32986b, r0Var);
            f53476f.put(str2, new C4502g((b0) t9.a()));
        }
    }

    public static synchronized void g(InterfaceC4507l interfaceC4507l) {
        synchronized (AbstractC4508m.class) {
            try {
                Class b7 = interfaceC4507l.b();
                ConcurrentHashMap concurrentHashMap = f53475e;
                if (concurrentHashMap.containsKey(b7)) {
                    InterfaceC4507l interfaceC4507l2 = (InterfaceC4507l) concurrentHashMap.get(b7);
                    if (!interfaceC4507l.getClass().getName().equals(interfaceC4507l2.getClass().getName())) {
                        f53471a.warning("Attempted overwrite of a registered PrimitiveWrapper for type " + b7);
                        throw new GeneralSecurityException("PrimitiveWrapper for primitive (" + b7.getName() + ") is already registered to be " + interfaceC4507l2.getClass().getName() + ", cannot be re-registered with " + interfaceC4507l.getClass().getName());
                    }
                }
                concurrentHashMap.put(b7, interfaceC4507l);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
