package G2;

import A.B;
import C2.AbstractC0209b;
import android.database.SQLException;
import android.os.ConditionVariable;
import hd.S;
import java.io.File;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.TreeSet;

/* loaded from: classes3.dex */
public final class w implements b {

    /* renamed from: j, reason: collision with root package name */
    public static final HashSet f5537j = new HashSet();

    /* renamed from: a, reason: collision with root package name */
    public final File f5538a;

    /* renamed from: b, reason: collision with root package name */
    public final t f5539b;

    /* renamed from: c, reason: collision with root package name */
    public final A8.a f5540c;

    /* renamed from: d, reason: collision with root package name */
    public final h f5541d;

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f5542e;

    /* renamed from: f, reason: collision with root package name */
    public final Random f5543f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f5544g;

    /* renamed from: h, reason: collision with root package name */
    public long f5545h;

    /* renamed from: i, reason: collision with root package name */
    public a f5546i;

    public w(File file, t tVar, E2.c cVar) {
        boolean add;
        A8.a aVar = new A8.a(cVar, file);
        h hVar = cVar != null ? new h(cVar) : null;
        synchronized (w.class) {
            add = f5537j.add(file.getAbsoluteFile());
        }
        if (!add) {
            throw new IllegalStateException("Another SimpleCache instance uses the folder: " + file);
        }
        this.f5538a = file;
        this.f5539b = tVar;
        this.f5540c = aVar;
        this.f5541d = hVar;
        this.f5542e = new HashMap();
        this.f5543f = new Random();
        this.f5544g = true;
        this.f5545h = -1L;
        ConditionVariable conditionVariable = new ConditionVariable();
        new v(this, conditionVariable).start();
        conditionVariable.block();
    }

    public static void a(w wVar) {
        long j10;
        h hVar = wVar.f5541d;
        A8.a aVar = wVar.f5540c;
        File file = wVar.f5538a;
        if (!file.exists()) {
            try {
                e(file);
            } catch (a e10) {
                wVar.f5546i = e10;
                return;
            }
        }
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            String str = "Failed to list cache directory files: " + file;
            AbstractC0209b.c("SimpleCache", str);
            wVar.f5546i = new a(str);
            return;
        }
        int length = listFiles.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                j10 = -1;
                break;
            }
            File file2 = listFiles[i10];
            String name = file2.getName();
            if (name.endsWith(".uid")) {
                try {
                    j10 = Long.parseLong(name.substring(0, name.indexOf(46)), 16);
                    break;
                } catch (NumberFormatException unused) {
                    AbstractC0209b.c("SimpleCache", "Malformed UID file: " + file2);
                    file2.delete();
                }
            }
            i10++;
        }
        wVar.f5545h = j10;
        if (j10 == -1) {
            try {
                wVar.f5545h = f(file);
            } catch (IOException e11) {
                String str2 = "Failed to create cache UID: " + file;
                AbstractC0209b.d("SimpleCache", str2, e11);
                wVar.f5546i = new a(str2, e11);
                return;
            }
        }
        try {
            aVar.I(wVar.f5545h);
            if (hVar != null) {
                hVar.c(wVar.f5545h);
                HashMap b7 = hVar.b();
                wVar.k(file, true, listFiles, b7);
                hVar.d(b7.keySet());
            } else {
                wVar.k(file, true, listFiles, null);
            }
            cc.i it = S.A(((HashMap) aVar.f691c).keySet()).iterator();
            while (it.hasNext()) {
                aVar.O((String) it.next());
            }
            try {
                aVar.X();
            } catch (IOException e12) {
                AbstractC0209b.d("SimpleCache", "Storing index file failed", e12);
            }
        } catch (IOException e13) {
            String str3 = "Failed to initialize cache indices: " + file;
            AbstractC0209b.d("SimpleCache", str3, e13);
            wVar.f5546i = new a(str3, e13);
        }
    }

    public static void e(File file) {
        if (file.mkdirs() || file.isDirectory()) {
            return;
        }
        String str = "Failed to create cache directory: " + file;
        AbstractC0209b.c("SimpleCache", str);
        throw new a(str);
    }

    public static long f(File file) {
        long nextLong = new SecureRandom().nextLong();
        long abs = nextLong == Long.MIN_VALUE ? 0L : Math.abs(nextLong);
        File file2 = new File(file, j0.f.h(Long.toString(abs, 16), ".uid"));
        if (file2.createNewFile()) {
            return abs;
        }
        throw new IOException("Failed to create UID file: " + file2);
    }

    public final void b(x xVar) {
        String str = xVar.f5500a;
        this.f5540c.E(str).f5520c.add(xVar);
        ArrayList arrayList = (ArrayList) this.f5542e.get(str);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((t) arrayList.get(size)).b(this, xVar);
            }
        }
        this.f5539b.b(this, xVar);
    }

    public final synchronized void c(String str, h hVar) {
        d();
        A8.a aVar = this.f5540c;
        n E10 = aVar.E(str);
        r rVar = E10.f5522e;
        r b7 = rVar.b(hVar);
        E10.f5522e = b7;
        if (!b7.equals(rVar)) {
            ((p) aVar.f695g).d(E10);
        }
        try {
            this.f5540c.X();
        } catch (IOException e10) {
            throw new a(e10);
        }
    }

    public final synchronized void d() {
        a aVar = this.f5546i;
        if (aVar != null) {
            throw aVar;
        }
    }

    public final synchronized long g(String str, long j10, long j11) {
        long j12;
        long j13 = j11 == -1 ? Long.MAX_VALUE : j10 + j11;
        long j14 = j13 >= 0 ? j13 : Long.MAX_VALUE;
        long j15 = j10;
        j12 = 0;
        while (j15 < j14) {
            long h6 = h(str, j15, j14 - j15);
            if (h6 > 0) {
                j12 += h6;
            } else {
                h6 = -h6;
            }
            j15 += h6;
        }
        return j12;
    }

    public final synchronized long h(String str, long j10, long j11) {
        n C9;
        if (j11 == -1) {
            j11 = Long.MAX_VALUE;
        }
        C9 = this.f5540c.C(str);
        return C9 != null ? C9.a(j10, j11) : -j11;
    }

    public final synchronized TreeSet i(String str) {
        TreeSet treeSet;
        try {
            n C9 = this.f5540c.C(str);
            if (C9 != null && !C9.f5520c.isEmpty()) {
                treeSet = new TreeSet((Collection) C9.f5520c);
            }
            treeSet = new TreeSet();
        } catch (Throwable th2) {
            throw th2;
        }
        return treeSet;
    }

    public final synchronized r j(String str) {
        n C9;
        C9 = this.f5540c.C(str);
        return C9 != null ? C9.f5522e : r.f5528c;
    }

    public final void k(File file, boolean z5, File[] fileArr, Map map) {
        long j10;
        long j11;
        if (fileArr == null || fileArr.length == 0) {
            if (z5) {
                return;
            }
            file.delete();
            return;
        }
        for (File file2 : fileArr) {
            String name = file2.getName();
            if (z5 && name.indexOf(46) == -1) {
                k(file2, false, file2.listFiles(), map);
            } else if (!z5 || (!name.startsWith("cached_content_index.exi") && !name.endsWith(".uid"))) {
                g gVar = map != null ? (g) map.remove(name) : null;
                if (gVar != null) {
                    j10 = gVar.f5494a;
                    j11 = gVar.f5495b;
                } else {
                    j10 = -1;
                    j11 = -9223372036854775807L;
                }
                x b7 = x.b(file2, j10, j11, this.f5540c);
                if (b7 != null) {
                    b(b7);
                } else {
                    file2.delete();
                }
            }
        }
    }

    public final synchronized void l(x xVar) {
        n C9 = this.f5540c.C(xVar.f5500a);
        C9.getClass();
        long j10 = xVar.f5501b;
        ArrayList arrayList = C9.f5521d;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            if (((m) arrayList.get(i10)).f5516a == j10) {
                arrayList.remove(i10);
                this.f5540c.O(C9.f5519b);
                notifyAll();
            }
        }
        throw new IllegalStateException();
    }

    public final synchronized void m(String str) {
        Iterator it = i(str).iterator();
        while (it.hasNext()) {
            n((j) it.next());
        }
    }

    public final void n(j jVar) {
        String str = jVar.f5500a;
        long j10 = jVar.f5502c;
        File file = jVar.f5504e;
        A8.a aVar = this.f5540c;
        n C9 = aVar.C(str);
        if (C9 == null || !C9.f5520c.remove(jVar)) {
            return;
        }
        if (file != null) {
            file.delete();
        }
        h hVar = this.f5541d;
        if (hVar != null) {
            file.getClass();
            String name = file.getName();
            try {
                ((String) hVar.f5498b).getClass();
                try {
                    ((E2.b) hVar.f5497a).getWritableDatabase().delete((String) hVar.f5498b, "name = ?", new String[]{name});
                } catch (SQLException e10) {
                    throw new E2.a(e10);
                }
            } catch (IOException unused) {
                B.v("Failed to remove file index entry for: ", name, "SimpleCache");
            }
        }
        aVar.O(C9.f5519b);
        ArrayList arrayList = (ArrayList) this.f5542e.get(jVar.f5500a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                t tVar = (t) arrayList.get(size);
                tVar.f5532b.remove(jVar);
                tVar.f5533c -= j10;
            }
        }
        t tVar2 = this.f5539b;
        tVar2.f5532b.remove(jVar);
        tVar2.f5533c -= j10;
    }

    public final void o() {
        ArrayList arrayList = new ArrayList();
        Iterator it = Collections.unmodifiableCollection(((HashMap) this.f5540c.f691c).values()).iterator();
        while (it.hasNext()) {
            Iterator it2 = ((n) it.next()).f5520c.iterator();
            while (it2.hasNext()) {
                j jVar = (j) it2.next();
                File file = jVar.f5504e;
                file.getClass();
                if (file.length() != jVar.f5502c) {
                    arrayList.add(jVar);
                }
            }
        }
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            n((j) arrayList.get(i10));
        }
    }

    public final synchronized x p(String str, long j10, long j11) {
        long j12;
        x b7;
        int i10;
        d();
        n C9 = this.f5540c.C(str);
        if (C9 != null) {
            j12 = j10;
            while (true) {
                b7 = C9.b(j12, j11);
                if (!b7.f5503d) {
                    break;
                }
                File file = b7.f5504e;
                file.getClass();
                if (file.length() == b7.f5502c) {
                    break;
                }
                o();
            }
        } else {
            j12 = j10;
            b7 = new x(str, j12, j11, -9223372036854775807L, null);
        }
        if (b7.f5503d) {
            return q(str, b7);
        }
        n E10 = this.f5540c.E(str);
        long j13 = b7.f5502c;
        ArrayList arrayList = E10.f5521d;
        while (i10 < arrayList.size()) {
            m mVar = (m) arrayList.get(i10);
            long j14 = mVar.f5516a;
            if (j14 <= j12) {
                long j15 = mVar.f5517b;
                i10 = (j15 != -1 && j14 + j15 <= j12) ? i10 + 1 : 0;
                return null;
            }
            if (j13 != -1 && j12 + j13 <= j14) {
            }
            return null;
        }
        arrayList.add(new m(j12, j13));
        return b7;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final G2.x q(java.lang.String r20, G2.x r21) {
        /*
            r19 = this;
            r0 = r19
            r1 = r21
            long r2 = r1.f5502c
            java.io.File r4 = r1.f5504e
            boolean r5 = r0.f5544g
            if (r5 != 0) goto Ld
            return r1
        Ld:
            r4.getClass()
            java.lang.String r7 = r4.getName()
            long r8 = r1.f5502c
            long r14 = java.lang.System.currentTimeMillis()
            r5 = 1
            G2.h r6 = r0.f5541d
            if (r6 == 0) goto L2e
            r10 = r14
            r6.e(r7, r8, r10)     // Catch: java.io.IOException -> L24
            goto L2c
        L24:
            r14 = r10
            java.lang.String r6 = "SimpleCache"
            java.lang.String r7 = "Failed to update index with new touch timestamp."
            C2.AbstractC0209b.g(r6, r7)
        L2c:
            r6 = 0
            goto L2f
        L2e:
            r6 = r5
        L2f:
            A8.a r7 = r0.f5540c
            r8 = r20
            G2.n r7 = r7.C(r8)
            r7.getClass()
            java.util.TreeSet r8 = r7.f5520c
            boolean r9 = r8.remove(r1)
            P4.y.x(r9)
            r4.getClass()
            if (r6 == 0) goto L7b
            java.io.File r10 = r4.getParentFile()
            r10.getClass()
            long r12 = r1.f5501b
            int r11 = r7.f5518a
            java.io.File r6 = G2.x.c(r10, r11, r12, r14)
            boolean r7 = r4.renameTo(r6)
            if (r7 == 0) goto L60
            r18 = r6
            goto L7d
        L60:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r9 = "Failed to rename "
            r7.<init>(r9)
            r7.append(r4)
            java.lang.String r9 = " to "
            r7.append(r9)
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            java.lang.String r7 = "CachedContent"
            C2.AbstractC0209b.g(r7, r6)
        L7b:
            r18 = r4
        L7d:
            boolean r4 = r1.f5503d
            P4.y.x(r4)
            G2.x r10 = new G2.x
            java.lang.String r11 = r1.f5500a
            long r12 = r1.f5501b
            r16 = r14
            long r14 = r1.f5502c
            r10.<init>(r11, r12, r14, r16, r18)
            r8.add(r10)
            java.util.HashMap r4 = r0.f5542e
            java.lang.String r6 = r1.f5500a
            java.lang.Object r4 = r4.get(r6)
            java.util.ArrayList r4 = (java.util.ArrayList) r4
            if (r4 == 0) goto Lbb
            int r6 = r4.size()
            int r6 = r6 - r5
        La3:
            if (r6 < 0) goto Lbb
            java.lang.Object r5 = r4.get(r6)
            G2.t r5 = (G2.t) r5
            java.util.TreeSet r7 = r5.f5532b
            r7.remove(r1)
            long r7 = r5.f5533c
            long r7 = r7 - r2
            r5.f5533c = r7
            r5.b(r0, r10)
            int r6 = r6 + (-1)
            goto La3
        Lbb:
            G2.t r4 = r0.f5539b
            java.util.TreeSet r5 = r4.f5532b
            r5.remove(r1)
            long r5 = r4.f5533c
            long r5 = r5 - r2
            r4.f5533c = r5
            r4.b(r0, r10)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: G2.w.q(java.lang.String, G2.x):G2.x");
    }
}
