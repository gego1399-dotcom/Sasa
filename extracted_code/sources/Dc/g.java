package Dc;

import Ak.M;
import Bd.o;
import Hh.D;
import R1.W;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.system.Os;
import android.view.KeyEvent;
import android.view.View;
import com.google.android.gms.common.internal.Objects;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import de.C2959j;
import io.flutter.plugin.platform.y;
import java.io.RandomAccessFile;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.WeakHashMap;
import je.InterfaceC3941b;
import kotlin.jvm.internal.Intrinsics;
import le.p;
import le.r;
import mg.InterfaceC4255b;

/* loaded from: classes3.dex */
public final class g implements InterfaceC3941b, InterfaceC4255b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3503a;

    /* renamed from: b, reason: collision with root package name */
    public int f3504b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f3505c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f3506d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f3507e;

    public g(String str) {
        this.f3503a = 4;
        this.f3506d = str;
        this.f3504b = -1;
        if (str != null) {
            this.f3507e = super.b(str);
        }
    }

    @Override // mg.InterfaceC4255b
    public boolean a() {
        return ((String) this.f3506d) == null;
    }

    @Override // je.InterfaceC3941b
    public y c() {
        return (y) ((C2959j) this.f3506d).f42403b;
    }

    @Override // mg.InterfaceC4255b
    public boolean d() {
        return false;
    }

    @Override // mg.InterfaceC4255b
    public void e(int i10, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        Intrinsics.d(bufferInfo, "bufferInfo");
        if (!this.f3505c) {
            throw new IllegalStateException("Container not started");
        }
        int i11 = this.f3504b;
        if (i11 < 0) {
            throw new IllegalStateException("No track has been added");
        }
        if (i11 != i10) {
            throw new IllegalStateException(j0.f.f(i10, "Invalid track: "));
        }
        RandomAccessFile randomAccessFile = (RandomAccessFile) this.f3507e;
        if (randomAccessFile != null) {
            Intrinsics.checkNotNull(randomAccessFile);
            Os.write(randomAccessFile.getFD(), byteBuffer);
        }
    }

    @Override // mg.InterfaceC4255b
    public int f(MediaFormat mediaFormat) {
        Intrinsics.d(mediaFormat, "mediaFormat");
        if (this.f3505c) {
            throw new IllegalStateException("Container already started");
        }
        if (this.f3504b >= 0) {
            throw new IllegalStateException("Track already added");
        }
        this.f3504b = 0;
        return 0;
    }

    @Override // mg.InterfaceC4255b
    public byte[] g(int i10, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        Intrinsics.d(bufferInfo, "bufferInfo");
        int i11 = bufferInfo.size;
        byte[] bArr = new byte[i11];
        byteBuffer.get(bArr, bufferInfo.offset, i11);
        return bArr;
    }

    @Override // je.InterfaceC3941b
    public le.k getIndex() {
        return (le.k) this.f3507e;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x015f  */
    @Override // je.InterfaceC3941b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public le.l h(le.l r19, le.c r20, le.r r21, de.C2957h r22, je.InterfaceC3940a r23, Ih.g r24) {
        /*
            Method dump skipped, instructions count: 425
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Dc.g.h(le.l, le.c, le.r, de.h, je.a, Ih.g):le.l");
    }

    @Override // je.InterfaceC3941b
    public le.l i(le.l lVar, le.l lVar2, Ih.g gVar) {
        le.l lVar3;
        Iterator it;
        p pVar;
        p pVar2;
        int i10;
        le.k kVar = (le.k) this.f3507e;
        C2959j c2959j = (C2959j) this.f3506d;
        r rVar = lVar2.f51406a;
        if (rVar.F0() || rVar.isEmpty()) {
            lVar3 = new le.l(le.j.f51404e, kVar);
        } else {
            lVar3 = new le.l(lVar2.f51406a.z0(le.j.f51404e), lVar2.f51408c, lVar2.f51407b);
            if (this.f3505c) {
                lVar2.f();
                it = Objects.equal(lVar2.f51407b, le.l.f51405d) ? rVar.G0() : new M(1, lVar2.f51407b.f19919a.G0());
                pVar = (p) c2959j.f42405d;
                pVar2 = (p) c2959j.f42404c;
                i10 = -1;
            } else {
                it = lVar2.iterator();
                pVar = (p) c2959j.f42404c;
                pVar2 = (p) c2959j.f42405d;
                i10 = 1;
            }
            boolean z5 = false;
            int i11 = 0;
            while (it.hasNext()) {
                p pVar3 = (p) it.next();
                if (!z5 && kVar.compare(pVar, pVar3) * i10 <= 0) {
                    z5 = true;
                }
                if (!z5 || i11 >= this.f3504b || kVar.compare(pVar3, pVar2) * i10 > 0) {
                    lVar3 = lVar3.r(pVar3.f51415a, le.j.f51404e);
                } else {
                    i11++;
                }
            }
        }
        ((y) c2959j.f42403b).i(lVar, lVar3, gVar);
        return lVar3;
    }

    public c j() {
        return new c(this);
    }

    public void k(int i10) {
        int i11 = this.f3503a;
        Object obj = this.f3506d;
        Object obj2 = this.f3507e;
        switch (i11) {
            case 0:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) obj2;
                WeakReference weakReference = bottomSheetBehavior.f31163U;
                if (weakReference != null && weakReference.get() != null) {
                    this.f3504b = i10;
                    if (!this.f3505c) {
                        WeakHashMap weakHashMap = W.f13115a;
                        ((View) bottomSheetBehavior.f31163U.get()).postOnAnimation((f) obj);
                        this.f3505c = true;
                        break;
                    }
                }
                break;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) obj2;
                WeakReference weakReference2 = sideSheetBehavior.f31375p;
                if (weakReference2 != null && weakReference2.get() != null) {
                    this.f3504b = i10;
                    if (!this.f3505c) {
                        WeakHashMap weakHashMap2 = W.f13115a;
                        ((View) sideSheetBehavior.f31375p.get()).postOnAnimation((A2.b) obj);
                        this.f3505c = true;
                        break;
                    }
                }
                break;
        }
    }

    @Override // je.InterfaceC3941b
    public le.l n(le.l lVar, r rVar) {
        return lVar;
    }

    @Override // je.InterfaceC3941b
    public boolean q() {
        return true;
    }

    @Override // mg.InterfaceC4255b
    public void release() {
        if (this.f3505c) {
            stop();
        }
    }

    @Override // mg.InterfaceC4255b
    public void start() {
        if (this.f3505c) {
            throw new IllegalStateException("Container already started");
        }
        this.f3505c = true;
    }

    @Override // mg.InterfaceC4255b
    public void stop() {
        if (!this.f3505c) {
            throw new IllegalStateException("Container not started");
        }
        this.f3505c = false;
        RandomAccessFile randomAccessFile = (RandomAccessFile) this.f3507e;
        if (randomAccessFile != null) {
            randomAccessFile.close();
        }
    }

    public g(ie.f fVar) {
        this.f3503a = 3;
        this.f3506d = new C2959j(fVar);
        this.f3507e = fVar.f47155g;
        if (fVar.d()) {
            this.f3504b = fVar.f47149a.intValue();
            this.f3505c = !fVar.g();
            return;
        }
        throw new IllegalArgumentException("Cannot get limit if limit has not been set");
    }

    public g(o oVar, KeyEvent keyEvent) {
        this.f3503a = 1;
        this.f3507e = oVar;
        this.f3504b = ((D[]) oVar.f1973b).length;
        this.f3505c = false;
        this.f3506d = keyEvent;
    }

    public g(SideSheetBehavior sideSheetBehavior) {
        this.f3503a = 2;
        this.f3507e = sideSheetBehavior;
        this.f3506d = new A2.b(21, this);
    }

    public g(BottomSheetBehavior bottomSheetBehavior) {
        this.f3503a = 0;
        this.f3507e = bottomSheetBehavior;
        this.f3506d = new f(0, this);
    }
}
