package a5;

import D.C0229b;
import Gl.t;
import Rd.A0;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Looper;
import b5.C1467c;
import com.google.firebase.messaging.C2637g;
import d5.C2863a;
import dl.E0;
import dl.G0;
import dl.J;
import dl.W;
import il.o;
import io.flutter.plugin.platform.y;
import j5.C3922b;
import j5.InterfaceC3924d;
import j5.l;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kl.C4061e;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import l5.C4142a;
import n5.j;
import n5.k;

/* loaded from: classes3.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final C3922b f19826a;

    /* renamed from: b, reason: collision with root package name */
    public final Lazy f19827b;

    /* renamed from: c, reason: collision with root package name */
    public final Lazy f19828c;

    /* renamed from: d, reason: collision with root package name */
    public final Lazy f19829d;

    /* renamed from: e, reason: collision with root package name */
    public final il.d f19830e;

    /* renamed from: f, reason: collision with root package name */
    public final C2637g f19831f;

    /* renamed from: g, reason: collision with root package name */
    public final Lazy f19832g;

    /* renamed from: h, reason: collision with root package name */
    public final Lazy f19833h;

    /* renamed from: i, reason: collision with root package name */
    public final C1126b f19834i;

    /* renamed from: j, reason: collision with root package name */
    public final List f19835j;

    public g(Context context, C3922b c3922b, Lazy lazy, Lazy lazy2, Lazy lazy3, C1126b c1126b, j jVar) {
        this.f19826a = c3922b;
        this.f19827b = lazy;
        this.f19828c = lazy2;
        this.f19829d = lazy3;
        G0 d7 = J.d();
        C4061e c4061e = W.f42970a;
        this.f19830e = J.b(A0.L(d7, o.f47249a.f44245e).plus(new W7.j(this)));
        jVar.getClass();
        C2637g c2637g = new C2637g(this, new k(this, context));
        this.f19831f = c2637g;
        this.f19832g = lazy;
        this.f19833h = lazy2;
        Km.f fVar = new Km.f(c1126b);
        int i10 = 1;
        fVar.p(new g5.a(i10), t.class);
        int i11 = 4;
        fVar.p(new g5.a(i11), String.class);
        int i12 = 0;
        fVar.p(new g5.a(i12), Uri.class);
        int i13 = 3;
        fVar.p(new g5.a(i13), Uri.class);
        int i14 = 2;
        fVar.p(new g5.a(i14), Integer.class);
        f5.a aVar = new f5.a(1);
        ArrayList arrayList = (ArrayList) fVar.f9362d;
        arrayList.add(new Pair(aVar, Uri.class));
        arrayList.add(new Pair(new f5.a(0), File.class));
        fVar.o(new d5.j(lazy3, lazy2), Uri.class);
        fVar.o(new C2863a(5), File.class);
        fVar.o(new C2863a(i12), Uri.class);
        fVar.o(new C2863a(i13), Uri.class);
        fVar.o(new C2863a(6), Uri.class);
        fVar.o(new C2863a(i11), Drawable.class);
        fVar.o(new C2863a(i10), Bitmap.class);
        fVar.o(new C2863a(i14), ByteBuffer.class);
        C1467c c1467c = new C1467c();
        ArrayList arrayList2 = (ArrayList) fVar.f9364f;
        arrayList2.add(c1467c);
        List O6 = com.bumptech.glide.d.O((ArrayList) fVar.f9360b);
        this.f19834i = new C1126b(O6, com.bumptech.glide.d.O((ArrayList) fVar.f9361c), com.bumptech.glide.d.O(arrayList), com.bumptech.glide.d.O((ArrayList) fVar.f9363e), com.bumptech.glide.d.O(arrayList2));
        this.f19835j = CollectionsKt.plus(O6, new e5.g(this, c2637g));
        new AtomicBoolean(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x015b A[Catch: all -> 0x0188, TryCatch #5 {all -> 0x0188, blocks: (B:41:0x0155, B:43:0x015b, B:47:0x0178, B:52:0x0180, B:53:0x016e, B:54:0x0172, B:55:0x018a, B:57:0x018e), top: B:40:0x0155 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0180 A[Catch: all -> 0x0188, TryCatch #5 {all -> 0x0188, blocks: (B:41:0x0155, B:43:0x015b, B:47:0x0178, B:52:0x0180, B:53:0x016e, B:54:0x0172, B:55:0x018a, B:57:0x018e), top: B:40:0x0155 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x018a A[Catch: all -> 0x0188, TryCatch #5 {all -> 0x0188, blocks: (B:41:0x0155, B:43:0x015b, B:47:0x0178, B:52:0x0180, B:53:0x016e, B:54:0x0172, B:55:0x018a, B:57:0x018e), top: B:40:0x0155 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01b3 A[Catch: all -> 0x01c2, TryCatch #0 {all -> 0x01c2, blocks: (B:62:0x01af, B:64:0x01b3, B:67:0x01c1, B:68:0x01be, B:69:0x01c4), top: B:61:0x01af }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01c4 A[Catch: all -> 0x01c2, TRY_LEAVE, TryCatch #0 {all -> 0x01c2, blocks: (B:62:0x01af, B:64:0x01b3, B:67:0x01c1, B:68:0x01be, B:69:0x01c4), top: B:61:0x01af }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x010c A[Catch: all -> 0x01a7, TryCatch #4 {all -> 0x01a7, blocks: (B:21:0x00e1, B:24:0x00ef, B:27:0x0104, B:30:0x010f, B:82:0x010c, B:83:0x0101, B:84:0x00ec, B:14:0x00c0, B:16:0x00ca, B:85:0x01a9, B:86:0x01ae), top: B:13:0x00c0 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0101 A[Catch: all -> 0x01a7, TryCatch #4 {all -> 0x01a7, blocks: (B:21:0x00e1, B:24:0x00ef, B:27:0x0104, B:30:0x010f, B:82:0x010c, B:83:0x0101, B:84:0x00ec, B:14:0x00c0, B:16:0x00ca, B:85:0x01a9, B:86:0x01ae), top: B:13:0x00c0 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ec A[Catch: all -> 0x01a7, TryCatch #4 {all -> 0x01a7, blocks: (B:21:0x00e1, B:24:0x00ef, B:27:0x0104, B:30:0x010f, B:82:0x010c, B:83:0x0101, B:84:0x00ec, B:14:0x00c0, B:16:0x00ca, B:85:0x01a9, B:86:0x01ae), top: B:13:0x00c0 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x002e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x007d  */
    /* JADX WARN: Type inference failed for: r1v12, types: [j5.i] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v18, types: [j5.p] */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [j5.p] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v18, types: [j5.j] */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v5, types: [j5.j] */
    /* JADX WARN: Type inference failed for: r3v6, types: [j5.j] */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v15, types: [a5.c] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v8, types: [a5.c, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(a5.g r22, j5.j r23, Cj.c r24) {
        /*
            Method dump skipped, instructions count: 474
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a5.g.a(a5.g, j5.j, Cj.c):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:3:0x0008, code lost:
    
        if (r4 == null) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void c(j5.C3925e r3, l5.C4142a r4, a5.C1127c r5) {
        /*
            j5.j r0 = r3.f49848b
            android.graphics.drawable.Drawable r1 = r3.f49847a
            boolean r2 = r4 instanceof l5.C4142a
            if (r2 != 0) goto Lb
            if (r4 != 0) goto L10
            goto L13
        Lb:
            m5.a r2 = r0.f49883g
            r2.getClass()
        L10:
            r4.c(r1)
        L13:
            r5.getClass()
            j5.i r4 = r0.f49880d
            if (r4 != 0) goto L1b
            return
        L1b:
            r4.onError(r0, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: a5.g.c(j5.e, l5.a, a5.c):void");
    }

    public final InterfaceC3924d b(j5.j jVar) {
        J.e(this.f19830e, null, new C0229b(this, jVar, null, 26), 3);
        C4142a c4142a = jVar.f49879c;
        if (!(c4142a instanceof C4142a)) {
            return new l(1);
        }
        j5.t c2 = n5.f.c(c4142a.f51282b);
        synchronized (c2) {
            y yVar = c2.f49931b;
            if (yVar != null && Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper()) && c2.f49934e) {
                c2.f49934e = false;
                return yVar;
            }
            E0 e02 = c2.f49932c;
            if (e02 != null) {
                e02.b(null);
            }
            c2.f49932c = null;
            y yVar2 = new y(9, c2.f49930a);
            c2.f49931b = yVar2;
            return yVar2;
        }
    }
}
