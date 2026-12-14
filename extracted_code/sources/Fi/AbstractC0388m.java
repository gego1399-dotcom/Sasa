package Fi;

import R1.AbstractC0752d0;
import android.content.Context;
import android.content.IntentFilter;
import android.net.Uri;
import android.view.MenuItem;
import java.io.File;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.util.LinkedHashMap;
import java.util.List;
import javax.crypto.AEADBadTagException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import l.LayoutInflaterFactory2C4082A;
import qd.AbstractC4660e;
import y.U;

/* renamed from: Fi.m, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC0388m implements I6.r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5234a;

    /* renamed from: b, reason: collision with root package name */
    public Object f5235b;

    /* renamed from: c, reason: collision with root package name */
    public Object f5236c;

    public AbstractC0388m(Sh.h hVar, String str) {
        this.f5234a = 3;
        this.f5236c = hVar;
        this.f5235b = str;
    }

    public static byte[] n(byte[] bArr, ByteBuffer byteBuffer) {
        int length = bArr.length % 16 == 0 ? bArr.length : (bArr.length + 16) - (bArr.length % 16);
        int remaining = byteBuffer.remaining();
        int i10 = remaining % 16;
        int i11 = (i10 == 0 ? remaining : (remaining + 16) - i10) + length;
        ByteBuffer order = ByteBuffer.allocate(i11 + 16).order(ByteOrder.LITTLE_ENDIAN);
        order.put(bArr);
        order.position(length);
        order.put(byteBuffer);
        order.position(i11);
        order.putLong(bArr.length);
        order.putLong(remaining);
        return order.array();
    }

    @Override // I6.r
    public I6.q R0(I6.w wVar) {
        Context context = (Context) this.f5235b;
        Class cls = (Class) this.f5236c;
        return new J6.d(context, wVar.a(File.class, cls), wVar.a(Uri.class, cls), cls);
    }

    public void c() {
        Y2.a aVar = (Y2.a) this.f5235b;
        if (aVar != null) {
            try {
                ((LayoutInflaterFactory2C4082A) this.f5236c).f50993k.unregisterReceiver(aVar);
            } catch (IllegalArgumentException unused) {
            }
            this.f5235b = null;
        }
    }

    public abstract IntentFilter d();

    public byte[] e(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2) {
        if (byteBuffer.remaining() < 16) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        int position = byteBuffer.position();
        byte[] bArr3 = new byte[16];
        byteBuffer.position(byteBuffer.limit() - 16);
        byteBuffer.get(bArr3);
        byteBuffer.position(position);
        byteBuffer.limit(byteBuffer.limit() - 16);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        try {
            byte[] bArr4 = new byte[32];
            ((AbstractC0752d0) this.f5236c).a(0, bArr).get(bArr4);
            if (!Vb.c.t(AbstractC4660e.f(bArr4, n(bArr2, byteBuffer)), bArr3)) {
                throw new GeneralSecurityException("invalid MAC");
            }
            byteBuffer.position(position);
            AbstractC0752d0 abstractC0752d0 = (AbstractC0752d0) this.f5235b;
            abstractC0752d0.getClass();
            ByteBuffer allocate = ByteBuffer.allocate(byteBuffer.remaining());
            abstractC0752d0.h(bArr, allocate, byteBuffer);
            return allocate.array();
        } catch (GeneralSecurityException e10) {
            throw new AEADBadTagException(e10.toString());
        }
    }

    public void g(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (byteBuffer.remaining() < bArr2.length + 16) {
            throw new IllegalArgumentException("Given ByteBuffer output is too small");
        }
        int position = byteBuffer.position();
        AbstractC0752d0 abstractC0752d0 = (AbstractC0752d0) this.f5235b;
        abstractC0752d0.getClass();
        if (byteBuffer.remaining() < bArr2.length) {
            throw new IllegalArgumentException("Given ByteBuffer output is too small");
        }
        abstractC0752d0.h(bArr, byteBuffer, ByteBuffer.wrap(bArr2));
        byteBuffer.position(position);
        byteBuffer.limit(byteBuffer.limit() - 16);
        if (bArr3 == null) {
            bArr3 = new byte[0];
        }
        byte[] bArr4 = new byte[32];
        ((AbstractC0752d0) this.f5236c).a(0, bArr).get(bArr4);
        byte[] f6 = AbstractC4660e.f(bArr4, n(bArr3, byteBuffer));
        byteBuffer.limit(byteBuffer.limit() + 16);
        byteBuffer.put(f6);
    }

    public abstract int[] h(int i10);

    public abstract int i();

    public MenuItem k(MenuItem menuItem) {
        if (!(menuItem instanceof K1.a)) {
            return menuItem;
        }
        K1.a aVar = (K1.a) menuItem;
        if (((U) this.f5236c) == null) {
            this.f5236c = new U(0);
        }
        MenuItem menuItem2 = (MenuItem) ((U) this.f5236c).get(aVar);
        if (menuItem2 != null) {
            return menuItem2;
        }
        q.r rVar = new q.r((Context) this.f5235b, aVar);
        ((U) this.f5236c).put(aVar, rVar);
        return rVar;
    }

    public int[] l(int i10, int i11) {
        if (i10 < 0 || i11 < 0 || i10 == i11) {
            return null;
        }
        int[] iArr = (int[]) this.f5236c;
        iArr[0] = i10;
        iArr[1] = i11;
        return iArr;
    }

    public String m() {
        String str = (String) this.f5235b;
        if (str != null) {
            return str;
        }
        Intrinsics.k("text");
        throw null;
    }

    public abstract AbstractC0752d0 o(int i10, byte[] bArr);

    public abstract void p();

    public String q(String name) {
        Intrinsics.d(name, "name");
        List list = (List) this.f5236c;
        int O6 = CollectionsKt.O(list);
        if (O6 < 0) {
            return null;
        }
        int i10 = 0;
        while (true) {
            C0387l c0387l = (C0387l) list.get(i10);
            if (kotlin.text.p.e1(c0387l.f5232a, name, true)) {
                return c0387l.f5233b;
            }
            if (i10 == O6) {
                return null;
            }
            i10++;
        }
    }

    public abstract int[] r(int i10);

    public void s(String str, Yd.b bVar, String str2) {
        if (Intrinsics.areEqual((String) this.f5235b, str)) {
            ai.n nVar = new ai.n(bVar);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("eventType", str);
            if (str2 != null) {
                linkedHashMap.put("previousChildKey", str2);
            }
            Sh.h hVar = (Sh.h) this.f5236c;
            LinkedHashMap linkedHashMap2 = nVar.f19976a;
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            nVar.f19976a = linkedHashMap3;
            linkedHashMap3.putAll(linkedHashMap2);
            nVar.f19976a.putAll(linkedHashMap);
            hVar.success(nVar.f19976a);
        }
    }

    public void t() {
        c();
        IntentFilter d7 = d();
        if (d7.countActions() == 0) {
            return;
        }
        if (((Y2.a) this.f5235b) == null) {
            this.f5235b = new Y2.a(3, this);
        }
        ((LayoutInflaterFactory2C4082A) this.f5236c).f50993k.registerReceiver((Y2.a) this.f5235b, d7);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0128 A[LOOP:1: B:16:0x0054->B:39:0x0128, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x012c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String toString() {
        /*
            Method dump skipped, instructions count: 314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Fi.AbstractC0388m.toString():java.lang.String");
    }

    public AbstractC0388m(String content, List parameters) {
        this.f5234a = 0;
        Intrinsics.d(content, "content");
        Intrinsics.d(parameters, "parameters");
        this.f5235b = content;
        this.f5236c = parameters;
    }

    public AbstractC0388m(Context context) {
        this.f5234a = 5;
        this.f5235b = context;
    }

    public AbstractC0388m(byte[] bArr) {
        this.f5234a = 6;
        if (j0.f.a(1)) {
            this.f5235b = o(1, bArr);
            this.f5236c = o(0, bArr);
            return;
        }
        throw new GeneralSecurityException("Can not use ChaCha20Poly1305 in FIPS-mode.");
    }

    public AbstractC0388m() {
        this.f5234a = 2;
        this.f5236c = new int[2];
    }

    public AbstractC0388m(Context context, Class cls) {
        this.f5234a = 1;
        this.f5235b = context;
        this.f5236c = cls;
    }

    public AbstractC0388m(LayoutInflaterFactory2C4082A layoutInflaterFactory2C4082A) {
        this.f5234a = 4;
        this.f5236c = layoutInflaterFactory2C4082A;
    }
}
